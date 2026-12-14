# Core Java & JDBC Programming Projects

A collection of console-based Java applications demonstrating Object-Oriented Programming (OOP), Java Collections (`ArrayList`, `HashMap`), custom exception handling, JavaBeans, and MySQL database connectivity via JDBC.

---

## Project Structure

The repository is organized into **two standalone applications** and a **connected Student Management module** inside the `Student management/` folder:

~~~text
Java-Programming/
├── BankAccountManagement.java   # Standalone: HashMap-based banking system
├── LibraryApp.java              # Standalone: ArrayList-based library inventory system
└── Student management/          # Connected module progressing from OOP to JDBC
    ├── StudentManagement.java   # In-memory CRUD using ArrayList
    ├── StudentBean.java         # Serializable JavaBean data model
    ├── BeanDemo.java            # Driver testing StudentBean encapsulation
    ├── ExceptionDemo.java       # Custom age validation exception handling
    └── JDBCDemo.java            # Persistent MySQL CRUD using JDBC & PreparedStatement
~~~

---

## 1. Standalone Applications

* **`BankAccountManagement.java`**
  A menu-driven banking system backed by a `HashMap<Integer, Customer>` for $O(1)$ account lookup. Supports creating customer accounts, depositing funds, withdrawing with balance validation, and checking account balances.
* **`LibraryApp.java`**
  A console-based library catalog system using `ArrayList<Book>` to track book availability. Supports adding new titles, viewing catalog status, borrowing available books, and processing returns.

---

## 2. Connected Module: `Student management/`

These five files build progressively around student record management—moving from in-memory collections and JavaBeans to custom validation and persistent MySQL storage:

* **`StudentManagement.java`** — Console CRUD application using `ArrayList<Student>` with duplicate roll-number checks and marks validation (`0–100`).
* **`StudentBean.java` & `BeanDemo.java`** — Implements a `Serializable` JavaBean (`id`, `name`, `marks`) with standard getters/setters (`StudentBean`), demonstrated via `BeanDemo`.
* **`ExceptionDemo.java`** — Defines and enforces a custom checked exception (`InvalidAgeException`) to validate student eligibility (`age >= 18`).
* **`JDBCDemo.java`** — Upgrades student record management to persistent **MySQL** storage using `JDBC`, auto-creating the `students` table and executing parameterized `PreparedStatement` queries for Add, Display, Update, and Delete operations.

---

## How to Run

~~~bash

javac BankAccountManagement.java && java BankSystem
javac LibraryApp.java && java LibraryApp


cd "Student management"
javac StudentManagement.java && java StudentManagement
javac StudentBean.java BeanDemo.java && java BeanDemo
javac ExceptionDemo.java && java ExceptionDemo

# Run JDBC Demo (Requires MySQL & mysql-connector-j in classpath)
javac -cp .:mysql-connector-j.jar JDBCDemo.java
java -cp .:mysql-connector-j.jar JDBCDemo
~~~

> **Database Setup (`JDBCDemo.java`):** Ensure a local MySQL instance is running with a database named `college` (`jdbc:mysql://localhost:3306/college`), and update the `USER` and `PASSWORD` constants before running.
