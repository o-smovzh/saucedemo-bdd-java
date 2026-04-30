# SauceDemo BDD Framework — Cucumber + Java

![Java](https://img.shields.io/badge/Java-11+-orange?logo=java)
![Cucumber](https://img.shields.io/badge/Cucumber-7.15-green?logo=cucumber)
![Selenium](https://img.shields.io/badge/Selenium-4.18-green?logo=selenium)
![TestNG](https://img.shields.io/badge/TestNG-7.9-blue)
![Maven](https://img.shields.io/badge/Maven-3.6+-red?logo=apachemaven)

A BDD test automation framework for [saucedemo.com](https://www.saucedemo.com) using **Cucumber**, **Selenium WebDriver**, **TestNG**, and **Maven** with **Page Object Model (POM)** architecture.

---

## Project Structure

```
saucedemo-bdd-java/
├── pom.xml
└── src/test/
    ├── java/
    │   ├── hooks/
    │   │   ├── DriverManager.java    # ThreadLocal WebDriver management
    │   │   └── Hooks.java            # Before/After scenario + screenshot on fail
    │   ├── pages/
    │   │   ├── BasePage.java
    │   │   ├── LoginPage.java
    │   │   ├── InventoryPage.java
    │   │   ├── CartPage.java
    │   │   ├── CheckoutPage.java
    │   │   └── MenuPage.java
    │   ├── steps/
    │   │   ├── LoginSteps.java
    │   │   ├── InventorySteps.java
    │   │   ├── CartCheckoutSteps.java
    │   │   └── LogoutSteps.java
    │   └── runner/
    │       └── TestRunner.java       # Cucumber + TestNG runner with tag config
    └── resources/features/
        ├── login.feature             # 6 scenarios incl. Scenario Outline
        ├── inventory.feature         # 7 scenarios
        ├── cart_checkout.feature     # 7 scenarios
        └── logout.feature            # 3 scenarios
```

---

## Feature Coverage

| Feature | Scenarios | Tags |
|---|---|---|
| Login | 6 (incl. Scenario Outline) | `@smoke` `@login` `@negative` |
| Inventory | 7 | `@smoke` `@inventory` |
| Cart & Checkout | 7 | `@smoke` `@cart` `@checkout` `@negative` |
| Logout | 3 | `@smoke` `@logout` |

---

## Prerequisites

- Java 11+
- Maven 3.6+
- Google Chrome installed

---

## Getting Started

```bash
# Clone the repo
git clone https://github.com/o-smovzh/saucedemo-bdd-java.git
cd saucedemo-bdd-java

# Run all scenarios
mvn clean test

# Run only smoke tests
mvn clean test -Dcucumber.filter.tags="@smoke"

# Run only login scenarios
mvn clean test -Dcucumber.filter.tags="@login"

# Run negative scenarios
mvn clean test -Dcucumber.filter.tags="@negative"
```

---

## Reports

HTML report is generated after every run:
```
target/cucumber-reports/cucumber.html
```

---

## Key Design Decisions

**ThreadLocal WebDriver** — `DriverManager` stores the driver in a `ThreadLocal`, making the framework safe for parallel execution. Each scenario gets its own browser.

**Hooks** — `@Before` initializes the driver, `@After` quits it and attaches a screenshot to the report if the scenario failed.

**Tags** — scenarios are tagged (`@smoke`, `@login`, `@negative` etc.) so you can run targeted subsets in CI without changing code.

**Scenario Outline** — the login feature uses `Scenario Outline` + `Examples` to run the same test with multiple user types — equivalent to TestNG's `@DataProvider`.

---

## Tech Stack

| Tool | Purpose |
|---|---|
| Java 11 | Language |
| Selenium WebDriver 4 | Browser automation |
| Cucumber 7 | BDD framework (Gherkin) |
| TestNG 7 | Test runner |
| Maven | Build & dependency management |
| WebDriverManager | Automatic ChromeDriver setup |

---

## Author

**Oleksandr Smovzh** — QA Automation Engineer  
[LinkedIn](https://linkedin.com/in/o-smovzh) · [GitHub](https://github.com/o-smovzh)
