# Screenshot Testing Strategy

## Objective and scope

This strategy provides deterministic visual regression coverage for BILD News, Sport BILD, WELT News, and WELT Edition while keeping native tests fast and the production applications independent of test infrastructure. It covers native component snapshots, selected full-screen states, optional Appium smoke screenshots, golden approval, CI, and rollout. Native snapshots protect layout and rendering; Appium validates navigation and device compatibility.

## Recommended architecture

Production UI views receive a read-only model through a repository/view-model seam. The remote implementation is the only production network component. Native snapshot tests inject a `FixtureNewsDataSource` backed by versioned local JSON and bundled assets. UI code, fixtures, and test environment setup must not depend on live APIs.

Recommended fixtures include breaking news, live ticker, article with/without image, video, advertisement, premium article, long German headline, populated feed, offline feed, and error feed. Fixtures use fixed IDs, German text, fixed timestamps, explicit sort order, and checked-in assets.

## Android

Use **Paparazzi** for Compose/JVM component snapshots and an emulator-based Espresso/XCUITest-style suite only where full integration behavior is required. Paparazzi avoids an emulator, so it is fast and reproducible for components and feed screens. Check rendered output in `app/src/test/snapshots/`. Do not use permissive thresholds for the core suite; investigate and document only a justified, narrow tolerance. Roborazzi is a viable recording/update alternative if a team already standardizes on it, but Paparazzi plus a stable Gradle configuration is the smallest approach.

## iOS

Use SwiftUI views, XCTest, and Point-Free `swift-snapshot-testing` for component and screen snapshots. Run them in a dedicated XCTest target with a fixed iPhone device configuration, `Locale(identifier: "de_DE")`, fixed time zone, frozen clock data, and explicit light/dark traits. Inject deterministic models rather than fetching network data.

Example shape:

```swift
import SnapshotTesting
import SwiftUI
import XCTest
@testable import NewsApp

final class ArticleCardSnapshotTests: XCTestCase {
    func testBreakingNewsLightAndDark() {
        let article = Article.fixture(
            id: "breaking-001",
            kind: .breaking,
            headline: "Bundestag beschließt neues Infrastrukturgesetz",
            publishedAt: Date(timeIntervalSince10: 1_700_000_000)
        )
        let view = ArticleCardView(viewModel: ArticleCardViewModel(article: article))

        assertSnapshot(
            of: view,
            as: .image(layout: .device(config: .iPhone13)),
            named: "breaking-light"
        )
        assertSnapshot(
            of: view,
            as: .image(
                layout: .device(config: .iPhone13),
                traits: .init(userInterfaceStyle: .dark)
            ),
            named: "breaking-dark"
        )
    }
}
```

The exact SnapshotTesting overload, host, and package version must match the pinned dependency added to the real app. The sample assumes a host that pins locale/time zone and provides local assets; it must not render remote URLs.

A production fixture seam should be:

```swift
protocol NewsDataSource {
    func feed() async throws -> Feed
}

protocol NewsRepositoryProtocol {
    func loadFeed() async throws -> Feed
}

final class NewsRepository: NewsRepositoryProtocol {
    private let dataSource: NewsDataSource
    init(dataSource: NewsDataSource) { self.dataSource = dataSource }
}

final class FixtureNewsDataSource: NewsDataSource {
    func feed() async throws -> Feed {
        try FixtureLoader.load(Feed.self, named: "populated_feed")
    }
}
```

The application and test target share real UI and view models. At test startup, a dependency-injection container supplies `FixtureNewsDataSource`; launch arguments or build-only test schemes are never compiled into or distributed through production schemes. Prefer SwiftUI `.environment`/container overrides or constructor injection, not global UI state.

## Cross-platform automation

Use Appium 2 with Java/JUnit/TestNG only for device-level smoke journeys: feed launch, navigation, offline/error recovery, and one or two screenshots on representative real/simulated devices. Appium is not used for pixel-fast component snapshots. BrowserStack App Automate is an optional compatibility lane behind credentials; it must not be presented as verified until a real run exists. Native snapshots are fast and deterministic; Appium is slower and supplemental.

## Environment control

Control locale `de-DE`, a fixed UTC/Europe/Berlin timezone depending on the fixture contract, fixed data dates, appearance, dynamic type, device dimensions, and insets. Disable animations or settle them with an explicit test clock. Use bundled fonts or approved app fonts. Network access is disabled or intercepted in native snapshot tests. Remote images are prohibited in snapshot fixtures.

## Golden images and review

Commit reviewed golden PNGs beside or in a platform snapshot directory, LFS if repository policy requires it, and never auto-update on every CI run. A diff job uploads failure and reference images as artifacts. Golden updates require a named test, a PR description, and product/designer review for intentional visual changes. Baselines should be immutable in CI and reviewable in Git.

## CI/CD

Pull-request CI runs Android snapshot tests and iOS snapshot tests on dedicated native runners, in separate stages, with the same fixture package. Upload diffs and logs. A failure blocks merge. Optional Appium smoke tests run after successful native snapshots and may be scheduled or PR-gated for critical changes.

## Flakiness prevention

Lock dependencies and OS/simulator images, disable auto-updating network assets, wait for deterministic render completion, control animations, avoid random data and wall clocks, and quarantine only with an owner and expiry. Compare exact pixels for controlled native renders; if a platform suite proves renderer noise, record the narrow tolerance and affected snapshot class rather than hiding changes globally.

## Device and configuration coverage

Phase coverage by risk: iPhone SE/small 320–375 pt width and iPhone 13/15-class width, 1×/3× output where rendering is stable, light/dark, default and enlarged type, portrait, and affected safe-area cases. Android starts with small and modern phone configs. Landscape or tablet coverage expands for components that require layout changes.

## Scaling and rollout

**Phase 1 — Foundation:** add the fixture repository, three critical components, Android/Paparazzi and iOS/XCTest harnesses, goldens, and PR checks.
**Phase 2 — Adoption:** cover feeds, premium/paywall, offline/error states, dynamic type, and brand-specific themes; train developers and designers.
**Phase 3 — Scale:** add Appium/BrowserStack smoke tests, wider device/font matrices, trend monitoring, and flaky-test ownership.

Keep each app's fixture assets and golden baselines visible to its team. Share only a generic fixture loader, repository seam, snapshot utility, CI scripts, and review rules. Do not couple app designs or branding into one shared UI module.

## Risks and trade-offs

Snapshot size, toolchain rendering differences, dynamic assets, accessibility, and golden churn are the main risks. Native snapshots are more sensitive and faster than device automation, while Appium provides integration confidence with lower pixel precision and higher maintenance. A migration to production code must be incremental: seam first, one fixture-backed state second, CI after a stable baseline.

## Success metrics

Use proposed targets rather than invented achievements: native suite under 10 minutes, flaky rate below 1%, 100% of critical component states covered before release, visual regressions blocked before merge, median diagnosis under 30 minutes, and golden-review turnaround within one working day. Publish real values after CI measurement.
