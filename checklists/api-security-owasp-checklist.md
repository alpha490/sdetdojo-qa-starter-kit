# API Security & OWASP QA Checklist

- [ ] Unauthenticated requests return `401 Unauthorized` (zero stack trace)
- [ ] Cross-user IDOR/BOLA swap returns `403 Forbidden`
- [ ] Expired, tampered & `alg:none` JWTs rejected with `401`
- [ ] Rate limiting returns `429 Too Many Requests` + `Retry-After`
- [ ] `POST`/`PUT`/payment calls enforce idempotency on retry
- [ ] JSON schema, nullability, boundary values & extra-field handling tested
- [ ] CORS restricts origins (no credentialed wildcard `*`)
- [ ] Security headers checked: `CSP`, `HSTS`, `X-Content-Type-Options: nosniff`, `HttpOnly/Secure/SameSite`
- [ ] SQL/NoSQL/XSS payloads escaped safely
- [ ] CI reports redact `Authorization`, `Cookie` & API keys

Practice offline: [JWT Decoder](https://sdetdojo.in/jwt-decoder.html) | [API Challenges](https://sdetdojo.in/api-testing-practice-challenges.html)
