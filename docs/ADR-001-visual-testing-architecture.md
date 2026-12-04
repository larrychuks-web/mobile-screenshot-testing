# ADR-001: Visual Testing Architecture

## Decision

Use native component-level screenshots as the fast baseline:

- Android: Jetpack Compose + Paparazzi.
- iOS: SwiftUI + XCTest + `swift-snapshot-testing` for production integration.
- Cross-platform smoke and compatibility: Appium 2 + BrowserStack/Appium Automate.

Paparazzi is fast because it renders controlled JVM UI without an emulator.
It does not replace interaction testing or real-device compatibility coverage.
Appium remains complementary and is not used for the core snapshot suite.

## Consequences

Goldens are reviewed as source-controlled PNG baselines. Fixture data and UI
states are injected through repository abstractions. CI verification is a
separate offline lane and never records goldens automatically.

The iOS implementation is architectural/proposed rather than executed in this
checkout. Java Appium tests run on BrowserStack when credentials and the APK
are available. The hosted GitHub Actions workflow itself has not been run.
