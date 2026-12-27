NEXUSGRAM — MIDNIGHT AURORA UI PHASE 1

This overlay adds the first working theme-aware UI layer to the existing Axygram source.

Included:
- Theme.java registers two selectable themes: Midnight Aurora and Aurora Light.
- midnight_aurora.attheme: deep navy surfaces, cyan/violet accents, readable contrast.
- aurora_light.attheme: light surfaces with matching cyan/violet accents.
- DrawerProfileCell.java uses Aurora Light / Midnight Aurora as the first-install day/night toggle pair.
- DialogsActivity.java uses active theme colors for the main canvas, action-bar tint and floating action button.
- DialogCell.java uses active theme colors for glass chat cards and selection state.
- ChatActivity.java uses the active theme accent for compose/action overlays.
- ProfileActivity.java uses the active theme for its option-sheet scrim.

Apply this ZIP by extracting it into the root of ~/Axygram. It contains only the files listed
above. Do not replace the whole repository. Do not remove existing custom feature code.

Important scope note:
This phase makes the existing screens and glass-card treatment follow the new dark/light palettes.
It does NOT yet replace Telegram's navigation structure with a new floating bottom bar, nor does
it fully rearrange every settings/profile screen. The full visual redesign remains in progress.

Build note:
The source was checked for malformed theme entries and stale hard-coded colors in the touched
screens. A Gradle Java compile could not be run in this environment because the Gradle 7.5.1
wrapper distribution was not cached and network access was unavailable. Run the existing GitHub
Actions build after applying the overlay; do not treat this ZIP as a successful APK build.
