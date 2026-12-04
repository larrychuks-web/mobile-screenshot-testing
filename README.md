# NewsVisualLab

This checkout contains a working Android NewsVisualLab news-feed app,
deterministic fixtures and unit tests, Paparazzi screenshot tests, 15 committed
golden PNGs, an evidence-backed visual-regression demo, and CI workflows.
The `appium/` workspace contains Java Appium tests with a Node.js launcher.
This checkout has no iOS Xcode project and no hosted GitHub Actions run is
claimed.

## CI workflows

- **Quality checks** runs `./gradlew --no-daemon check` for pull requests to
  `main`, pushes to `main` and `visual_regression/**`, and manual dispatch.
- **Screenshot tests** verifies debug screenshots on pull requests and `main`.
  The `visual_regression/**` branch pattern and the weekly scheduled run also
  verify the release snapshot task. Reports and available diff images are
  retained as workflow artifacts.
- **BrowserStack Appium** runs on pushes to `main` and
  `visual_regression/**`, weekly, or by manual dispatch. It uses the checked-out
  commit, requires the Android app plus a locked `appium/` npm test project, and
  skips with a workflow-summary explanation if credentials or test inputs are
  missing. It is not run on pull requests, so untrusted pull-request code is
  never given cloud credentials.

## Commands and current limitations

The `visual_regression` branch intentionally increases the breaking-banner
padding. Its BrowserStack Appium suite is expected to fail the banner-height
assertion while the remaining functional checks pass.

```bash
cd appium
npm install
BROWSERSTACK_FORCE_UPLOAD=1 npm run test:browserstack
```

See [`docs/BROWSERSTACK_APPIUM_REPORT.md`](docs/BROWSERSTACK_APPIUM_REPORT.md)
for the observed BrowserStack outcome.

The configured screenshot commands are:

```bash
./gradlew --no-daemon :app:testDebugUnitTest :app:verifyPaparazziDebug
./gradlew --no-daemon :app:recordPaparazziDebug
./gradlew --no-daemon check
```

The latest forced local verification passed 19 unit/snapshot tests and matched
all 15 goldens. APK build and lint passed. Do not record or regenerate goldens
as part of ordinary CI. See
[`docs/GOLDEN_IMAGE_WORKFLOW.md`](docs/GOLDEN_IMAGE_WORKFLOW.md) for the
golden-review process and
[`docs/CI_CD.md`](docs/CI_CD.md) for workflow behavior and prerequisites.

No live news services or production credentials are used by these workflows.
