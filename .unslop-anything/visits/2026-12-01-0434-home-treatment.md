# Home and company profile treatment

**Direction**
- Product: A directory and catalog for prospective buyers exploring the holding group’s business units.
- Use: Quick browsing and sales contact on Android, often one-handed.
- Character: Precise, industrial, credible.
- Bright spot: Real product and production imagery.
- Signature: Each business unit’s own accent color.

**Changes**
- Home: Removed the duplicate decorative unit-logo strip; the full clickable directory remains the route to each unit. Kept the industrial dark hero legible in both themes and made its buttons adapt with it.
- Company profiles and switcher: Unit accent text now lightens in dark mode while unit containers use the dark surface token. Muted text uses an accessible text color instead of Material’s decorative outline color.
- Shared controls: Raised the top-bar, switcher-close, and 44dp directory controls to at least 48dp. Flexible minimum heights and wrapping keep text from clipping at large font sizes.
- Navigation: The logo is no longer an unlabeled Admin shortcut. The existing switcher retains its labeled “Admin CMS” entry and still navigates to Admin.
- Dark-mode foregrounds: Kept white foregrounds on brand-color and WhatsApp-green fills instead of using the dark surface token as text.
- No phone numbers or inquiry data were changed.

**After review**
- Score: **17/24 — Outpatient** · Task path 4 · Truth 1 · Native fit 3 · States and input 2 · Access 3 · Specificity 4.
- Light mode at default text size and dark mode at 2× text were inspected on the Pixel 10 Pro XL AVD. The directory-to-profile action, switcher, back control, and Admin entry were tapped. Large text wrapped through the home, profile, and switcher without clipping the changed header controls.
- Contrast calculations: `Slate500` on white is 4.83:1; the lowest unit accent/container pair is Globalindo at 4.51:1. Dark-mode unit text uses a lightened accent on the dark surface.
- `:app:assembleDebug` succeeded. The mobile detector scanned 22 files; its sole `drawer-nav` hit is the existing bottom-sheet switcher, which serves six units, Admin, and group contacts, so it was retained.
- A debug-emulator `dumpsys gfxinfo` run after reset measured 49/49 janky frames (100%), 97ms median and 800ms 90th-percentile frame time across the cold-start/navigation pass. The high-resolution virtual GPU and debug build make this unsuitable as a production performance result, but it is a warning that needs a physical-device/profile-build follow-up.
- The Admin route opened, but its WebView content was still blank/loading during the short emulator check.

**Remaining blockers**
- The bundled sequential-looking WhatsApp numbers are still unverified. This was deliberately left untouched under the earlier request to hold off; Truth cannot score higher until the holding and six unit numbers are verified and checked against server/admin data.
- Access is not a perfect score: TalkBack traversal was not tested. States and input remain partial; the Admin WebView did not finish loading in the emulator check.
- No physical device, release/profile build, or fresh-context reviewer was available. Performance is not considered healthy.

**Self-check**
- Product identity: The unit-specific logos, colors, product photography, and industrial copy still make the screens specific to this group.
- Neighbor test: A competing catalog would not naturally use these exact six business-unit accents and production images.
- Containers: Removed one decorative logo strip; retained the directory cards because they are the actual unit-selection controls.
- Color: Neutral and accent roles retain contrast in both themes; brand colors remain meaningful.
- Dots and pills: No new status-only colors were added.
- Top task: The unit directory and profile action remain in the same path; the Admin shortcut is now labeled in the existing switcher.
- Detector: One `drawer-nav` hit, triaged as a false positive for the six-unit bottom-sheet switcher.
- Fresh look: No delegated reviewer was run in this environment.
- Not checked: TalkBack, physical-device behavior, production performance, backend phone-number parity, and completion of the Admin WebView load.
