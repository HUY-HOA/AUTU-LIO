# Security policy

## Reporting a vulnerability

Do not publish credentials, exploit details, personal information, or an unpatched vulnerability in a public Issue or Discussion.

Use GitHub private vulnerability reporting:
1. Open the repository's Security tab.
2. Select Report a vulnerability.
3. Include the affected commit/version, reproduction steps, impact, and a safe proof of concept.

Do not send signing keystores, passwords, Cloudflare API tokens, Worker secrets, Google OAuth credentials, customer data, or session tokens in a report.

## Confidential reporting

When this repository is public and GitHub Private Vulnerability Reporting is enabled, use **Security → Report a vulnerability**. GitHub's private vulnerability reporting is for public repositories; it is not a reporting channel after this repository is made private. If the repository is private, do not publish details in Issues or Discussions. Contact the maintainer through an established private channel without sending credentials or customer data.

## Supported code

Security fixes are applied to the main branch. This repository has been public. Switching it to private cannot revoke clones already downloaded or public copies outside the repository. Treat any previously exposed credential as compromised.

## Current backend status

- The Worker source includes approximate per-IP rate limits for the unauthenticated Google challenge and login endpoints. Cloudflare evaluates these counters separately by location, so this reduces abuse but is not a strict global limit; shared mobile carrier IPs can affect multiple legitimate users.
- Production status was re-verified on 22 November 2026: Worker `autu-lio-auth-api` version 22 serves 100% traffic, and the APAC D1 database `autu_lio_auth` has migrations `0001`–`0008` recorded. Existing D1, rate-limit, public-variable and secret bindings were verified after deployment. Source-level Worker checks passed; end-to-end Android usage still requires installing the new APK and testing a CUSTOMER account on a registered device.
- `GOOGLE_CLIENT_ID` is a public OAuth Web Client ID stored as a Worker variable in `backend/wrangler.jsonc`, not a Secret.
- `OWNER_GOOGLE_SUB` and `PACKAGE_MASTER_KEY_V1` remain Cloudflare Worker secrets and must never be committed to Git or embedded in the APK. `OWNER_GOOGLE_SUB` is the verified Google OpenID Connect `sub` claim; email is not an owner credential.

## Additional API protections

- All authenticated API requests use a per-account Cloudflare rate limit keyed by the verified session user ID. Standard requests consume one unit, broad list operations consume three, and package download/source operations consume ten.
- Sessions expire after 90 days absolutely or 30 days without activity. The Worker enforces both limits; signing in again with Google creates a new session.
- Cloudflare Worker rate-limit counters are approximate and local to each Cloudflare location, not a strict global quota.

- API responses use `Cache-Control: no-store`, `Referrer-Policy: no-referrer`, `X-Content-Type-Options: nosniff`, `X-Frame-Options: DENY`, a restrictive Content Security Policy, same-origin resource policy, a restrictive Permissions Policy and HSTS.
- Browser CORS accepts only exact configured origins. A wildcard origin is not accepted.
- Invitation preview tokens are no longer accepted in URL query strings. Invitation acceptance remains a signed-in POST operation so bearer-like invitation tokens are not placed in browser history or URL logs.
- The Android API client refuses non-HTTPS base URLs and does not follow HTTP redirects, preventing bearer session headers from being forwarded to a redirected host.

## Security boundaries

- Authentication, owner role, permissions, licenses and device enrollment are enforced by the Cloudflare Worker, not by Android UI state.
- Never commit .dev.vars, Wrangler local state, API tokens, Google OAuth secrets, master encryption keys, release keystores, or signing passwords.
- Do not store production customer data, sessions, device private keys, or unpublished packages in Git.
- Treat every public APK as inspectable. R8 and package encryption reduce exposure but cannot guarantee secrecy after code is running on a device.
- A change in source is not a production security fix until the Worker, D1 migrations, secrets and Android release have been deployed and verified.
