# Quarter Mile Android updater

This is the durable Android wrapper project. The game HTML is stored in `app/src/main/assets/index.html`; the native host checks `release.json` on every launch and preserves the build number used by the installed APK.

The default permanent HTTPS release URL is `https://quarter-mile-updates.onrender.com/quarter-mile/release.json`. Keep the same keystore in `signing/quartermile-release.keystore` for every release. Do not change the application ID or keystore after publishing.

The release server must publish the APK and a JSON manifest containing `version`, `apkUrl`, `sha256`, and `minNative`. Android still requires the user to approve APK installation; silent installation is not allowed for a normal app.
