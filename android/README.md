# Android test APK

The app is packaged in a small Android WebView wrapper and loads the web files
from this repository. It needs an internet connection for its external fonts,
styles, and YouTube metadata.

To build an APK, open the **Build Android APK** workflow in GitHub Actions and
select **Run workflow**. When the run finishes, download the
`lyrical-vault-debug-apk` artifact and install `app-debug.apk` on the phone.
This is a debug build intended for testing, not a Play Store release.

Song data remains in the app's local storage. Use the in-app backup and import
controls to save or restore a JSON backup.
