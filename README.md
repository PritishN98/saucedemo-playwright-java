# SauceDemo Playwright Java Framework

Playwright Java + TestNG automation suite covering authentication, product sorting, cart state, and end-to-end checkout flows on SauceDemo.

## Tech Stack
- Java 17
- Playwright for Java (1.49.0)
- TestNG (7.10.2)
- Maven

## Project Structure
- [pom.xml](pom.xml) - Dependencies and Surefire TestNG configuration
- [testng.xml](testng.xml) - Suite configuration
- [BaseTest.java](src/test/java/tests/BaseTest.java) - Playwright browser lifecycle and failure screenshot capture
- [LoginPage.java](src/main/java/pages/LoginPage.java) / [InventoryPage.java](src/main/java/pages/InventoryPage.java) / [CartPage.java](src/main/java/pages/CartPage.java) / [CheckoutPage.java](src/main/java/pages/CheckoutPage.java) - Page Object Model classes
- [LoginAndSortTest.java](src/test/java/tests/LoginAndSortTest.java) - Locked-out user validation and low-to-high price sorting verification
- [PurchaseFlowTest.java](src/test/java/tests/PurchaseFlowTest.java) - Multi-item cart and full checkout confirmation flow

## Running Tests
```bash
mvn clean test
```

Run in headed mode:
```bash
mvn clean test -Dheadless=false
```
