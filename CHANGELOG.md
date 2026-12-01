# Changelog

## Polish - Step 2: Splash, Home, Mantra of the Day
- New splash: maroon-to-saffron gradient, Devanagari Om in a ring, staged fade-in animation.
- New Home screen: greeting and date, **Mantra of the Day** card (changes daily, opens the mantra), four flat browse cards with vector icons (lotus, diya, target, mala) and entrance / press animations.
- New files: `UiAnimations.kt`, `DailyMantra.kt`, browse icon vectors, `bg_icon_badge`, `bg_motd_card`, `splash_ring`.
- `BrowseOption` now carries a drawable resource instead of an emoji.
- Ads: banner view unchanged in position, size and ad unit reference.

## Polish - Step 1: Foundation
- Calm saffron / ivory palette with a matching dark palette (`values-night/colors.xml`).
- Material 3 DayNight theme with a flat, seamless action bar and serif titles.
- Favorite heart icons recolored so they are visible on the new action bar.
- Fixed: the banner ad unit in `strings.xml` was Google's test ID; it now uses the real banner ID.
- Removed the unused `values-night/themes.xml`.
