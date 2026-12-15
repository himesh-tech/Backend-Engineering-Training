# Day 02 – Customer Transaction Management System

**B. Himesh Reddy** | Backend Engineering | 15 December 2026

## About the Project

As part of Day 2 of my Backend Engineering training, I built a Customer Transaction Management System using Java 21.

The idea behind this project was to practice Java concepts by building something that works like a small customer transaction application. It allows users to register customers, record credit and debit transactions, search transaction records, and view transaction summaries.

All records are stored in memory using Java collections. This means the data is available while the application is running but is cleared when the application exits.

## Features

- **Customer Registration:** Register new customers and maintain their details.
- **Credit Transactions:** Add money to a customer's transaction history.
- **Debit Transactions:** Record money being deducted from a customer's balance.
- **Transaction Management:** Keep track of customer transactions.
- **Transaction Search:** Search and retrieve transaction records.
- **Customer Reports:** View transaction summaries and totals for individual customers.
- **Input Validation:** Handle invalid inputs and transaction details.
- **Exception Handling:** Handle situations such as duplicate customers, missing customers and invalid transactions.

## Technologies Used

- Java 21
- Maven
- JUnit 5
- Git and GitHub
- GitHub Actions

## Project Structure

```text
Day02/
├── README.md
├── LEARNING.md
├── run.cmd
└── customer-transaction-app/
    ├── pom.xml
    └── src/
        ├── main/java/com/training/
        │   ├── Main.java
        │   ├── console/
        │   ├── model/
        │   ├── repository/
        │   ├── service/
        │   ├── exception/
        │   └── util/
        └── test/java/com/training/
```

## How to Run

### Prerequisites

Make sure you have:
- JDK 21 installed
- Maven installed
- IntelliJ IDEA or another Java IDE (optional)

### Option 1: Using IntelliJ IDEA

1. Open the `customer-transaction-app` folder in IntelliJ IDEA.
2. Make sure the project SDK is set to JDK 21.
3. Allow Maven to load the project dependencies.
4. Open `Main.java`.
5. Run the application.

### Option 2: Using Terminal

From the repository root, execute:

```bash
cd Day-2/Day02/customer-transaction-app
mvn clean verify
java -jar target/customer-transaction-app-1.0.0-SNAPSHOT.jar
```

## Testing

I added JUnit tests to check the main application functionality, including customer operations, transaction processing, reporting and console interactions.

**Test results:** All 68 JUnit tests passed locally.

The project also includes a GitHub Actions workflow to automate the Maven build and testing process.

[View GitHub Actions](https://github.com/himesh-tech/Backend-Engineering-Training/actions)

## What I Learned

Working on this project helped me understand how different parts of a Java application work together.

Some of the concepts I practised:

- Organizing code using packages and separate classes.
- Applying object-oriented programming concepts.
- Separating application logic using model, repository and service layers.
- Using Java collections to manage data in memory.
- Validating user input and handling exceptions.
- Writing unit tests using JUnit.
- Building and verifying a Java application using Maven.
- Automating builds through GitHub Actions.

One important takeaway was understanding why separating business logic from the console interface makes an application easier to maintain and test.

## Future Improvements

Some improvements I would like to explore in future versions:

- Store customer and transaction records in a database such as MySQL.
- Add persistent storage so records remain available after restarting the application.
- Develop REST APIs using Spring Boot.
- Add user authentication and authorization.

## Author

**B. Himesh Reddy**
