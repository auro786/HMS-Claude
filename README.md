# Hindu Mantra Sangrah

An Android app that lists Hindu deities and their mantras, with Sanskrit text, transliteration (Hinglish / English), meanings, benefits and chanting instructions. Browse by deity, occasion, purpose or type, search, and save favorites.

- **Language / UI:** Kotlin, XML Views, Material 3 (light + dark palettes)
- **Min SDK:** 24, **Target / Compile SDK:** 36
- **Ads:** Google AdMob (banner on Home, interstitial after every 3 mantras viewed)

## Repository layout

This repository contains the **`app` module** only (it is the contents of your Android Studio `app/` folder):

```
Hindu-Mantra-Sangrah/
├── build.gradle.kts          app module build file
├── proguard-rules.pro
├── src/main/
│   ├── AndroidManifest.xml
│   ├── java/com/hindumantras/sangrah/   Kotlin sources
│   └── res/                             layouts, drawables, values (+ values-night)
├── release/                  previous release bundle (do not re-upload)
└── text files/               reference screenshots and notes
```

See `folder_structure.txt` for the full tree.

## How to use

The Gradle wrapper, `settings.gradle.kts`, root `build.gradle.kts` and `gradle/libs.versions.toml`
live in the parent Android Studio project, not in this repo. Put this module in the `app/` folder of that project:

1. Commit or back up your current project.
2. Delete `app/src`, then copy this repo's `src/` folder into `app/`
   (deleting first removes files that no longer exist, such as `values-night/themes.xml`).
3. `build.gradle.kts` is unchanged; copy it only if yours differs.
4. In Android Studio: **File > Sync Project with Gradle Files**, then **Build > Clean Project**, then **Run**.

## Ads

- AdMob App ID: set in `AndroidManifest.xml`.
- Ad unit IDs and the interstitial frequency: `AdConfig.kt`. Banner unit: `res/values/strings.xml` (`banner_ad_unit_id`).
- Interstitial logic: `AdManager.kt`; it is triggered from `MantraDetailActivity`.
- While developing, avoid tapping live ads on your own device; use test ads (`AdConfig.USE_TEST_ADS`) or a registered test device.

## Design system (Step 1 onward)

Colors live in `res/values/colors.xml` (light) and `res/values-night/colors.xml` (dark). New screens should use
`@color/app_background`, `@color/surface`, `@color/primary`, `@color/title_color`, `@color/text_primary`,
`@color/text_secondary` instead of hardcoded hex values, so dark mode works automatically.
Headings use the system serif font.

## Roadmap

| Step | Scope | Status |
|---|---|---|
| 1 | Theme, palette, banner ID fix | done |
| 2 | Splash, Home, Mantra of the Day | done |
| 3 | Icon system (replace emojis) | planned |
| 4 | Browse and mantra lists | planned |
| 5 | Mantra detail, japa counter, share, text size | planned |
| 6 | Search, Favorites, About, bottom nav, Settings (theme and text size) | planned |
| 7 | Daily reminder notification | planned |

See `CHANGELOG.md` for details.
