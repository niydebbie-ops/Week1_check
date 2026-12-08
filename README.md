# Java Track – Week 1 Individual Check


## Student Information

- **Name:** DEBOLLA NIYUKURI
- **Group:** 2
- **Programming Language:** Java
- **JDK Version:** Java 21

## Project Overview

This project contains four practical Java exercises completed as part of the Java Track Week 1 Individual Check.

The project focuses on fundamental Java programming concepts, including:

- Classes and Objects
- Encapsulation
- Inheritance
- Abstract Classes
- Enums and Records
- Collections and Streams
- BigDecimal
- Exception Handling
- Data Validation



## Project Structure

```text
week1check/
│
├── README.md
│
└── src/
    └── ug/
        └── scoops/
            ├── Flavour.java
            ├── Task1Main.java
            ├── Serving.java
            ├── Cone.java
            ├── Tub.java
            ├── Task2Main.java
            ├── OrderStatus.java
            ├── Order.java
            ├── Task3Main.java
            ├── Customer.java
            └── Task4Main.java
```

---

## Practical Tasks

### Task 1: Classes and Objects

**Objective:** Understand classes, objects, constructors, encapsulation, and access modifiers.

**Implementation:**
- Created a `Flavour` class.
- Used private fields to protect data.
- Created a constructor to initialize objects.
- Used getter methods to access private fields.
- Did not provide a setter for price to prevent changing it after object creation.

**Key Learning:** Encapsulation helps protect object data and control how other classes access it.

### Task 2: Inheritance and Abstract Classes

**Objective:** Understand abstraction and inheritance in Java.

**Implementation:**
- Created an abstract class called `Serving`.
- Defined an abstract `price()` method.
- Created `Cone` and `Tub` classes extending `Serving`.
- Implemented the `price()` method in both subclasses.

**Key Learning:** Abstract classes provide a common structure for subclasses, while inheritance allows subclasses to reuse and extend existing functionality.

### Task 3: Collections and Streams

**Objective:** Work with Java collections, enums, records, streams, and monetary calculations.

**Implementation:**
- Created an `OrderStatus` enum with `NEW`, `PAID`, and `CANCELLED`.
- Created an `Order` record.
- Used a `List` to store orders.
- Used Java Streams to filter paid orders.
- Used `reduce()` to calculate total paid orders.
- Used `groupingBy()` and `counting()` to group orders by status.
- Used `BigDecimal` for accurate monetary calculations.

**Key Learning:** Java Streams make it easier to process collections, while `BigDecimal` is suitable for accurate financial calculations.

### Task 4: Exceptions and Validation

**Objective:** Understand exception handling and object validation.

**Implementation:**
- Created a `Customer` record.
- Added constructor validation to prevent blank customer names.
- Used `IllegalArgumentException` when invalid customer information is provided.
- Used a `try-catch` block to handle the exception.

**Key Learning:** Validation helps prevent invalid objects from being created, while exception handling allows programs to handle errors without terminating unexpectedly.

---

## Technologies Used

- Java 21
- IntelliJ IDEA
- Java Collections Framework
- Java Stream API

---

## How to Run the Project

1. Clone or download the project.
2. Open the `week1check` folder in IntelliJ IDEA.
3. Make sure JDK 21 is configured.
4. Navigate to the package `ug.scoops`.
5. Run the following main classes individually:

| Task | Main Class |
|---|---|
| Task 1 | `Task1Main` |
| Task 2 | `Task2Main` |
| Task 3 | `Task3Main` |
| Task 4 | `Task4Main` |

---

## Learning Outcomes

Through this project, I gained practical experience in:

- Creating and using Java classes and objects.
- Applying encapsulation to protect data.
- Understanding inheritance and abstraction.
- Working with enums, records, and collections.
- Processing data using Java Streams.
- Performing accurate monetary calculations with `BigDecimal`.
- Handling exceptions and validating data.

---

## Author

**DEBOLLA NIYUKURI**

Java Track – Group 2