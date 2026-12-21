# BankSimulation — OOP-Based Banking System

A console-based banking simulation built with Java, demonstrating core Object-Oriented Programming principles.

## OOP Concepts Used

- **Abstraction** — `BankAccount` is an abstract class that defines the blueprint for all account types
- **Encapsulation** — Account balance is private and can only be modified through `deposit()` and `withdraw()`
- **Inheritance** — `SavingsAccount` and `CheckingAccount` extend `BankAccount`
- **Polymorphism** — Each account type implements `canWithdraw()` and `applyInterest()` differently

## Features

- Create savings and checking accounts
- Deposit and withdraw funds
- Transfer money between accounts
- Apply interest or monthly fees
- View full transaction history per account
- Custom exception handling for insufficient funds

## Technologies

- Java 21
- No external dependencies

## How to Run

1. Clone the repository
2. Open in IntelliJ IDEA
3. Run `Main.java`

Or from the terminal:

```bash
javac -d out $(find src -name "*.java")
java -cp out Main
```

## Project Structure

```
src/
├── Main.java                          # Demo: accounts, transfers, interest, statements
└── com/banksimulation/
    ├── model/
    │   ├── BankAccount.java           # Abstract base class
    │   ├── SavingsAccount.java        # Earns interest
    │   └── CheckingAccount.java       # Allows overdraft, pays a monthly fee
    ├── service/
    │   └── Bank.java                  # Manages all accounts and transfers
    ├── patterns/
    │   ├── BankSingleton.java         # Singleton
    │   ├── AccountFactory.java        # Factory
    │   ├── AccountObserver.java       # Observer interface
    │   ├── ConsoleNotifier.java
    │   └── EmailNotifier.java         # Simulated email notification
    └── exception/
        └── InsufficientFundsException.java
```

## Design Patterns

- **Singleton** — Only one `Bank` instance exists throughout the application (`BankSingleton`)
- **Factory** — `AccountFactory` decides which account type to create based on a string parameter
- **Observer** — `AccountObserver` interface notifies subscribers when balance drops below threshold

## What I Learned

- Designing class hierarchies with abstract classes
- Applying encapsulation to protect sensitive data
- Using polymorphism to write flexible, reusable code
- Custom exception handling in Java
- Implementing Singleton, Factory, and Observer design patterns
- Using interfaces for flexible, decoupled design