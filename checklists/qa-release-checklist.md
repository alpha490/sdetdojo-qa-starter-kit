# QA & Release Checklist (Copy into GitHub PRs)

- [ ] Critical auth & signup smoke paths green
- [ ] Core revenue / checkout / CRUD flows verified
- [ ] API schema, required fields & types validated
- [ ] Negative auth tested: `401` (bad token) & `403` (IDOR)
- [ ] Rate limit (`429`) & idempotency retry checked
- [ ] Database migration tested on staging & reversible
- [ ] Zero duplicate records or orphan rows in SQL check
- [ ] Staging vs prod env/config diff verified
- [ ] No secrets, API keys or PII exposed in logs/client
- [ ] HTTPS, CSP, HSTS & `Secure`/`HttpOnly` cookies audited
- [ ] Mobile viewport (`390px`) & zero horizontal overflow
- [ ] Keyboard focus, `alt` text & `4.5:1` WCAG contrast ok
- [ ] `p95` latency & error-rate smoke gate green
- [ ] Feature flags & kill switch verified
- [ ] Rollback plan documented & tested
- [ ] Error alerting & dashboard links live post-deploy

_Free interactive version: [sdetdojo.in/tools.html](https://sdetdojo.in/tools.html)_
