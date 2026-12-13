# OnTime – Android screens (design only)

Android Studio project, **Java + Groovy Gradle**, package `me.callmetair.ontime`.
All 22 screens from milestone 2 (א"ד 2) are built as XML layouts in English, using the
purple / orange palette of the designs. The only code is navigation between screens.

## Open & run
1. Android Studio → **File › Open** → select this `OnTime` folder.
2. Let Gradle sync (AGP 8.7.3, Gradle 8.11.1, compileSdk 35, minSdk 24).
   If Studio offers to upgrade AGP, accepting is fine.
3. Run on an emulator / phone. The app starts at the Splash screen.

## Screens (layout → activity)
| # | Screen | Layout | Opens from |
|---|--------|--------|-----------|
| 1 | Splash | activity_splash | app start (2 sec → Login) |
| 2 | Login | activity_login | Splash, Logout |
| 3 | Create Account | activity_create_account | Login |
| 4 | Home | activity_home | Login / Guest, bottom nav |
| 5 | Plan Your Route | activity_plan_route | Home search bar, bottom nav "Search" |
| 6 | Route Results | activity_route_results | Plan Your Route → Search |
| 7 | Route Journey (On Your Way) | activity_route_journey | Route Details → Start Navigation, Map → Start |
| 8 | Bus Stations | activity_bus_stations | Plan Your Route → "Bus Stations" tab |
| 9 | Station Details | activity_station_details | Home / Bus Stations / Favorites |
| 10 | Favorites | activity_favorites | Profile |
| 11 | Trip History | activity_trip_history | Profile |
| 12 | Request a Taxi | activity_request_taxi | Home |
| 13 | Payment / Barcode | activity_payment | Home QR button, Profile |
| 14 | Chat with OnTime AI | activity_chat | Home, bottom nav "AI Chat" |
| 15 | Notifications | activity_notifications | Home bell icon |
| 16 | Profile | activity_profile | bottom nav "Profile" |
| 17 | Settings | activity_settings | Home / Profile gear icon |
| 18 | Report an Issue | activity_report_issue | Settings → File a Complaint |
| 19 | Line Details | activity_line_details | Station Details lines, Plan Your Route → "Lines" tab |
| 20 | Route Details | activity_route_details | Route Results, Chat → Show route |
| 21 | Map | activity_map | bottom nav "Map", View on map |
| 22 | Taxi Tracking | activity_taxi_tracking | Request a Taxi |
| + | Personal Information, Travel Preferences | activity_personal_info, activity_travel_preferences | Profile (extra – not in the designs) |

Shared bottom navigation: `layout/view_bottom_nav.xml`, wired in `BaseActivity.setupBottomNav()`.

## Where things are
- `res/values/colors.xml` – the palette (change colors in one place).
- `res/values/styles.xml` – reusable styles: buttons, cards, rows, segmented tabs, badges.
- `res/drawable/ic_*.xml` – Material icons (Apache 2.0). `map_*`, `img_station`, `img_qr`, `img_city` are **placeholder drawings** – replace with Google Maps / real images later.
- `BaseActivity.java` – helpers: `go()`, `goAndClear()`, `toast()`, `setupSegments()`.

## Guesses / differences from the designs
- Taxi type options (Standard / Premium / Van): labels unreadable in the design image.
- Prices shown in ₪ instead of $.
- Chat: user messages on the right (purple), AI on the left – the design mixes sides.
- Added items described in the proposal text but missing from the pictures:
  bell icon on Home (→ Notifications), "File a Complaint" in Settings, "Alternative route" + delay alert
  on Route Journey, "Recommended" tag and transfer-risk warning on Route Results, "Plan a similar trip"
  on Trip History, quick-reply suggestions in Chat, "Plan from here" on Map, bottom nav on the Map screen.
- Uses only the Android framework (no AppCompat / Material libraries yet).
