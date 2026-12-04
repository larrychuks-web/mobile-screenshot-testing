# Java Appium tests (BrowserStack)

This Node.js workspace wraps the Java Appium/JUnit 5 suite. The tests verify
the actual Android app UI and save screenshots from the remote device.
`FixtureNewsDataSourceAppiumTest` mirrors fixture/state coverage from the Kotlin
fixture tests; `NewsComponentsSnapshotAppiumTest` exercises representative
components and appearance, like the Paparazzi suite.

## Prerequisites

- Node.js 20+
- Java 17+
- Maven 3.9+
- The Android debug APK at `../app/build/outputs/apk/debug/app-debug.apk`
- Non-empty `BROWSERSTACK_USERNAME` and `BROWSERSTACK_ACCESS_KEY` in the
  repository-root `.env` file

## Run

From this directory:

```bash
npm install
npm run test:java:compile
npm run test:browserstack
```

The browserstack script uploads the APK using the App Automate REST API unless
`BROWSERSTACK_APP_URL` is already set (as in the GitHub Actions workflow). It
then starts the JUnit tests with the returned `bs://` app reference. Secrets
are loaded locally from the root `.env` and are never printed by the uploader.

Surefire reports are written under `target/surefire-reports/`; remote device
screenshots are written under `target/browserstack-screenshots/`. Both paths
are ignored by Git. The successful run captured in this submission is copied
to [`../docs/browserstack-evidence/`](../docs/browserstack-evidence/).

The suite uses a Samsung Galaxy S22 / Android 12 capability. It checks app
content and scenario behavior; screenshot capture is evidence, not a pixel
comparison. Deterministic pixel baselines remain the responsibility of the
Paparazzi tests.
