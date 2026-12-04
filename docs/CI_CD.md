# CI/CD workflows

## Pull requests and `main`

`quality-checks.yml` runs the Gradle `check` lifecycle. This is the single
quality gate for project checks configured by the app module (for example
compilation, unit tests, and Android lint).

`screenshot-tests.yml` runs debug unit tests and Paparazzi golden verification:

```bash
./gradlew --no-daemon :app:testDebugUnitTest :app:verifyPaparazziDebug
```

A screenshot mismatch fails the Gradle task. CI never records or updates
goldens automatically. Gradle reports, test results, and available screenshot
outputs are uploaded even when verification fails.

## Visual-regression and scheduled runs

Pushes and pull requests associated with `visual_regression/**` use the same
verified debug unit/snapshot path. A weekly scheduled screenshot run uses the
same path. BrowserStack smoke tests run on `main`, the visual regression branch
pattern, the weekly cloud schedule, and manual dispatch.

## BrowserStack Appium

Configure these repository or environment secrets to enable the cloud job:

| Secret | Purpose |
|---|---|
| `BROWSERSTACK_USERNAME` | BrowserStack Automate account username |
| `BROWSERSTACK_ACCESS_KEY` | BrowserStack Automate access key |

The job requires an Android application module at `app/` and an Appium test
project with `appium/package.json`, `appium/package-lock.json`, and an npm
script named `test:browserstack`. It builds the debug APK, uploads it to
BrowserStack App Automate, exposes the returned app URL to the test process as
`BROWSERSTACK_APP_URL`, and stores Gradle/Appium reports as artifacts.

If either secret or a required project input is missing, the workflow reports
the reason in its run summary and skips cloud execution. It does not expose
secrets to pull-request jobs. The Android sample app exists, but this checkout
does not yet contain the `appium/` test project, so cloud integration is a
guarded workflow path, not a verified test integration. Android unit and Paparazzi tests plus 15 reference images are present. A forced
local verification passed 19 tests and matched all 15 goldens; hosted CI and
cloud execution remain unverified.

Workflows use the built-in `GITHUB_TOKEN` only for checkout with read-only
`contents` permission. A separate personal access token is not required.
