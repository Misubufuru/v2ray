# V2Ray Android build

This repository contains the earlier V2Ray + SlowDNS UI scaffold and a GitHub Actions workflow that builds an installable Android V2Ray client APK from the upstream [2dust/v2rayNG](https://github.com/2dust/v2rayNG) project with its Xray core.

## Build the connect-capable V2Ray client

1. Open the **Actions** tab.
2. Select **Build Android APK**.
3. Choose **Run workflow** on branch `main`.
4. When the run finishes, open it and download the `V2Ray-Android-APK` artifact.
5. Install the APK and import a valid VMess/VLESS profile or subscription for a server you control.

The artifact is a debug-signed F-Droid-flavor build for sideloading/testing. It uses upstream v2rayNG rather than the custom UI scaffold.

## SlowDNS status

**HTTP Custom-compatible SlowDNS is not implemented in this build.** SlowDNS needs a compatible DNS-tunnel protocol and server-side configuration; it cannot be made functional by entering only a DNS address, NS, and public key. I won't label it as working until it has been implemented and tested against a compatible server.

## License

The built Android client is based on v2rayNG, licensed under GPL-3.0. See the upstream project for its license and notices.
