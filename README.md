# TutorialsNinja Java Selenium TestNG Automation Framework 🚀

![Java](https://img.shields.io/badge/Java-17-orange.svg)
![Selenium](https://img.shields.io/badge/Selenium-4.20.0-green.svg)
![TestNG](https://img.shields.io/badge/TestNG-7.10.2-blue.svg)
![Maven](https://img.shields.io/badge/Maven-3.9+-red.svg)
![ExtentReports](https://img.shields.io/badge/ExtentReports-5.1.1-purple.svg)
![License](https://img.shields.io/badge/License-MIT-brightgreen.svg)

An enterprise-grade **Java + Selenium WebDriver + TestNG** Page Object Model (POM) Test Automation Framework built targeting the **TutorialsNinja** e-commerce platform (`https://tutorialsninja.com/demo/`).

---

## 🌟 Key Framework Features

- **Page Object Model (POM)**: Decoupled UI page locators and page methods across `RegisterPage`, `LoginPage`, `AccountPage`, `SearchPage`, `CartPage`, and `CheckoutPage`.
- **Linear 5-Step E2E User Journey**: Complete user flow: **Register -> Login -> Browse & Add Products -> View Cart -> Checkout Page Verification**.
- **Advanced Locators Strategy**: Extensive usage of **XPath Axes** (`following-sibling::`, `preceding-sibling::`, `parent::`, `ancestor::`, `child::`, `following::`) and **CSS Selectors**.
- **Data-Driven Testing (DDT)**: Parameterized test execution powered by **Apache POI** reading `testdata.xlsx`.
- **Headed & Headless Execution**: Configurable execution mode (`headless=false` for live visual desktop browser recording; `headless=true` for CI/CD pipelines).
- **ExtentReports 5 HTML Reports**: Generates interactive execution reports with inline screenshot evidence in `reports/ExtentReport.html`.
- **Real-Time Terminal Logging**: Integrated TestNG listener (`ITestListener`) printing clean `[TEST PASSED] ✔️` and `[TEST FAILED] ❌` execution logs to terminal.

---

## 📁 Directory Structure

```
TutorialsNinjaJavaAutomation/
├── pom.xml                                  # Maven dependencies & plugins
├── testng.xml                               # TestNG suite runner
├── linkedin_demo.xml                        # High-speed E2E LinkedIn Demo runner
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── tutorialsninja/
│   │               └── automation/
│   │                   ├── base/
│   │                   │   └── BasePage.java             # Explicit waits, element actions, visual delays
│   │                   └── pages/
│   │                       ├── HeaderComponent.java      # Top navigation & XPath Axes locators
│   │                       ├── HomePage.java             # Main homepage elements & search
│   │                       ├── RegisterPage.java         # Account registration form & validations
│   │                       ├── LoginPage.java            # Customer login & warning banner handling
│   │                       ├── AccountPage.java          # Customer dashboard verification
│   │                       ├── SearchPage.java           # Search results & XPath Axes product selection
│   │                       ├── CartPage.java             # Shopping cart table & XPath Axes validation
│   │                       └── CheckoutPage.java         # Checkout page verification
│   │                   └── utils/
│   │                       ├── ConfigReader.java         # Properties loader
│   │                       ├── ExcelReader.java          # Apache POI data reader (.xlsx)
│   │                       ├── ScreenshotUtil.java       # Saves .png screenshots in screenshots/
│   │                       └── ExtentReportManager.java  # ExtentReports 5 initializer
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── tutorialsninja/
│       │           └── automation/
│       │               ├── listeners/
│       │               │   └── TestListener.java         # TestNG test lifecycle & terminal printer
│       │               └── tests/
│       │                   ├── BaseTest.java             # @BeforeMethod launch & @AfterMethod teardown
│       │                   ├── RegisterTest.java         # Data-driven registration test suite
│       │                   ├── LoginTest.java            # Smart login test suite
│       │                   ├── SearchTest.java           # Data-driven search test suite
│       │                   ├── CartTest.java             # Add to cart workflow test suite
│       │                   └── EndToEndUserFlowTest.java # 5-Step Linear E2E Workflow
│       └── resources/
│           ├── config.properties                 # URL, browser, timeouts, headless settings
│           ├── log4j2.xml                        # Log4j2 logging configuration
│           └── testdata/
│               └── testdata.xlsx                 # Excel test dataset
├── reports/
│   └── ExtentReport.html                         # Interactive ExtentReport HTML
├── logs/
│   └── automation.log                            # Log4j2 log file
└── screenshots/                                  # Timestamped execution screenshots
```

---

## ⚡ Quick Start & Execution Guide

### Prerequisites
- Java JDK 17+
- Apache Maven 3.8+

### 1. Run the Full Test Suite via TestNG
```bash
mvn clean test
```

### 2. Run the High-Speed E2E Linear Workflow (LinkedIn Demo)
```bash
mvn test "-Dtest=EndToEndUserFlowTest"
```

---

## 📄 HTML Extent Report & Screenshots

After test execution, open the report in any web browser:
- `reports/ExtentReport.html`

Execution screenshots are automatically captured and saved in:
- `screenshots/`

---

## 👨‍💻 Author & Contact
Developed as an enterprise Test Automation Framework demonstration.
- **GitHub**: [github.com/ahsan7854](https://github.com/ahsan7854)
