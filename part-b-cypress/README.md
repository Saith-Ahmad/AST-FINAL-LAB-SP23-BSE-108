# Part B — Cypress End-to-End (E2E) Testing

**Course:** CSE482 — Automated Software Testing
**Framework:** [Cypress](https://www.cypress.io/)
**System Under Test (SUT):** [SauceDemo](https://www.saucedemo.com) — `standard_user` / `secret_sauce`

This repository contains a Cypress E2E test suite covering **Task 1 (UI / Functional
Testing)** and **Task 2 (Assertions, Aliases & Custom Commands)**.

---

## 1. Prerequisites

- [Node.js](https://nodejs.org/) 18+ (includes `npm`)
- Internet access (tests run against the live SauceDemo site)

## 2. Install

From inside this folder (`part-b-cypress/`):

```bash
npm install
```

This downloads Cypress (listed in `package.json`).

## 3. How to run the tests

**Interactive (Cypress Test Runner / browser):**

```bash
npm run cypress:open
```

Then pick **E2E Testing**, choose a browser, and click any spec.

**Headless (terminal — good for screenshots of passing runs):**

```bash
npm test
# or
npm run cypress:run
```

**Run only one task's specs:**

```bash
npm run test:task1   # Task 1 functional tests
npm run test:task2   # Task 2 assertions/aliases/custom-command tests
```

**Run a single spec:**

```bash
npx cypress run --spec "cypress/e2e/task1/login.cy.js"
```

---

## 4. Folder structure

```
part-b-cypress/
├── cypress/
│   ├── e2e/
│   │   ├── task1/                 # Task 1 — UI / functional tests
│   │   │   ├── login.cy.js        #   3 login tests
│   │   │   ├── navigation.cy.js   #   2 navigation tests
│   │   │   └── form.cy.js         #   1 checkout-form test
│   │   └── task2/                 # Task 2 — assertions, aliases, custom commands
│   │       ├── assertions.cy.js   #   be.visible / have.text / have.attr + negative
│   │       ├── aliases.cy.js      #   .as() alias practice
│   │       └── customCommands.cy.js  # uses cy.login custom command
│   ├── support/
│   │   ├── commands.js            # custom commands (cy.login, cy.loginAsStandardUser)
│   │   └── e2e.js                 # support file (imports commands)
│   └── fixtures/
│       └── users.json             # test credentials
├── cypress.config.js              # baseUrl + config
├── package.json
├── .gitignore
└── README.md
```

> Task 1 and Task 2 spec files are kept in **separate folders** for a clean,
> reviewer-friendly structure.

---

## 5. Task 1 — UI Test Suite (Functional Testing)

Six test cases. Each uses `cy.visit()`, `cy.get()` and `cy.should()`.

| # | Test | File | What it checks |
|---|------|------|----------------|
| 1 | Login Test 1 | `task1/login.cy.js` | Valid login lands on the Products (home) page |
| 2 | Login Test 2 | `task1/login.cy.js` | Wrong password shows an error banner |
| 3 | Login Test 3 | `task1/login.cy.js` | Empty fields show a "Username is required" validation message |
| 4 | Navigation Test 1 | `task1/navigation.cy.js` | Clicking a product opens its detail page; URL matches |
| 5 | Navigation Test 2 | `task1/navigation.cy.js` | Cart → back to Products in sequence; each heading correct |
| 6 | Form Test 1 | `task1/form.cy.js` | Checkout form submits and shows "Thank you for your order!" |

## 6. Task 2 — Assertions, Aliases & Custom Commands

| Requirement | File | Notes |
|-------------|------|-------|
| 3 assertion types | `task2/assertions.cy.js` | `be.visible`, `have.text`, `have.attr` — each on a different element |
| Negative assertion | `task2/assertions.cy.js` | `not.exist` on the error banner before any failed login |
| Alias practice | `task2/aliases.cy.js` | `cy.get(...).as('...')` then reused via `cy.get('@...')` |
| Custom command | `task2/customCommands.cy.js` + `support/commands.js` | `cy.login(user, pass)` replaces repeated steps |
| `beforeEach` hook | `task2/assertions.cy.js`, `task2/aliases.cy.js` | `cy.visit('/')` runs before every test |

---

## 7. Screenshots

Run `npm test` and capture the terminal summary (all specs passing), or
`npm run cypress:open` and screenshot the green runs in the browser. Save images
under a `screenshots/` folder in the repo before submitting.

---

## 8. Task 2 reflection — one difficulty and how I solved it

The hardest part was writing assertions that were specific enough to be
meaningful but not so brittle that they broke on small page differences. My first
attempts used generic CSS classes that matched several elements, so `cy.get()`
returned more than one node and the assertion became ambiguous. I solved this by
inspecting the page with the browser dev tools and switching to SauceDemo's stable
`data-test` attributes and unique IDs (for example `[data-test="error"]` and
`#login-button`). I also learned that Cypress automatically retries `cy.should()`
until it passes or times out, which removed the flaky waits I had added at first.
Finally, moving the repeated login steps into a custom `cy.login()` command and a
`beforeEach()` hook made the tests much shorter and easier to read.
