
# DCIT 201 Assignment 1 – Object-Oriented Programming in Java

**Name:** Jephate Akroma Sam

**Student ID:** 22486950

**Course:** DCIT 201 – Programming I

**GitHub Repository:** https://github.com/smjephateakroma17-dotcom/dcit201-assignment1-java-22486950

---

## Question 1: Encapsulation – Mobile Money Wallet

### How to run

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Explanation

The class has no `setBalance()` because the balance should only change through methods that check the transaction rules.

It has no `getPin()` because the PIN must remain private. If the balance were public, anyone could change it directly without following the rules.

### Program Output

```text
Invalid deposit rejected: true
Wallet created successfully.
Deposit test completed.
Withdrawal successful: true
Wrong PIN rejected: true
Insufficient balance rejected: true
Daily withdrawal limit enforced: true
Transfer successful: true
PIN changed successfully: true
Wrong old PIN rejected: true
Invalid new PIN rejected: true
Transfer to same wallet rejected: true
Transfer to null wallet rejected: true
Invalid phone number rejected: true
Invalid PIN rejected: true

--- Sender Wallet Details ---
Jephate (024****567): GHS 600.00
Owner: Jephate
Phone: 024****567
Balance: GHS 600.0
Transactions: 4

--- Receiver Wallet Details ---
Receiver (055****567): GHS 100.00
```


---

## Question 2: Inheritance

### How to run

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```


### Class Hierarchy

Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus


### Attempt to Override getRegistrationNumber()

Compiler error:

```text
Taxi.java:32: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final
```

Explanation:

The method `getRegistrationNumber()` in Vehicle is declared `final`. This means subclasses such as Taxi cannot override it.

## Question 3: Polymorphism

### How to Run
Open the terminal and enter:

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Program Output

```text
--- Employee Payroll Details ---
Staff ID: ST001 | Name: Kwame | Role: Salaried | Pay: GHS 3000.0
Salaried employee
--------------------------------
Staff ID: ST002 | Name: Ama | Role: Hourly | Pay: GHS 3500.0
Hours worked: 170.0
--------------------------------
Staff ID: ST003 | Name: Kofi | Role: Commission | Pay: GHS 2500.0
Sales total: GHS 10000.0
--------------------------------
Staff ID: ST004 | Name: Abena | Role: Intern | Pay: GHS 1200.0
Fixed stipend: GHS 1200
--------------------------------
Total Payroll: GHS 10200.0
10% Bonus for Kwame: GHS 300.0
15% Bonus for Kwame: GHS 450.0
```

### Questions and Answers

**1. What is the difference between compile-time and runtime polymorphism?**

Compile-time polymorphism happens when the compiler chooses which overloaded method to use. Runtime polymorphism happens when Java chooses the overridden method based on the actual object being used.

**2. Why do employees print the correct role even though the array type is Employee[]?**

Because Java uses runtime polymorphism. It calls the overridden methods belonging to each actual employee object.



