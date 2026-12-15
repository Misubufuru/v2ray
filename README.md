# V2Ray SlowDNS Android

Android project for a planned HTTP Custom-compatible SlowDNS + SSH + Xray client.

## Current build

The GitHub Actions workflow builds the Android app in this repository and uploads a debug APK artifact named `V2Ray-SlowDNS-Prototype-APK`.

To run it manually:
1. Open the repository's **Actions** tab.
2. Select **Build Android APK**.
3. Choose **Run workflow** on branch `feature/slowdns-hc-engine`.
4. Download the artifact when the run succeeds.

## Important status

This is still an integration prototype, **not a functional tunnel client**:
- The Android screen and VPN service declaration are scaffolding.
- HTTP Custom SlowDNS protocol client is not yet integrated into the Android app.
- SSH forwarding and Xray proxy chaining are not yet wired into the VPN lifecycle.
- The Connect button remains disabled intentionally.

Do not use this build as a working VPN and do not treat a successful APK build as proof that tunneling works.

## Intended connection chain

`Android HTTP Custom SlowDNS client -> DNS tunnel -> VPS Tomato SSH on TCP/143 -> local SOCKS/forward -> Xray VMess WebSocket`

The VPS configuration and integration constraints are documented in [docs/slowdns-hc-engine-integration.md](docs/slowdns-hc-engine-integration.md).

## Security

Never commit server private keys, UUIDs, passwords, gRPC tokens, or account profiles. Supply credentials at runtime. Rotate any token that has been exposed in chat or logs.

## Licensing

The Android application scaffold is maintained in this repository. Any imported third-party engine must retain its license and notices. The candidate HTTP Custom client implementation under evaluation is MIT-licensed; compatibility with the deployed VPS server must be verified before integration.
