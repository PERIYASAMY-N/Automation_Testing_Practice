![Automation Testing Practice](assets/readme-title.svg)

A hands-on repository for learning and practising **web UI automation testing** with Java and Selenium WebDriver. It contains practice exercises and examples covering Selenium fundamentals, browser interactions, and Behaviour-Driven Development (BDD).

## Objectives

- Build a strong foundation in browser automation using Selenium WebDriver.
- Learn to identify and interact with web elements reliably.
- Practise handling real-world browser behaviours such as alerts, frames, and multiple windows.
- Understand waits and synchronization to create stable automation scripts.
- Organize automation code and practise BDD with Cucumber.

## Tech Stack

| Technology | Purpose |
| --- | --- |
| Java | Programming language for automation scripts |
| Selenium WebDriver | Browser UI automation |
| Maven | Dependency and project management |
| TestNG | Test execution and test organization |
| Cucumber | BDD scenarios using Gherkin |
| IntelliJ IDEA / Eclipse | Java development environment |

## Topics Covered

### Selenium WebDriver
- Browser setup and navigation
- Locators: ID, Name, Class Name, Tag Name, Link Text, Partial Link Text, CSS Selector, and XPath
- WebElement interactions: click, sendKeys, getText, and clear
- Checkboxes, radio buttons, and dropdowns
- Explicit waits and dynamic element handling
- Mouse and keyboard actions
- JavaScript alerts: accept, dismiss, and read text
- Frames and iframes
- Multiple browser windows and tabs
- Date picker interaction
- Screenshots and browser session handling

### Test Automation Concepts
- TestNG annotations and assertions
- Page Object Model (POM) fundamentals
- Cucumber features, scenarios, steps, and step definitions
- Gherkin syntax: Given, When, Then
- Maven project structure and test execution

## Prerequisites

Install the following before running the exercises:

1. **Java JDK** (use a version compatible with the project dependencies).
2. **Maven**.
3. **IntelliJ IDEA** or **Eclipse**.
4. **Google Chrome** or another supported browser.

Verify your Java and Maven installations:

```bash
java -version
mvn -version
```

## Getting Started

Clone the repository:

```bash
git clone https://github.com/PERIYASAMY-N/Automation_Testing_Practice.git
cd Automation_Testing_Practice
```

Open the project in your IDE and allow Maven to download the dependencies.

If the project contains a Maven `pom.xml` at the project root, run the tests with:

```bash
mvn clean test
```

You can also run individual test classes or TestNG/Cucumber configurations from your IDE, depending on how each exercise is organized.

> **Note:** This is a learning and practice repository. The exact test command and configuration may vary by exercise or module.

## Suggested Practice Workflow

1. Read the scenario and identify the expected behaviour.
2. Inspect the page and choose a stable locator.
3. Write the automation steps.
4. Add suitable waits and assertions.
5. Execute the test and investigate failures.
6. Refactor repeated actions into reusable methods or page objects.

## Repository Structure

The repository is organized around automation practice exercises. As new topics and examples are added, document their purpose and execution steps in the relevant folder.

## Learning Goals

- Write readable, reusable, and maintainable automation code.
- Improve debugging and problem-solving skills.
- Understand how UI automation is structured in practical projects.
- Build confidence in Selenium, TestNG, and Cucumber concepts.

## Author

**Periyasamy N**

- GitHub: [PERIYASAMY-N](https://github.com/PERIYASAMY-N)
- LinkedIn: [Periyasamy N](https://www.linkedin.com/in/periyasamy-natchimuthu04/)

---

This repository is continuously updated as part of my automation testing learning journey.
