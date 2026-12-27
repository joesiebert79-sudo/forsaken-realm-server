# Quarter Mile update server

Deploy this folder from a Git repository to Render as a free Node web service. The permanent manifest URL will be:

`https://quarter-mile-updates.onrender.com/quarter-mile/release.json`

Put each signed APK in `releases/`, update `release.json` with its version, filename and SHA-256, then deploy. The Android app checks this manifest on launch. Keep the same signing keystore for every APK.
