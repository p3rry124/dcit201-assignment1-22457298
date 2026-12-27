# DCIT 201 Assignment 1: OOP Principles in Java

**Name:** Perry Lawrence Boateng Adarkwah
**Student ID:** 22457298
**Repository:** https://github.com/p3rry124/dcit201-assignment1-22457298

## How to run
Open a terminal in the question's folder, then run the commands shown.

## q1-encapsulation

```
javac *.java
java WalletTest
```

### Output
```
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer: true
Transfer to null: false
Transfer to self: false
More than balance: false
Breaks daily limit: false
Change PIN, wrong old PIN: false
Change PIN, bad new PIN: false
Change PIN, valid: true
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama's phone: 0241234567, owner: Ama Mensah
Ama's balance: 6500.0, transactions: 3
Ama Mensah (024****567): GHS 6500.00
Kofi Boateng (020****543): GHS 500.00
```

### Answers
There is no `setBalance()` because the balance should only change through deposits, withdrawals and transfers, which check the rules. A setter would skip those checks. There is no `getPin()` because the PIN is secret; the class only needs to compare it with what the user types.

If `balance` were public, any code could write `wallet.balance = 1000000;` or make it negative, with no PIN, no daily limit and no transaction count.

## q2-inheritance

```
javac *.java
java VehicleTest
```

### Output
```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 40.00
Reg: GT-1357-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 60.00
```

### Answers
```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

Overriding `getRegistrationNumber()` in `Taxi` gives:
```
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```
The method is declared `final` in `Vehicle`, so subclasses inherit it but cannot replace it.

## q3-polymorphism

```
javac *.java
java PayrollTest
```

### Output
```
S001 | Akua Owusu | Salaried | GHS 4000.00
S002 | Yaw Asante | Hourly | GHS 3500.00
S003 | Efua Addo | Commission | GHS 2750.00
S004 | Kwame Ofori | Intern | GHS 1200.00
Total payroll: GHS 11450.00
Default bonus: GHS 400.00
15% bonus: GHS 600.00
Akua Owusu is on a fixed amount
Yaw Asante worked 170.0 hours
Efua Addo sold GHS 15000.00
Kwame Ofori is on a fixed amount
```

### Answers
**Compile-time polymorphism:** the two overloaded `calculateBonus` methods. The compiler picks one from the arguments.

**Run-time polymorphism:** the overridden `calculatePay()` and `getRole()` methods, used in `toString()` and `totalPayroll()`.

Each employee prints the correct role because Java chooses an overridden method from the actual object at run time (dynamic method dispatch), not from the array's type, `Employee`.

## q4-abstraction

```
javac *.java
java NotificationTest
```

### Output
```
SMS to 0241234567: Lectures start Monday. (GHS 0.05)
Email to ama@st.ug.edu.gh: Your registration for this sem... (GHS 0.00)
Push to tok_abc12345: New grades posted. (GHS 0.00)
FAILED: invalid Email recipient kofi.ug.edu.gh
SMS to 0209876543: Reminder: pay fees. Reminder: ... (GHS 0.10)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
```

### Answers
Writing `new Notification("a", "b")` in `main` gives:
```
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```
`Notification` is only a general idea. It has methods with no body, so Java will not create an object from it.

`Notification` is an abstract class because all channels share fields, a constructor and the `send()` method. `Schedulable` is an interface because it describes an ability that only some types have (SMS and email, not push), and it holds no shared data.
