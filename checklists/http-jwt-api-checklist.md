# HTTP Status Codes & JWT Security Checklist for QA (2026)

Zero-login browser references (no payload uploads):
- API Testing Practice Challenges (14 public APIs): https://sdetdojo.in/api-testing-practice-challenges.html
- Offline JWT Decoder (alg:none & exp checks): https://sdetdojo.in/jwt-decoder.html
- 17 Browser-Local QA Tools: https://sdetdojo.in/tools.html

## Essential HTTP Status Code Traps
- `400 Bad Request` vs `422 Unprocessable Entity`: malformed JSON/syntax vs syntactically valid payload failing business validation.
- `401 Unauthorized` vs `403 Forbidden`: missing/expired authentication vs authenticated user lacking role/tenant permission (test BOLA/IDOR!).
- `409 Conflict`: duplicate resource or optimistic-locking version clash.
- `429 Too Many Requests`: verify `Retry-After` header and idempotent retry behavior.
- `204 No Content`: assert empty body on DELETE/idempotent PUT.

## JWT Negative Security Checklist
- [ ] Reject `alg: "none"` (unsigned tokens must return `401`).
- [ ] Reject expired (`exp`) and premature (`nbf`) tokens with `401`.
- [ ] Validate `iss` (issuer) and `aud` (audience) so staging tokens fail in production.
- [ ] Swap `sub` / tenant ID across accounts to verify RBAC (`403`).
- [ ] Never paste staging or production JWTs into websites that upload tokens to remote servers.
