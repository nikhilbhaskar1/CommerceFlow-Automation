# CommerceFlow — Java Selenium Test Automation Framework

A **standalone portfolio demonstration project** for QA automation. It tests publicly accessible demo services and does not contain employer or client code.

## Technology
- Java 17, Maven, Selenium 4, TestNG
- Page Object Model (POM), explicit waits, isolated browser lifecycle
- REST Assured for API validation
- GitHub Actions CI with headless Chrome

## Demo applications
- UI: [Sauce Demo](https://www.saucedemo.com/) — public demo e-commerce application
- API: [JSONPlaceholder](https://jsonplaceholder.typicode.com/) — fake REST API (POST responses are simulated; nothing is persisted)

## Implemented scenarios
| Area | Scenario |
| --- | --- |
| UI | Valid login displays inventory |
| UI | Invalid login shows error |
| UI | Add backpack to cart and complete checkout |
| API | GET single post and validate schema fields |
| API | GET posts list and validate nonempty result |
| API | POST simulated post and validate response |
| API | GET missing post returns 404 |

## Prerequisites
- JDK 17+
- Maven 3.9+
- Google Chrome (Selenium Manager obtains compatible driver automatically when available)
- Internet access to public demo services

## Run locally
```bash
mvn clean test
```
Run headless:
```bash
mvn clean test -Pheadless
```
Override target endpoints if needed:
```bash
mvn test -Pheadless -Dui.url=https://www.saucedemo.com/ -Dapi.url=https://jsonplaceholder.typicode.com
```

## Results
TestNG / Surefire results are generated under `target/surefire-reports/` after execution. GitHub Actions publishes those files as a build artifact. **Execution results have not yet been verified in the author's environment**; see Actions for actual run status once published.

## Structure
```
src/main/java/com/commerceflow/config   configuration
src/main/java/com/commerceflow/pages    Page Object Model
src/main/java/com/commerceflow/utils    browser factory
src/test/java/com/commerceflow/ui       UI scenarios
src/test/java/com/commerceflow/api      API scenarios
.github/workflows                     CI workflow
```

## Portfolio integrity
This is an independent demo project, not an automation suite for a real banking or e-commerce client. No private credentials, internal test data, or employer code are included.
