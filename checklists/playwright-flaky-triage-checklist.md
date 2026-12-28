# Playwright Flaky-Test Triage Checklist (CI vs Local)

Run through these 16 root-cause checks before raising `retries`:

- [ ] Replaced `waitForTimeout()` sleeps with web-first `expect()` assertions
- [ ] Switched brittle CSS/XPath chains to `getByRole()` / `getByLabel()` / `data-testid`
- [ ] Verified locators resolve strictly to 1 unique element (no `.nth()` drift)
- [ ] Enabled `trace: 'on-first-retry'` & `screenshot: 'only-on-failure'`
- [ ] Isolated test data per worker (unique IDs, no shared mutable DB rows)
- [ ] Blocked or mocked flaky third-party analytics/ads/font CDNs
- [ ] Waited for API response or loading spinner dismissal before asserting
- [ ] Verified `storageState` auth cookies aren't expired or rate-limited
- [ ] Confirmed Docker runs with `--ipc=host` or adequate `/dev/shm`
- [ ] Reproduced locally with `--repeat-each=10 --workers=4`
- [ ] Checked CSS animations/transitions aren't shifting buttons mid-click
- [ ] Pinned exact browser & Node versions matching CI container
- [ ] Removed execution-order dependencies across tests in a file
- [ ] Properly awaited every Promise (no missing `await`)
- [ ] Quarantined infra flakes with explicit owner & SLA ticket
- [ ] Verified UTC timezone & locale parity between local and CI runner

---
Companion free QA workspace: [sdetdojo.in/tools.html](https://sdetdojo.in/tools.html) | [Bug Hunt Triage Game](https://sdetdojo.in/bug-hunt.html)
