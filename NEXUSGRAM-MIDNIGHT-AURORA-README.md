# Nexusgram — Midnight Aurora UI work package

## Included in this package
- New Nexusgram neon cyan/violet launcher artwork in all standard Android densities.
- Android adaptive launcher icon resource.
- Default launcher alias points to the new Nexusgram icon.
- Existing Nexusgram app name and palette resources are retained.

## Important status
This package updates the launcher branding only. It does **not** claim that every Telegram screen has already been redesigned. The complete Home/chat/drawer/settings/profile/floating-navigation redesign needs separate source-level implementation and regression testing; existing messaging and custom features must remain intact.

## Build
1. Extract this ZIP.
2. Review changes with `git diff --check` and inspect `TMessagesProj/src/main/AndroidManifest.xml`.
3. Copy the changed files into your repository, preserving your `.git`, local signing setup, and GitHub Actions secrets.
4. Commit and push to `rewrite`.
5. Run the existing **Build NEXUSGRAM APK** GitHub Actions workflow.

Do not upload keystores, passwords, API keys, or local signing files to the repository.
