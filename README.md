# Selenium Cucumber Java Automation Framework

A Behavior Driven Development (BDD) test automation framework built using **Selenium WebDriver**, **Cucumber**, **JUnit**, and **Java**.

This project automates login functionality of the ParaBank demo application using Gherkin feature files and reusable step definitions.

---

## 📌 Project Overview

This framework demonstrates end-to-end web automation using:

- BDD approach with Cucumber
- Gherkin feature files for readable test scenarios
- Selenium WebDriver for browser automation
- Maven for dependency management
- JUnit runner for execution
- HTML & JSON reporting

Cucumber allows test cases to be written in plain English so both technical and non-technical stakeholders can understand application behavior. :contentReference[oaicite:1]{index=1}

---

## 🧰 Tech Stack

- Java
- Selenium WebDriver
- Cucumber (BDD)
- JUnit
- Maven
- WebDriverManager
- Chrome Browser

---

## 📂 Project Structure
src
└── test
├── java
│ └── com.tau
│ ├── runners
│ │ └── RunCucumberTests.java
│ └── steps
│ └── Steps.java
│
└── resources
├── Login.feature
└── Login2.feature

pom.xml
README.md


---

## 🧪 Features Implemented

✅ Login automation using Scenario Outline  
✅ Data-driven testing using Examples table  
✅ DataTable implementation  
✅ Browser automation using Selenium  
✅ HTML & JSON reporting  

---

## 📝 Sample Feature (Gherkin)

```gherkin
Feature: Login functionality

Scenario Outline: Login Successful
  Given User is on login page
  When User enters valid <username> and <password>
  Then User should land on overview page

Examples:
  | username   | password |
  | autotester | password |
  | tautester  | password |
⚙️ Prerequisites

Make sure the following are installed:

Java 11+

Maven

Chrome Browser

Git

IDE (IntelliJ / Eclipse)

🚀 Setup & Execution
1️⃣ Clone Repository
git clone https://github.com/<your-username>/<repo-name>.git
cd <repo-name>
2️⃣ Install Dependencies
mvn clean install
3️⃣ Run Tests
mvn test

OR run:

RunCucumberTests.java

from IDE.

📊 Test Reports

After execution, reports are generated in:

target/
 ├── cucumber-report.html
 └── cucumber-report.json

Open the HTML file in browser to view results.

🔧 Runner Configuration
@CucumberOptions(
   features = "classpath:",
   glue = {"com.tau.steps"},
   plugin = {
       "pretty",
       "html:target/cucumber-report.html",
       "json:target/cucumber-report.json"
   },
   monochrome = true
)
🧩 Step Definition Highlights

Browser initialization using WebDriverManager

Parameterized login using {string}

DataTable support for credential input

UI validation after login

📈 Future Enhancements

Page Object Model (POM)

Parallel execution

Cross-browser testing

CI/CD integration (Jenkins/GitHub Actions)

Screenshot capture on failure

👩‍💻 Author

Shanthi Nandikolu
QA Automation Engineer | Aspiring SDET

📄 License

This project is created for learning and demonstration purposes.
