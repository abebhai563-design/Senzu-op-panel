# SENZU PANEL — Android Studio / GitHub Actions project

This is a standalone aim-practice trainer, not a Free Fire mod or cheat. It does not read game memory, draw ESP over another app, automate aiming, or bypass anti-cheat.

## Build APK for free using an Android phone (GitHub Actions)

1. Extract this ZIP on your phone (for example, with your file manager).
2. In Chrome, open https://github.com and create a free account or sign in.
3. Create a new **public** repository named `SenzuPanel`.
4. Upload the extracted project files and folders to the repository. Make sure `.github/workflows/build-apk.yml` is included. GitHub's web uploader may be awkward on mobile; use the browser's desktop-site option if needed.
5. Open the repository's **Actions** tab.
6. Select **Build SENZU Panel APK**, tap **Run workflow**, then confirm.
7. Wait for the workflow to finish successfully.
8. Open that workflow run and download the artifact named `SENZU-PANEL-debug-apk`.
9. Extract the artifact ZIP; inside is `app-debug.apk`. Tap it to install. Android may ask you to allow installs from your browser or file manager.

GitHub Actions provides limited free build minutes for public repositories. Keep the repository public to use the free hosted runner without a paid plan.

## Demo access
The first screen accepts the local demo key `SENZU-2026`.
The ADMIN button lets you change the key stored on this device. This is not secure online key management; production key validation needs a backend server.

## Subscribe to Senzu
The subscription prompt is informational. Add your actual YouTube/channel URL before publishing; no URL was supplied.

## Included app behavior
- Key verification screen and local key management
- Subscribe to Senzu prompt
- Standalone aim-practice trainer with target tapping and score tracking

This is not a compiled APK. The workflow builds a debug APK from source.
