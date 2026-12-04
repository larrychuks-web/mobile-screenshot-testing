import axios from "axios";
import { config as loadDotenv } from "dotenv";
import FormData from "form-data";
import { createReadStream, existsSync } from "node:fs";
import { spawnSync } from "node:child_process";
import { dirname, resolve } from "node:path";
import { fileURLToPath } from "node:url";

const appiumRoot = resolve(dirname(fileURLToPath(import.meta.url)), "..");
const repoRoot = resolve(appiumRoot, "..");
loadDotenv({ path: resolve(repoRoot, ".env") });

const required = ["BROWSERSTACK_USERNAME", "BROWSERSTACK_ACCESS_KEY"];
const missing = required.filter((name) => !process.env[name]?.trim());
if (missing.length) {
  console.error(
    `BrowserStack run cannot start: set non-empty ${missing.join(" and ")} in the repository .env file.`,
  );
  process.exit(2);
}

let appUrl = process.env.BROWSERSTACK_FORCE_UPLOAD === "1"
  ? undefined
  : process.env.BROWSERSTACK_APP_URL?.trim();
if (!appUrl) {
  const apkPath = resolve(
    repoRoot,
    "app/build/outputs/apk/debug/app-debug.apk",
  );
  if (!existsSync(apkPath)) {
    console.error(
      "BrowserStack run cannot start: APK is missing. Build it with ./gradlew :app:assembleDebug.",
    );
    process.exit(2);
  }

  const form = new FormData();
  form.append("file", createReadStream(apkPath));
  try {
    const response = await axios.post(
      "https://api-cloud.browserstack.com/app-automate/upload",
      form,
      {
        auth: {
          username: process.env.BROWSERSTACK_USERNAME,
          password: process.env.BROWSERSTACK_ACCESS_KEY,
        },
        headers: form.getHeaders(),
        timeout: 120_000,
      },
    );
    appUrl = response.data.app_url;
  } catch (error) {
    const status = error.response?.status;
    console.error(
      `BrowserStack APK upload failed${status ? ` (HTTP ${status})` : ""}. Check credentials, network access, and BrowserStack account permissions.`,
    );
    process.exit(1);
  }
}

if (typeof appUrl !== "string" || !appUrl.startsWith("bs://")) {
  console.error("BrowserStack app reference must be a bs:// app URL.");
  process.exit(2);
}

const result = spawnSync(
  "mvn",
  ["-B", "-f", resolve(appiumRoot, "pom.xml"), "test"],
  {
    cwd: appiumRoot,
    stdio: "inherit",
    env: {
      ...process.env,
      BROWSERSTACK_APP_ID: appUrl,
    },
  },
);

if (result.error) {
  console.error("Unable to start Maven. Install Maven 3.9+ and retry.");
  process.exit(1);
}
process.exit(result.status ?? 1);
