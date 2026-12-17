# RustCord Android ARM64

This is the first installable Android host for the isolated Rust mobile crate.

## Build

The app targets **arm64-v8a only** and uses a small Android Activity as the lifecycle/UI host. The native library and JNI bridge are built from Rust.

With Android SDK/NDK, JDK 17, Gradle 8.9 and cargo-ndk installed:

```sh
cargo ndk -t arm64-v8a -o android/app/src/main/jniLibs build --release --manifest-path mobile/rustcord-mobile/Cargo.toml
gradle -p android assembleDebug
```

The debug APK is written to `android/app/build/outputs/apk/debug/app-debug.apk`.

## Current milestone

- Android launcher Activity and navigation between Servers, Messages and Profile.
- Rust native library loaded through JNI.
- ARM64-only package configuration.
- CI builds and uploads a debug APK artifact.

This is an installable shell, **not yet a connected Discord client**. Authentication, secure token storage, server/channel loading and message transport are subsequent milestones. No credentials are collected or stored by this shell.

The repository's PolyForm Noncommercial 1.0.0 license applies.
