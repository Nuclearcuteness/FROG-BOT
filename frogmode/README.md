# FrogMode 1.0.30 (Phone): decompiled source

Generated from `FrogMode-1.0.30-Phone.apk` (package `com.frogmode.skeleton`, versionCode 85, minSdk 22, targetSdk 36) with jadx 1.5.1, exported as a Gradle project (`--deobf --show-bad-code -e`).

What's here
- `app/src/main/java`: all classes, Java. The release build was shrunk with R8, so most app and library classes are renamed (`p123x4`, `AbstractC6567a`, ...). Classes kept by name include `com.frogmode.skeleton.MainActivity`, `ListeningService`, `OfflineMediaWorker`, and `com.anilili.*` (`MainActivity`, `ui.adaptive.TvFocusTargetElement`, `ui.manga.MangaChapterReminderWorker`, `playback.EpisodeDownloadService`). The UI is Jetpack Compose.
- `app/src/main/res`, `AndroidManifest.xml`: decoded resources and manifest.
- `app/src/main/assets`: catalog and seed data (`catalog-seed.json`, `manga_seed*.json`, `skeleton_movie_tv_seed.json`, `id-map.json`, `master-playback-routes.tsv`, `artist-accounts/`), licences, baseline profile.
- `app/src/main/lib`: bundled native libraries (androidx graphics path, datastore counter, secp256k1-jni).

Caveats
- This is a reference copy, not a ready-to-build project. jadx finished with 49 errors, and 4,145 files carry `JADX WARN` notes or "Code decompiled incorrectly" blocks, and R8's renaming means names must be rebuilt by hand.
- If you still have the original source or the R8 `mapping.txt` for this build, re-running jadx with the mapping restores the original names.
