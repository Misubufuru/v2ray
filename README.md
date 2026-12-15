# V2Ray SlowDNS (Android starter)

Android starter project for a future V2Ray + SlowDNS client.

## Current status

This repository currently contains a buildable UI and Android VPN service declaration scaffold. It is **not yet a working VPN client**.

Not implemented yet:
- Xray/V2Ray core integration (VMess/VLESS)
- SlowDNS tunnel protocol and compatibility layer
- TUN interface creation, routing, DNS forwarding, and traffic lifecycle
- Secure profile import/export and connection testing

The Connect button is intentionally disabled until the networking engine is implemented. Do not use this build as a VPN.

## Build APK

1. Open the **Actions** tab in this repository.
2. Select **Android build**.
3. Press **Run workflow** (or push a commit to `main`).
4. Open the completed run and download the `V2RaySlowDNS-debug` artifact.

## Requirements

- JDK 17
- Android SDK 35
- Gradle 8.9

## License

No third-party engine code is bundled in this starter. Add dependencies only after reviewing their licenses and distribution requirements.
