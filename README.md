# Quarter Mile

This repository is now the permanent Quarter Mile Android app and update-server project.

It contains the Android wrapper, native updater, release manifest, Render deployment configuration, signing setup, and the Quarter Mile web game source.

The update manifest is served at `/quarter-mile/release.json`. Each release must keep the same Android signing key and include its APK SHA-256 in the manifest.
