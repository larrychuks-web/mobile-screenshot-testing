# BrowserStack Appium Regression Run

**Branch:** `visual_regression`  
**Command:** `cd appium && BROWSERSTACK_FORCE_UPLOAD=1 npm run test:browserstack`  
**Device:** Samsung Galaxy S22, Android 12  
**Result:** Expected failure — 5 tests, 4 passed, 1 failed, 0 errors.

The APK was rebuilt from the current `visual_regression` checkout and uploaded
to BrowserStack. The intentionally doubled breaking-banner vertical padding
was detected by `breakingBannerHeightStaysWithinItsReferenceLayoutBounds`:

```text
actual banner height: 369 px
maximum reference height: 337 px
banner bounds width: 1986 px
```

Both fixture/scenario tests passed, as did the breaking-banner/ticker and
dark-theme interaction tests. The one expected failure is the layout regression
signal; it is not an environment or session failure. The failing test captures
`breaking-banner-regression.png`; the BrowserStack workflow uploads the Surefire
reports and device screenshots from `appium/target/`.

The test sources compile with:

```bash
cd appium && npm run test:java:compile
```

Credentials are loaded from `.env` and are not written to this report.
