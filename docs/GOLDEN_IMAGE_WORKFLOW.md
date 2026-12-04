# Golden image workflow

## Current status

The Android app module, fixture tests, Paparazzi tests, and 15 reference images
are present. A forced local verification passed 19 unit/snapshot tests and
matched all 15 checked-in baselines.

## What belongs in the suite

Screenshot tests must invoke the same app composables used by the app, passing
deterministic UI state from local fixtures. Do not copy production UI into
test-only composables. Keep fixture values, time, locale, image assets, and
appearance explicit; do not make network calls or read live device settings.

Use focused, descriptive test names to identify screen/component and state.
The initial coverage should include:

| UI case | Important variants |
|---|---|
| Feed | Default content, loading, empty, offline, and error |
| Breaking news / live ticker | Visible and absent; light and dark |
| Teaser cards | Image, no image, video, advertisement, and premium/paywall |
| Text layout | Long German headline, default and enlarged font scale |
| Responsive layout | Default portrait size and a narrow device width |

Add variants where they exercise a different layout or meaningful visual
state; avoid taking a Cartesian product of every state and device if the
rendered result is equivalent. Keep viewport dimensions, density, API level,
locale, font scale, and night mode fixed and visible in test configuration.
Use app-owned or otherwise licensed local image assets.

## Comparison policy

The Paparazzi suite should set `maxPercentDifference = 0.0` explicitly for
controlled local JVM rendering. This requests zero differing pixels rather
than relying on Paparazzi's environment-detected default. Keep the rendering
configuration and dependency versions pinned. If a later rendering backend
introduces known nondeterminism, document the source and justify any narrowly
scoped tolerance rather than loosening the whole suite.

Paparazzi's verifier compares each rendered snapshot to its checked-in golden.
A mismatch should fail the verification task; it is not a reason to update the
golden automatically.

## Local workflow

Run from the repository root:

```bash
# Render current UI and compare it with checked-in references.
./gradlew :app:verifyPaparazziDebug

# Explicitly regenerate references after an approved UI change.
./gradlew :app:recordPaparazziDebug

# Run the debug unit-test task.
./gradlew :app:testDebugUnitTest
```

The verification and unit-test commands have been executed successfully in a
forced rerun. Do not run the recording task as a substitute for verification
or to produce fabricated evidence.

After verification, inspect the Paparazzi/Gradle test report under
`app/build/reports/` and the generated snapshots/diffs under `app/build/`.
The precise subdirectory and report format are plugin-version dependent.
Open the failing test report, compare its expected, actual, and diff images,
and record the test name and paths in the CI job summary. Preserve the report
and images as CI artifacts on both success and failure where available. Do not
assume a hard-coded diff filename; locate the files emitted by the pinned
plugin version.

## Reviewing and updating goldens

1. Re-run the failing verification task and confirm that the visual change is
   intentional and matches the design change.
2. Inspect the expected/actual/diff images at full size. Review layout,
   clipping, contrast, typography, and content—not just the changed pixels.
3. If the design change is intentional, run the explicit recording task for
   the narrowest applicable test selection. Review the resulting PNG diff
   alongside the UI code, fixture, and test changes.
4. Commit the goldens with the code change. Require a second reviewer familiar
   with the screen/design to approve changed references.
5. Re-run verification after recording. Never approve a bulk baseline refresh
   without accounting for each changed reference; never record during ordinary
   CI verification.

Keep stable snapshot names tied to screen/component, fixture/state,
appearance, and relevant size/font-scale variant, for example
`feed__breaking-long-headline__dark__narrow-large-font`. Use test and snapshot
names supported by the configured Paparazzi version, and avoid machine names,
timestamps, and other unstable values.

## Failure report and regression demonstration

For each CI mismatch, report the Gradle task, failing test, expected/actual/diff
image locations, and the build artifact containing the report. Attach the
actual images rather than a screenshot of a test summary alone. If the
configured Paparazzi/Gradle reporter does not expose separate images, publish
the complete generated report directory so reviewers can inspect its embedded
diffs.

The controlled local regression has been run and preserved under
`docs/visual-regression-demo/`. Use a short-lived
branch or an explicitly temporary, reversible visual change (for example,
breaking-banner padding) to show verification failing and the generated diff.
Keep the mainline UI and committed golden correct; do not commit a knowingly
failing baseline or label a placeholder as a regression result.
