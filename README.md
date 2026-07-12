# 🚀 OrangeHRM Automation Assessment Framework

A production-ready Hybrid Test Automation Framework built to validate the features of the OrangeHRM web application. This project automates both User Management workflows via the User Interface (UI) and Recruitment workflows utilizing backend Web APIs.

---

## 🏗️ Architectural Pattern & Core Design Decisions

This framework adheres to strict software engineering principles and design patterns to ensure high maintainability, low flakiness, and scalable test execution.

1. **Page Object Model (POM) Design Pattern**
   * Decouples the test logic from the page-specific UI layout elements (`Locators`).
   * Every web page is represented by its own isolated Java class expanding from `BasePage`.

2. **Custom Element Actions Wrapper (`ElementActions`)**
   * Centralizes element interactions (`click`, `type`, `selectFromDropdown`) to encapsulate exception handling and state management.
   * Incorporates an explicit wait layer natively into every interaction block to eradicate `StaleElementReferenceException` and timing sync errors.

3. **Dynamic Object Mapping Framework**
   * Leverages advanced, absolute-free relative `XPath` locators bound structural-neutrally to text labels (e.g., `//label[text()='Status']/ancestor::...`). This prevents brittle breakdowns when DOM indices change.

4. **Thread-Safe Context Driver Management**
   * Employs Java `ThreadLocal` wrapper around `WebDriver` inside `DriverFactory` to facilitate seamless, independent parallel testing pipelines without thread collision.

5. **Hybrid E2E Test Strategy (UI + Web APIs)**
   * Eliminates heavy API login mocks by adopting a hybrid pattern. The framework runs UI-driven authentication via the browser session, captures the dynamic state cookies and `X-XSRF-TOKEN` keys, and feeds them into the **Rest-Assured** client backend seamlessly.

---

## 📂 Project Structural Design

```text
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── api/            # Rest-Assured API Components (BaseApi, CandidateApi, Routes)
│   │   │   ├── base/           # Core foundations (BasePage Base structural wrapper)
│   │   │   ├── config/         # System configuration properties reader engine
│   │   │   ├── driver/         # ThreadLocal Driver Allocation Manager
│   │   │   ├── pages/          # Encapsulated Web Pages under Page Object Model
│   │   │   └── utils/          # Core Helpers (WaitUtils, Data Generators, JSON Parser)
│   │   └── resources/          # Execution configurations (config.properties)
│   └── test/
│       ├── java/
│       │   ├── base/           # Framework Initialization Hooks (BaseTest setup/tearDown)
│       │   ├── listeners/      # System Event hooks (TestListener capturing failures)
│       │   └── tests/          # Modularized Test Suites (AdminTest, CandidateApiTest)
│       └── resources/
│           └── testData/       # Dynamic JSON Data Engine Files (AdminData.json, etc.)
└── pom.xml                     # Maven project configuration file dependencies
```

---

## 🛠️ Prerequisites & System Setup

Ensure you have the following software engines configured on your local operating environment before driving execution profiles:

* **Java Development Kit (JDK):** Version 17 or higher.
* **Apache Maven:** Version 3.8+ compilation build tool.
* **Google Chrome:** Installed locally matching the system pathing targets.

---

## ⚙️ Core Parameters Configuration

Modify the execution environmental variables inside `src/main/resources/config.properties`:

```properties
base.url=https://opensource-demo.orangehrmlive.com/
browser=chrome
headless=false
explicit.wait=15
```

---

## 🏃 Test Suite Execution Instructions

Execute full target coverage blocks out-of-the-box leveraging the following Maven profiles via terminal prompts:

### Run All Automation Tests (UI + API suites)
```bash
mvn clean test
```

### Run specific test classes
```bash
mvn test -Dtest=AdminTest
mvn test -Dtest=CandidateApiTest
```

---

## 📊 Test Reporting Infrastructure

This framework uses **Allure Report** to generate comprehensive, visually engaging automation reports.

* A custom `TestListener` intercepts structural step drops on runtime execution lifecycle hooks.
* If any execution verification assertion target triggers a fault status, **a system state screenshot is instantly acquired** via `TakesScreenshot` and dynamically bound inside the XML pipeline attachments step logs within Allure natively.

### View the Allure Interactive Dashboard locally:
```bash
allure serve allure-results
```