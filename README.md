# Krishna AI Android starter

This is the first Android app shell for Krishna AI. It includes a dark chat interface and a GitHub Actions workflow that can build a debug APK.

## Important
The current version is a UI prototype, **not a connected ChatGPT-like AI**. It does not send messages to an AI model yet. A secure backend/API must be configured before real AI replies work. Do not put a private API key directly in the Android app.

## Build APK in the cloud
1. Create a GitHub account and a new repository named `KrishnaAI`.
2. Upload the contents of this ZIP to the repository (keep the `.github` folder).
3. Open the repository's **Actions** tab.
4. Select **Build Krishna AI APK** and tap **Run workflow**.
5. When it finishes, open the run and download the `KrishnaAI-debug-apk` artifact.
6. Extract the downloaded ZIP; the APK is inside.

The APK is an unsigned debug build for testing. A signed release APK is needed for wider distribution.
