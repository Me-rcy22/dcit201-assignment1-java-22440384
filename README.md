# UNIVERSITY OF GHANA

## DEPARTMENT OF COMPUTER SCIENCE

### DCIT 201: PROGRAMMING I

**First Semester, 2026/2027 Academic Year**

# ASSIGNMENT 1

## Object-Oriented Programming Principles in Java

---

## 1. Student Information

- **Full Name:** Mercy Akanyele
- **Student ID:** 22440384
- **Course:** DCIT 201 – Programming I
- **Department:** Computer Science
- **University:** University of Ghana
- **GitHub Repository:** https://github.com/Me-rcy22/dcit201-assignments1-java--22440384-.git

---

## 2. Assignment Overview

This assignment focuses on the four main principles of Object-Oriented Programming (OOP) using Java.

The four principles covered are:

1. Encapsulation
2. Inheritance
3. Polymorphism
4. Abstraction

Each question is organised in a separate folder and contains Java classes and a test program to demonstrate the required functionality.

---

## 3. Project Structure

The project is organised as follows:

```text
dcit201-assignment1-java/
│
├── q1-encapsulation/
│   ├── MoMoWallet.java
│   └── WalletTest.java
│
├── q2-inheritance/
│   ├── Vehicle.java
│   ├── Trotro.java
│   ├── Taxi.java
│   ├── IntercityBus.java
│   ├── VipBus.java
│   └── VehicleTest.java
│
├── q3-polymorphism/
│   ├── Employee.java
│   ├── HourlyEmployee.java
│   ├── CommissionEmployee.java
│   ├── Intern.java
│   ├── Payroll.java
│   └── PayrollTest.java
│
├── q4-abstraction/
│   ├── Notification.java
│   ├── Schedulable.java
│   ├── SmsNotification.java
│   ├── EmailNotification.java
│   ├── PushNotification.java
│   ├── NotificationService.java
│   └── NotificationTest.java
│
├── .gitignore
└── README.md
```

---

## 4. How to Compile and Run the Programs

Each question can be compiled and executed independently using the Java compiler and Java runtime.

### Question 1: Encapsulation – Mobile Money Wallet

**Folder:** `q1-encapsulation`

This program demonstrates encapsulation through a mobile money wallet system. It protects sensitive information such as the wallet PIN and balance and controls transactions through methods.

**To compile:**

```bash
cd q1-encapsulation
javac *.java
```

**To run:**

```bash
java WalletTest
```

### Question 2: Inheritance – Transport Fares

**Folder:** `q2-inheritance`

This program demonstrates inheritance using different types of transport vehicles, including trotros, taxis, intercity buses and VIP buses.

**To compile:**

```bash
cd q2-inheritance
javac *.java
```

**To run:**

```bash
java VehicleTest
```

### Question 3: Polymorphism – Staff Payroll

**Folder:** `q3-polymorphism`

This program demonstrates polymorphism through a staff payroll system involving salaried employees, hourly employees, commission employees and interns.

**To compile:**

```bash
cd q3-polymorphism
javac *.java
```

**To run:**

```bash
java PayrollTest
```

### Question 4: Abstraction – Student Notification Service

**Folder:** `q4-abstraction`

This program demonstrates abstraction using a notification service that supports SMS, email and push notifications.

**To compile:**

```bash
cd q4-abstraction
javac *.java
```

**To run:**

```bash
java NotificationTest
```

---

## 5. Program Outputs

The following sections contain the outputs produced when each program is executed.

### Question 1: Encapsulation Output

**TODO:** Paste the actual output from `WalletTest.java` here.

```text
[Paste Question 1 output here]
```

### Question 2: Inheritance Output

**TODO:** Paste the actual output from `VehicleTest.java` here.

```text
[Paste Question 2 output here]
```

### Question 3: Polymorphism Output

**TODO:** Paste the actual output from `PayrollTest.java` here.

```text
[Paste Question 3 output here]
```

### Question 4: Abstraction Output

**TODO:** Paste the actual output from `NotificationTest.java` here.

```text
[Paste Question 4 output here]
```

---

# 6. Answers to README Questions

## Question 1: Encapsulation – Mobile Money Wallet

**Why does the class have no setBalance() and no getPin()?**

The `setBalance()` method is not provided because the balance should not be changed directly from outside the class. All changes to the balance must go through controlled methods such as `deposit()`, `withdraw()` and `transfer()`.

The `getPin()` method is not provided because the PIN is confidential information and should not be exposed to other classes.

**What could go wrong if balance were public?**

If the balance were public, other classes could change it directly without following the wallet's transaction rules. This could result in incorrect balances, unauthorised changes and invalid transactions.

## Question 2: Inheritance – Transport Fares1z

**Class Hierarchy**

```text
                 Vehicle
                    |
          ---------------------
          |         |         |
        Trotro     Taxi   IntercityBus
                              |
                            VipBus
```

**Why does overriding getRegistrationNumber() in Taxi cause a compiler error?**

TODO: Paste the actual compiler error produced when attempting to override `getRegistrationNumber()`.

**Explanation:**

The `getRegistrationNumber()` method is declared `final` in the `Vehicle` class. A final method cannot be overridden by a subclass. Therefore, attempting to override it in `Taxi` results in a compiler error.

## Question 3: Polymorphism – Staff Payroll

**Which parts demonstrate compile-time and run-time polymorphism?**

Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class. The two `calculateBonus()` methods have the same name but different parameter lists.

Run-time polymorphism is demonstrated through method overriding in the employee subclasses. Each subclass provides its own implementation of methods such as `calculatePay()` and `getRole()`.

**Why does each employee print the correct role even though the array type is Employee[]?**

Although the array is declared as `Employee[]`, it can store objects of subclasses of `Employee`.

Java uses dynamic method dispatch to determine which overridden method should execute based on the actual object type at run time.

Therefore, each employee displays the correct role and pay according to its own class.

## Question 4: Abstraction – Student Notification Service

**What happens when you try new Notification(...) in main?**

TODO: Paste the actual compiler error produced when attempting to instantiate the abstract `Notification` class.

**Explanation:**

The `Notification` class is abstract, so it cannot be instantiated directly. It provides a general structure that its subclasses, such as `SmsNotification`, `EmailNotification` and `PushNotification`, must implement.

**Why is Notification an abstract class while Schedulable is an interface?**

`Notification` is an abstract class because it contains shared data, such as the recipient and message, together with common methods and abstract methods that subclasses must implement.

`Schedulable` is an interface because it defines a scheduling behaviour that different notification classes can implement without requiring them to share a common implementation or additional instance data.

---

## 7. AI Tool Declaration

AI tools were used for educational assistance, including explaining Java concepts, clarifying assignment requirements and helping to understand programming errors.

The assignment code was written and tested by the student.

---

## 8. GitHub Submission

The assignment is stored in a public GitHub repository.

**Repository Link:** [Paste Your Public GitHub Repository Link Here]

The repository contains:

- Four folders for the four OOP principles.
- Java source files and test programs.
- README.md documentation.
- A `.gitignore` file.

The work is committed and pushed to GitHub with descriptive commit messages.

---

**END OF ASSIGNMENT 1**
