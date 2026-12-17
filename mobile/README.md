# RustCord Android (ARM64, Lite)

This is an isolated Android port; the desktop application and its dependencies remain unchanged.

## Target

- Android **ARM64 only**: Rust target `aarch64-linux-android` and Android ABI `arm64-v8a`.
- Lightweight first milestone: sign-in/session foundation, server list, text channels, messages, profiles and image attachments.
- Voice/video calls, screen sharing, plugins, desktop overlays, tray integration, game detection and desktop-specific features are out of scope for the first release.

## Architecture

The mobile Rust crate is isolated from the desktop `rustcord` binary. A thin Android Activity currently hosts the app lifecycle and simple navigation; the native library and JNI bridge are implemented in Rust. The Rust crate retains the egui mobile UI foundation for a later native renderer integration.

The desktop application depends on platform-specific windowing, credential-store, clipboard and media integrations. Those components are not assumed to be Android-compatible. The existing Discord API/authentication crate must be audited and split into Android-compatible shared modules before it can be reused.

## Current milestone

The repository now contains an Android Gradle application, launcher Activity, Rust JNI library bridge, ARM64-only ABI configuration and a GitHub Actions job that assembles a debug APK and uploads it as the `RustCord-Android-ARM64-debug` artifact.

**The APK at this stage is an installable app shell, not yet a connected Discord client.** Authentication, secure token storage, server/channel loading, message transport, image attachments and device testing remain subsequent milestones. Do not describe the shell as a functional Discord client.

## Build

Install Rust stable, Android SDK/NDK, JDK 17, Gradle 8.9 and `cargo-ndk`, then run:

```sh
rustup target add aarch64-linux-android
cargo install cargo-ndk --locked
cargo ndk -t arm64-v8a -o android/app/src/main/jniLibs build --release --manifest-path mobile/rustcord-mobile/Cargo.toml
gradle -p android assembleDebug
```

The debug APK is written to `android/app/build/outputs/apk/debug/app-debug.apk`.

## License

The parent repository is licensed under PolyForm Noncommercial 1.0.0. The Android port must preserve the applicable notices and license restrictions.
