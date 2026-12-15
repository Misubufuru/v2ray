# SlowDNS HC engine integration notes

Status: protocol research / integration preparation. This is not yet a working Android tunnel.

## Confirmed VPS configuration supplied by the owner

- HTTP Custom SlowDNS service: `slowdns-hc`
- UDP bind: `0.0.0.0:5310`
- DNS zone: `ns3.misubufuruvpn.my.id`
- Server key file: `/etc/slowdns/server.key` (private; never copy into this repository)
- Forward destination: `127.0.0.1:143`
- DNS resolver used in the known-good HC profile: `1.1.1.1`
- A separate ordinary DNSTT service is listening on UDP 5300. Do not assume it is interchangeable with HC.

No account UUID, private key, public key, or other credentials are stored here.

## Protocol research lead

The public MIT-licensed repository https://github.com/winpotatoaja/superlite_core contains an implementation described as an OpenWrt HTTP Custom SlowDNS client. Its Go implementation documents this stack:

1. HTTP Custom DNS resource-record framing (QNAME data/poll markers and RR carriers).
2. KCP over the DNS packet transport.
3. Noise NK authenticated encryption.
4. smux v2 streams.
5. A local TCP listener that forwards accepted TCP streams through the tunnel.

The source tree also contains a C implementation and interoperability tests. This is a candidate implementation to evaluate, not proof that the VPS's installed `slowdns-hc` binary is wire-compatible. The exact protocol and license of the installed server binary have not yet been independently verified.

## Critical architecture question

The VPS server forwards the DNS tunnel to `127.0.0.1:143`. The Android client therefore gets a TCP stream to that remote service; it does not automatically create a SOCKS proxy or carry arbitrary V2Ray traffic by itself.

Before enabling Connect, implementation must establish the intended chain (for example, whether port 143 is SSH and whether an SSH dynamic-forward/SOCKS layer is expected before Xray). Do not silently substitute the VMess WebSocket endpoint or assume port 143 is a V2Ray endpoint.

## Android integration plan

- Build/pin an auditable HTTP Custom-compatible client engine for Android ABIs.
- Run it under the Android app's VPN service lifecycle, with DNS resolver, zone, and public key supplied by the user at runtime.
- Establish a local TCP/SOCKS bridge appropriate to the actual remote service.
- Start Xray only after the bridge is ready; stop both cleanly on disconnect.
- Keep credentials out of source, Git history, CI logs, and APK defaults.
- Add loopback protocol tests and an end-to-end test against the owner's server before enabling the Connect button.

## Current status

The existing repository workflow builds upstream v2rayNG and does not package the custom starter app. The starter UI's Connect action remains intentionally disabled. No claim of working Android SlowDNS HC support should be made until the end-to-end test passes.
