# Home and company profile treatment

Verdict: The main task paths are clearer; the only visible WhatsApp number remains unverified, so its contact action stays hidden.

Stack: Android, Jetpack Compose.

Reviewed: Home directory and company profiles, including product inquiry. Code-only; no Android device was attached for a visual pass.

Score: 19/24 — Outpatient. Task path 4 · Truth 3 · Native fit ~3 · States and input ~3 · Access ~3 · Specificity 3. The native, states, and access scores are estimates because the screens could not be run.

Performance: Not profiled.

## Changes made

- **Home:** replaced the six repeated bordered directory cards with a compact, divided list of business units. The hero keeps the group identity and uses a clear primary action to reach the directory; its location action is secondary. Section labels and the top-bar subtitle now use sentence case.
- **Company profile:** removed tracked-cap labels and rendered product badges in sentence case. Category filters now expose their selected state to accessibility services, and product rows use stable keys so expanded specifications stay with the right product after filtering.
- **Inquiry actions:** replaced misleading “download PDF” labels with “Hubungi sales” and “Tanyakan detail produk.” The inquiry form is now a scrollable, keyboard-aware bottom sheet with labels attached to fields.
- **Contact truth:** cleared the unverified Holding Group and Globalindo WhatsApp values. Contact actions also reject the old sample number in both international and Indonesian local formats, including values received from catalog sync. When no verified number is available, WhatsApp actions are hidden and the inquiry path explains why.

## Detector

The detector scanned 22 source files. Its only hit was `drawer-nav` on the top-bar menu. This opens the existing business switcher sheet for six units and group actions; changing that navigation was not part of the approved treatment.

## Not checked

- No ADB device was attached. I could not verify screenshots, dark mode, large text, TalkBack, keyboard behavior, or touch interactions on a running app.
- Performance was not profiled.
- Holding Group and Globalindo still need official WhatsApp numbers before those actions can be enabled.

## Validation

- `:app:assembleDebug` passed. Gradle reported deprecation warnings for existing status-bar and icon APIs.
- `git diff --check` passed for the changed source files.
