# Part A — Cucumber BDD (Shopping Cart)

**Course:** CSE482 — Automated Software Testing
**Stack:** Java 17+, Maven, Cucumber 7, JUnit 5
**System Under Test:** `shop.Cart` — a pure Java shopping cart (no Spring, DB or browser).

Behaviour-Driven Development suite for a shopping cart, covering Task 1
(Gherkin + Cucumber basics) and Task 2 (intermediate Cucumber: outlines, data
tables, custom parameter types, hooks, tags, reporting and shared state).

---

## 1. Prerequisites

- JDK 17 or newer — check with `java -version`
- Maven 3.8+ — check with `mvn -v`

## 2. Setup & run commands

```bash
# Run the whole suite (this is all the grader needs)
mvn test
```

`mvn test` runs `runner.RunCucumberTest`, which is annotated with
`@Suite`, `@IncludeEngines("cucumber")` and `@SelectClasspathResource("features")`.

### Run scenarios by tag (Task 2E)

```bash
# Smoke scenarios only
mvn test -Dcucumber.filter.tags="@smoke"

# Regression scenarios only
mvn test -Dcucumber.filter.tags="@regression"

# Negative scenarios only
mvn test -Dcucumber.filter.tags="@negative"

# Everything EXCEPT the negative scenarios (exclude a group)
mvn test -Dcucumber.filter.tags="not @negative"
```

Default configuration (glue package, plugins, default tag filter) lives in
[`src/test/resources/junit-platform.properties`](src/test/resources/junit-platform.properties).

## 3. Reports (Task 2F)

After `mvn test`, reports are written to:

- `reports/cucumber.html` — open this in a browser
- `reports/cucumber.json`

These are placed outside `target/` so they are committed to the repository.

---

## 4. Business rules (System Under Test)

| Area | Rule |
|------|------|
| Catalogue | Pen $2, Notebook $5, Backpack $40, Headphones $60. Max 10 of any one item. |
| Adding | Quantity ≥ 1 (else *"Quantity must be at least 1"*). Re-adding increases quantity. Over 10 → error. |
| Discounts | `SAVE10` = 10% off any subtotal. `SAVE20` = 20% off **only** when subtotal ≥ $100. Anything else → *"Invalid code"*. |
| Shipping | $5, but free when the discounted subtotal is ≥ $50. Empty cart totals $0. |

---

## 5. Project structure

```
part-a-cucumber/
├── pom.xml
├── src/
│   ├── main/java/shop/
│   │   └── Cart.java                     # SUT - all business logic
│   └── test/
│       ├── java/
│       │   ├── runner/RunCucumberTest.java   # @Suite runner (1A)
│       │   └── steps/
│       │       ├── World.java                # shared state (2G)
│       │       ├── Hooks.java                # @Before/@After/@AfterStep (2D)
│       │       └── CartSteps.java            # step definitions + @ParameterType
│       └── resources/
│           ├── junit-platform.properties     # glue, plugins, tags (2E/2F)
│           └── features/
│               ├── cart.feature              # Task 1 scenarios
│               ├── negative.feature          # Task 1E negatives + exact errors
│               └── discounts.feature         # Background, Outline, Data Tables (2A/2B)
└── reports/                                   # generated HTML/JSON (after mvn test)
```

---

## 6. Requirement coverage

| Sub-task | Where |
|----------|-------|
| 1A Setup + runner | `pom.xml`, `runner/RunCucumberTest.java` |
| 1B Feature file, ≥6 scenarios, Given/When/Then/And/But | `features/cart.feature` |
| 1C Step defs, Cucumber Expressions `{string}`/`{int}`/`{double}`, ≥8 reused steps | `steps/CartSteps.java` |
| 1D Implementation, logic kept out of steps | `shop/Cart.java` |
| 1E 3 negative scenarios (qty 0, 11th unit, absent after removal) | `features/negative.feature` |
| 2A Background + Scenario Outline (≥6 rows) | `features/discounts.feature` |
| 2B Data Table step read with `asMaps()` | `theCustomerAddsTheseItems` in `CartSteps.java` |
| 2C Custom `@ParameterType` (`money` like `$12.50`) used in ≥2 steps | `money()` in `CartSteps.java` |
| 2D `@Before` / `@After` / `@AfterStep` using `Scenario` | `steps/Hooks.java` |
| 2E Tags `@smoke`/`@regression`/`@negative` + commands | this README + feature tags |
| 2F HTML + JSON reports | `junit-platform.properties` → `reports/` |
| 2G `cucumber-picocontainer` shared `World`, 3 error rules checked | `World.java`, `CartSteps.java`, `negative.feature`, `discounts.feature` |

---

## 7. Submission checklist

- [x] `pom.xml`, `src/main`, `src/test` (features, steps, runner, `junit-platform.properties`)
- [x] HTML report under `reports/`
- [x] This README (setup, run commands, tag commands)
- [ ] Screenshot of all scenarios passing (`mvn test`)
- [ ] Screenshot of one tag run (e.g. `mvn test -Dcucumber.filter.tags="@smoke"`)
```
