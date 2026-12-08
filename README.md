# Freedom Switch — Android prototype

This is the first UI-only prototype of Freedom Switch.

## Current scope
- Native Android/Kotlin app, no third-party runtime dependencies.
- Russian dark interface.
- Reports Android version and device ABIs.
- Does **not** create a VPN tunnel yet and does not route or intercept device traffic.

## Build
Requires JDK 17, Android SDK Platform 35, and Android Gradle Plugin 8.7.3.

```bash
gradle assembleDebug
```

APK output (after a successful build): `app/build/outputs/apk/debug/app-debug.apk`.

## Next engineering step
Integrate a pinned, audited sing-box Android core using its supported embedding/distribution approach, then implement Android `VpnService`, TUN lifecycle, profile import, health checks, fail-closed behavior, and tests. Do not add public/free proxy lists blindly; their operators, logging, availability, and safety must be evaluated.

## Security note
No credentials or server profiles are bundled. Never import configuration files from unknown sources.
