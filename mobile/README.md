# RustCord Android (ARM64, Lite)

This is an isolated Android port; the desktop application and its dependencies remain unchanged.

## Target

- Android **ARM64 only**: Rust target `aarch64-linux-android`.
- Lightweight first milestone: sign-in/session foundation, server list, text channels, messages, profiles and image attachments.
- Voice/video calls, screen sharing, plugins, desktop overlays, tray integration, game detection and desktop-specific features are out of scope for the first release.

## Architecture

The mobile client is being built as a Rust-first application. The new `rustcord-mobile` crate contains the mobile UI layer and Android bridge. It deliberately does not depend on the desktop `rustcord` binary: that binary currently uses desktop windowing, credential-store, clipboard, media and platform integrations that cannot simply be compiled for Android.

The existing Discord API and authentication crates must be audited and split into Android-compatible shared modules before they can be reused. Do not assume the desktop backend is Android-ready.

## Build status

The first commit establishes the isolated Rust mobile crate and an ARM64 Android cross-compilation check. **It does not yet produce an installable APK.** The APK packaging, Android lifecycle integration, secure token storage, network integration and device testing are subsequent milestones. CI must not publish a placeholder APK.

## Local toolchain

Install Rust stable, Android SDK/NDK and `cargo-ndk`, then run:

```sh
rustup target add aarch64-linux-android
cargo install cargo-ndk
cargo ndk -t arm64-v8a build --release --manifest-path mobile/rustcord-mobile/Cargo.toml
```

The Android NDK must be configured using the environment variables documented by cargo-ndk.

## License

The parent repository is licensed under PolyForm Noncommercial 1.0.0. The Android port must preserve the applicable notices and license restrictions.
