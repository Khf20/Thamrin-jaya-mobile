# Home and profile follow-up treatment

## Scope

Applied the fixes requested from the 2026-12-02 home/profile review. Kept the existing unit colors, local photography, and navigation.

## Changes

- Map actions now use each unit's `mapQuery` target, falling back to its readable address only when no map query exists. Recognized Google Maps URLs open directly; plain text continues to use a map search.
- Removed unverified Holding Group phone, email, WhatsApp, and operating-hour values from the visible contact actions. The home screen identifies the group contact as unconfirmed instead of presenting sample details as official.
- Cleaned a remote company name only when it ends with the same unit number supplied separately by Admin, preventing names such as “Globalindo … 01” from appearing in the app bar.
- Kept bundled companies when the API responds with only some known units; recognized remote entries update their bundled counterparts instead of replacing the whole directory.
- Added a compact, accessible catalog-sync status on home and company profiles for loading, synced, bundled-fallback, and stale states.
- Removed the duplicate product-detail inquiry action; the product card keeps its single “Minta penawaran” action.
- Read the current company from Compose state so a successful sync updates an already-open profile without requiring a navigation restart.

## Verification

- `:app:testDebugUnitTest :app:assembleDebug` — passed. The repository has no app unit-test sources, so no unit test cases ran.
- Installed the debug APK on `Medium_Phone_API_37.0`. Home and Globalindo profile rendered, the sync status appeared, and the company name displayed without the redundant unit number.
- Tapped the Globalindo location action. Google Maps opened and resolved the location query to Ledok, Kemiri Sewu, Pandaan, Pasuruan.
- `git diff --check` passed for the changed Kotlin files.
- The mobile detector scanned 23 files and reported only the existing `drawer-nav` notice; the menu is intentionally used for the six-unit switcher.

## Remaining external data

The Holding Group office location and official contact details are still unconfirmed. The group-map action remains removed; no group pin or contact number was inferred from a unit's information.

The online sync state and one unit map target were exercised. The offline/stale-state path, TalkBack, and performance were not tested on-device.
