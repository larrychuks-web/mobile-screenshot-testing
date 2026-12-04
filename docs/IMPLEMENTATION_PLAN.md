# Implementation Plan

1. Create the Android Compose app module and original synthetic UI.
2. Add fixed domain fixtures and a repository/data-source seam.
3. Add Paparazzi tests and 15 committed goldens.
4. Demonstrate a reversible visual regression and preserve expected/actual/delta evidence.
5. Add PR/main, visual-regression, and guarded BrowserStack workflows.
6. Document Android, iOS, golden management, CI/CD, and production integration.
7. Execute build, lint, unit, snapshot, installation, launch, and regression checks.

Completed locally:

- Android app, fixtures, tests, goldens, and build/lint/snapshot verification.
- Controlled padding regression with failure and passing revert evidence.
- Pixel 6a installation, launch, and screenshot capture.

Remaining:

- iOS implementation/XCTest execution.
- Hosted GitHub Actions execution, iOS snapshot execution, and accessibility
  audit.
- Hosted CI verification.
- Broader physical-device and accessibility execution.
