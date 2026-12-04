# Production iOS Integration Guide

## Implementation status

The macOS environment reports Xcode 27.2 and Swift 6.4.2, but this repository contains no iOS Xcode project or Swift package. Therefore the iOS plan is source-ready guidance only; no iOS snapshots or Xcode tests have been executed.

## 1. Add package and test target

In the production iOS app repository:

1. Create or identify a dedicated `NewsAppTests` XCTest target.
2. Add `https://github.com/pointfreeco/swift-snapshot-testing` to the app package dependencies and pin an approved minor version.
3. Add the package product to the unit/snapshot test target only.
4. Keep snapshot baselines in `NewsAppTests/__Snapshots__/` or a central test asset directory.
5. Confirm the CI scheme has code signing disabled for tests and uses the same Xcode/simulator version on every runner.

Package example:

```swift
// Package.swift
.package(
    url: "https://github.com/pointfreeco/swift-snapshot-testing",
    from: "1.18.0"
)
```

Use a lock file or exact approved version in the real workspace. Verify SnapshotTesting's active API against that version before compiling.

## 2. Separate production and fixture data

Keep these types in app architecture:

```swift
protocol NewsDataSource {
    func feed() async throws -> Feed
}

struct RemoteNewsDataSource: NewsDataSource {
    func feed() async throws -> Feed {
        // Existing URLSession/API implementation.
    }
}

struct FixtureNewsDataSource: NewsDataSource {
    let fixtureName: String

    func feed() async throws -> Feed {
        try FixtureLoader.load(Feed.self, named: fixtureName)
    }
}
```

The view model depends on `NewsRepositoryProtocol`, not `RemoteNewsDataSource` or a concrete fixture.

```swift
protocol NewsRepositoryProtocol {
    func loadFeed() async throws -> Feed
}

final class NewsRepository: NewsRepositoryProtocol {
    private let dataSource: any NewsDataSource

    init(dataSource: any NewsDataSource) {
        self.dataSource = dataSource
    }

    func loadFeed() async throws -> Feed {
        try await dataSource.feed()
    }
}
```

Production composition injects `RemoteNewsDataSource`. XCTest composition injects `FixtureNewsDataSource`. Do not add an `isTesting` branch to production view code.

## 3. Fixture location and model contract

Recommended locations:

```text
NewsAppTests/
  Fixtures/
    breaking_news.json
    live_ticker.json
    article_with_image.json
    article_without_image.json
    video_teaser.json
    advertisement.json
    premium_article.json
    long_german_headline.json
    offline_feed.json
    error_feed.json
    populated_feed.json
  Assets/
  __Snapshots__/
```

Fixture JSON must include stable IDs, fixed timestamps, fixed sort order, headlines, category labels, premium status, and relative/local asset names. Images must be copied into the test target. The shared decoder should reject network URLs and unknown fixture names in test-only code.

## 4. Environment and snapshot configuration

Set per test:

- Locale: `de_DE`
- Time zone: a fixture-contract value; do not read current device settings
- Date/clock: fixed model data or `DateProvider`; no `Date()` in test rendering
- Appearance: explicit `.light` and `.dark`
- Dynamic type: explicit trait/content size
- Layout: fixed iPhone configuration or explicit SwiftUI size
- Animations: disabled or explicit completion
- Network: unavailable or intercepted
- Fonts: app-registered bundled fonts
- Safe areas: fixed host/layout configuration

Example test:

```swift
final class NewsSnapshotTests: XCTestCase {
    func testArticleCardStates() throws {
        let fixture = try FixtureLoader.load(
            Article.self,
            named: "premium_article"
        )
        let view = ArticleCardView(
            viewModel: ArticleCardViewModel(article: fixture)
        )

        assertSnapshot(
            of: view,
            as: .image(layout: .device(config: .iPhone13)),
            named: "premium-light"
        )
    }
}
```

Test the actual production `ArticleCardView` and its real view model. Do not create a test-only copy of the card merely for snapshots.

## 5. Golden workflow

Generate baselines locally only after reviewing intended UI. Commit them through a normal PR. In CI:

1. Run the test target.
2. For failures, upload baseline, actual, and diff artifacts.
3. Block merge on snapshot failures.
4. Require product/designer acknowledgment for intentional visual updates.
5. Remove stale baselines with the corresponding test or fixture change.

Use exact pixel comparison for controlled native rendering. If the simulator renderer demonstrates measured noise, permit only a separately approved snapshot tolerance; do not use a global high threshold.

## 6. CI integration

The project-specific command is proposed rather than claimed:

```bash
xcodebuild test \
  -project NewsApp.xcodeproj \
  -scheme NewsAppSnapshotTests \
  -destination 'platform=iOS Simulator,name=iPhone 16' \
  CODE_SIGNING_ALLOWED=NO
```

Pin the Xcode and simulator in CI. If macOS runners have another simulator name, derive it in the workflow and fail clearly if unavailable. Add one native snapshot job, then optionally an Appium device smoke job.

GitHub Actions should cache Swift Package resolution, store Xcode logs/diffs, and publish test artifacts. Do not claim successful iOS execution until the command produces real test output.

## 7. Production rollout

**Foundation**
- Add protocol seams without changing UI behavior.
- Add three snapshot tests: breaking banner, standard teaser, premium teaser.
- Commit goldens and a PR snapshot check.

**Adoption**
- Add live ticker, no-image/video/ad states, offline/error feed, dark mode, and dynamic type.
- Add full-feed snapshots only after component stabilization.
- Train developers and designers on intentional golden review.

**Scale**
- Expand iPhone width/size coverage.
- Run Appium/App Automate smoke journeys in a separate lane.
- Track suite duration, flaky snapshots, coverage, diagnosis time, and golden review time.

## 8. Preventing fixture leakage

- Place fixtures and decoders in test targets or test-only modules.
- Do not register fixture sources in production scheme composition.
- Do not expose fixture activation in production UI or settings.
- Keep fixture launch arguments/test scheme data outside release schemes.
- Scan release archives to ensure fixture modules/assets are absent.
- Use separate test and production dependency-injection containers.

## 9. Accessibility and security

Set `isAccessibilityElement`, labels, trait, and contrast states in real components; add accessibility snapshots or assertions where layout changes due to Dynamic Type. Never commit credentials, signed tokens, production responses, or personally identifiable data into fixtures. Synthetic ads and brand assets must be original or appropriately licensed.
