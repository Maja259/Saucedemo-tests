# 🧪 SauceDemo Test Automation Suite

📌 **Overview**  
This project is a comprehensive automated UI test suite for the [SauceDemo](https://www.saucedemo.com/) e-commerce application.  
It validates the core functionalities of the platform including login, product catalog, cart, and checkout flow.  

The suite follows the **Page Object Model (POM)** design pattern for maintainability and scalability, and leverages **Selenium WebDriver** with **TestNG** for robust test execution.

---

## ✨ Key Features
- End-to-end coverage of the purchasing flow (Happy Path)  
- Functional testing of login, cart, and checkout processes  
- Dynamic product validation between cart and checkout overview  
- Centralized `BaseTest` class with reusable setup/teardown logic  
- Extensible Page Object Model structure  
- Assertions for validation of UI elements and workflows  

---

## 🏗️ Technical Architecture

| Tool / Library  | Role |
|-----------------|------|
| **Java 17+**    | Programming language |
| **Selenium WebDriver** | UI automation driver |
| **TestNG**      | Test framework and runner |
| **Maven**       | Dependency and build management |
| **Page Object Model (POM)** | Design pattern for test maintainability |

---

## ▶️ How to Run the Tests

### 🔧 Prerequisites
- JDK 17+  
- Maven 3.8+  
- Google Chrome browser  
- ChromeDriver (matching your browser version)  

### 🖥️ Running Tests via Maven

Clone the repository:
```bash
git clone https://github.com/<your-username>/saucedemo-tests.git
cd saucedemo-tests
## Run all tests
mvn clean test
## Run specific test
mvn -Dtest=HappyPathTest test

