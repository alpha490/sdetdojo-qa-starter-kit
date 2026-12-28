# SDETdojo QA Automation Starter Kit (2026)

Runnable starter templates for **Playwright (TypeScript)**, **Selenium (Java)**, **REST Assured (Java)**, and **k6** — built as a companion to the free zero-login practice tools at **[sdetdojo.in](https://sdetdojo.in)**.

## Free Zero-Login Practice Tools (No Signup)

- **[Free QA & SDET Browser Tools](https://sdetdojo.in/tools.html)**
- **[Interactive SQL Interview Sandbox (SQLite WASM)](https://sdetdojo.in/sql-sandbox.html)** — 15 graded QA queries (JOIN, NULL, CTEs, `ROW_NUMBER`, `DENSE_RANK`)
- **[JSON Formatter, Validator & Diff Checker](https://sdetdojo.in/json-formatter.html)** — diff API payloads offline & auto-generate REST Assured / Playwright / Postman assertions
- **[Offline JWT Decoder & Security Audit](https://sdetdojo.in/jwt-decoder.html)** — inspect tokens locally with `alg:none`, `exp` and PII warnings
- **[Cron Expression Builder & Tester](https://sdetdojo.in/cron-builder.html)** — preview next 10 UTC runs for GitHub Actions, Jenkins & Kubernetes
- **[Spot the Flaky / Buggy Code](https://sdetdojo.in/bug-hunt.html)** — 12 real triage snippets across Java, Selenium, Playwright, SQL & CI/CD
- **[API Testing Practice Challenges](https://sdetdojo.in/api-testing-practice-challenges.html)** — 12 challenges paired with 14 public REST endpoints
- **[Free SDET Mock Interview Practice](https://sdetdojo.in/free-sdet-mock-interview.html)** — 1 free AI mock/week, 700+ Q&As, 306-MCQ readiness quiz & 90s spoken English lab
- **[90-Day SDET Interview Roadmap](https://sdetdojo.in/roadmap.html)** — 540 scenarios + zoomable skill mind map

## What's Inside This Repo

| Folder | Stack | Demonstrates | Guide |
| :--- | :--- | :--- | :--- |
| `playwright/` | TypeScript + Playwright | Role-based Page Object Model + clean auto-waiting test | [Playwright vs Selenium](https://sdetdojo.in/playwright-vs-selenium.html) |
| `selenium/` | Java + Selenium 4 | Explicit-wait Page Object Model (no brittle `@FindBy` / `Thread.sleep`) | [SDET Guides](https://sdetdojo.in/learn?cat=s-tool-selenium) |
| `rest-assured/` | Java + REST Assured | Thread-safe `RequestSpecification` + payload assertions | [API Challenges](https://sdetdojo.in/api-testing-practice-challenges.html) |
| `k6/` | JavaScript + k6 | Arrival-rate smoke test with `p95` and error-rate CI gates | [k6 vs JMeter vs Gatling](https://sdetdojo.in/k6-vs-jmeter-vs-gatling.html) |
| `cucumber/` | Gherkin BDD | Declarative `Scenario Outline` login feature (zero UI locator leaks) | [SDET Guides](https://sdetdojo.in/learn?cat=s-tool-manual-testing) |
| `docker/` | Docker Compose | Selenium Grid 4 Hub + Chrome node with `shm_size: 2gb` stability fix | [Docker Track](https://sdetdojo.in/learn?cat=s-tool-docker) |
| `.github/workflows/` | GitHub Actions | Lightweight CI smoke check verifying syntax and starter layout on push | [CI/CD Track](https://sdetdojo.in/learn?cat=s-tool-ci-cd) |
| `checklists/api-security-owasp-checklist.md` | Markdown Checklist | 10-point API auth, IDOR, JWT, CORS & header QA checks | [JWT Decoder](https://sdetdojo.in/jwt-decoder.html) |
| `checklists/playwright-flaky-triage-checklist.md` | Markdown Checklist | 16 CI-vs-local Playwright flake root-cause checks | [Bug Hunt](https://sdetdojo.in/bug-hunt.html) |
| `cheatsheets/sql-joins-qa-cheatsheet.md` | SQL Cheat Sheet | Orphan-row, duplicate, `DENSE_RANK` & `EXCEPT` QA validation queries | [SQL Sandbox](https://sdetdojo.in/sql-sandbox.html) |
| `templates/bug-report-template.md` | Markdown Template | Clean Jira / GitHub / Linear bug report format | [17 Free Tools](https://sdetdojo.in/tools.html) |

## Quick Start

### k6 Load Smoke Test
```bash
k6 run k6/smoke.js
```

### Playwright POM
```bash
npm init -y && npm i -D @playwright/test && npx playwright install chromium
npx playwright test playwright/login.spec.ts
```

### Selenium / REST Assured (Java)
Drop `selenium/LoginPage.java` or `rest-assured/UserApiTest.java` into any Maven/Gradle project with Selenium 4 / REST Assured 5 + JUnit 5.

## Free Study Hubs
- [SDET Interview Questions Hub (2026)](https://sdetdojo.in/sdet-interview-questions.html)
- [Java Coding Questions for SDET (183 Walkthroughs)](https://sdetdojo.in/java-coding-questions-for-sdet.html)
- [SQL Interview Questions for QA Testers](https://sdetdojo.in/sql-interview-questions-for-testers.html)
- [102 Searchable SDET Cheat Sheets](https://sdetdojo.in/cheatsheets.html)

## License
MIT — free to fork, star, and use in your interview portfolio.
