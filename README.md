# ✈️ Flight Ticket Booking Automation

## 📌 Project Overview
Flight Ticket Booking Automation is a Selenium Automation Testing project developed using Java, TestNG, Maven, and Selenium WebDriver.  
This project automates the flight search and booking workflow of the MakeMyTrip website using the Page Object Model (POM) design pattern.

The framework is designed to perform end-to-end testing of flight booking functionalities including searching flights, selecting trip details, and validating booking flow.

---

## 🚀 Technologies Used

- Java
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)
- Eclipse IDE

---

## 📂 Project Structure

```bash
Flight_Ticket_Booking_automation
│── src/test/java
│   ├── com.FlightBook.pom
│   │      └── Home_Page.java
│   │
│   └── com.FlightBook.test_case
│          └── Test_Cases.java
│
│── src/test/resources
│
│── test-output
│
│── pom.xml
```

---

## ⚙️ Features Automated

✅ Launch MakeMyTrip Website  
✅ Close Login Popup  
✅ Enter Source City  
✅ Enter Destination City  
✅ Select Departure Date  
✅ Select Round Trip Option  
✅ Search Flights  
✅ Browser Launch & Window Management  

---

## 🧪 Test Scenario

1. Open Chrome Browser
2. Navigate to MakeMyTrip website
3. Close initial popup
4. Select round trip option
5. Enter source city
6. Enter destination city
7. Select journey date
8. Click on search button
9. Validate search functionality

---

## 🏗️ Framework Design

This project follows:

- Page Object Model (POM)
- Reusable Methods
- Maven Dependency Management
- TestNG Execution Framework

---

## ▶️ How To Run The Project

### Prerequisites

Install the following:

- Java JDK 17+
- Eclipse IDE
- Maven
- Chrome Browser

---

### Steps To Execute

```bash
1. Clone the repository
2. Open project in Eclipse
3. Update Maven dependencies
4. Run Test_Cases.java as TestNG Test
```

---

## 📦 Maven Dependency

```xml
<dependency>
    <groupId>org.seleniumhq.selenium</groupId>
    <artifactId>selenium-java</artifactId>
    <version>4.21.0</version>
</dependency>
```

---

## 👨‍💻 Author

### Aditya Birajdar

Aspiring SDET | Automation Tester | Java Selenium Enthusiast

GitHub: :contentReference[oaicite:1]{index=1}

---

## ⭐ Future Enhancements

- Add Extent Reports
- Add Screenshot Capture Utility
- Add Data Driven Testing
- Integrate Jenkins CI/CD
- Cross Browser Testing
- Add Allure Reporting

---

## 📄 License

This project is developed for learning and educational purposes.
