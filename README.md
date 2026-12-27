# DCIT 201 Assignment 1

**Name:** Daniel Darko

**Student ID:** 22459564

**Repository:** https://github.com/Darko-25/dcit201-assignment1-java-22459564

## How to run
```bash
cd q1-encapsulation
javac *.java
java WalletTest

cd ../q2-inheritance
javac *.java
java VehicleTest

cd ../q3-polymorphism
javac *.java
java PayrollTest

cd ../q4-abstraction
javac *.java
java NotificationTest
```
## Q1 Reflection / Answers
## Outputs
Question 1 
```
Deposit 500: true
Deposit -100: false
Withdraw 100 wrong PIN: false
Withdraw 100 correct PIN: true
Transfer 100 to Kwame: true
Withdraw 500 too large: false
Deposit 10000: true
Withdraw 4900: false
Change PIN: true
Caught: Phone number must be 10 digits and start with 0
Ama Mensah (024****567): GHS 10300.00
Kwame Asante (020****321): GHS 100.00
```

## Q1 Reflection / Answers
Why no getPin? Because PIN is secret. If there was a getPin(), anyone
could read it and withdraw. It should only be checked inside the class.

What if balance were public? Then someone could do wallet.balance = 1000000
and skip all the checks in deposit() and withdraw(). Private forces
everyone to use the methods.

If there was a setBalance(), someone could do wallet.setBalance(1000000)
and skip deposit() and withdraw() completely — no check for negative
amounts, no PIN check, no overdraft check.

## AI use
I used Claude to explain concepts and errors and to review my code,
Some parts are based on code or templates from AI, which I typed and tested.


## Question 2 - Inheritance (Transport Fares)

### Class Hierarchy

        Vehicle
       /   |   \
   Trotro Taxi  IntercityBus
                    |
                  VipBus

Vehicle is the parent class. Trotro, Taxi and IntercityBus
extend Vehicle. VipBus extends IntercityBus.

### Trying to override getRegistrationNumber() in Taxi

I added this to Taxi.java:
@Override
public String getRegistrationNumber() {
    return "TEST";
}
Compiler error:
Taxi.java:30: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final
1 error

### Explanation
In Vehicle, getRegistrationNumber() is declared as public final.
final means the method cannot be overridden in any subclass.
This is done on purpose so that a vehicle's registration number
can never be changed by a subclass.

### Test Results - VehicleTest.java (20km trip)

- Trotro: Fare for 20km: 21.0
- Taxi: Fare for 20km: 48.0
- IntercityBus: Fare for 20km: 60.0
- VipBus: Fare for 20km: 105.0

## Question 3 - Polymorphism (Staff Payroll)

### Files
- `Employee.java` - base class
- `HourlyEmployee.java`, `CommissionEmployee.java`, `Intern.java` - subclasses
- `Payroll.java` - totalPayroll, overloaded calculateBonus, describe with instanceof pattern matching
- `PayrollTest.java` - test with one of each type in an Employee[] array

### Test Results
```
ID: E001 | Name: Kwame Mensah | Role: Salaried | Pay: GHS 5000.0
ID: E002 | Name: Ama Boateng | Role: Hourly | Pay: GHS 5250.0
ID: E003 | Name: Kofi Asante | Role: Commission | Pay: GHS 6000.0
ID: E004 | Name: Efua Darko | Role: Intern | Pay: GHS 1200.0
Total Payroll: GHS 17450.0
Bonus (10%): GHS 500.0
Bonus (20%): GHS 1000.0
Kwame Mensah is on a fixed amount.
Ama Boateng worked 170.0 hours.
Kofi Asante sold GHS 20000.0 worth of goods.
Efua Darko is on a fixed amount.
```

### Compile-time vs Run-time Polymorphism
- **Compile-time (method overloading):** `Payroll.calculateBonus(Employee e)` and `Payroll.calculateBonus(Employee e, double percent)` have the same name but different parameter lists. The compiler decides which one to call based on the arguments at compile time.
- **Run-time (method overriding):** `calculatePay()` and `getRole()` are overridden in `HourlyEmployee`, `CommissionEmployee` and `Intern`. The JVM decides at run time which version to call, based on the actual object type, not the array type.

### Why each employee prints the correct role even though the array type is Employee[]
The array is declared as `Employee[]`, so the compiler only knows each element is an `Employee`. But at run time, each element is really a `HourlyEmployee`, `CommissionEmployee`, etc. object. When `toString()` calls `getRole()` and `calculatePay()`, Java uses dynamic dispatch to call the overridden version in the real subclass, so each employee prints its own role and pay.


## Question 4 - Abstraction (Student Notification Service)

### Files
- `Notification.java` - abstract base class with final send()
- `Schedulable.java` - interface with schedule(String dateTime)
- `SmsNotification.java`, `EmailNotification.java`, `PushNotification.java` - concrete channels
- `NotificationService.java` - keeps List<Notification>, sendAll(), scheduleAll()
- `NotificationTest.java` - test with one of each type, one invalid, one long SMS

### Test Results
SMS to 0241234567: Your exam timetable is out. Pl... | Cost: GHS 0.05
Email to kwame@university.edu: Your results have been published... | Cost: GHS 0.0
Push to tok_abc123456789: New assignment posted for CSC ... | Cost: GHS 0.0
FAILED via SMS to 12345: Invalid recipient
SMS to 0209876543: Dear student, this is a remind... | Cost: GHS 0.1
Total Cost: GHS 0.15
SMS to 0241234567 scheduled for 2026-12-28 09:00
Email to kwame@university.edu scheduled for 2026-12-28 09:00
SMS to 0209876543 scheduled for 2026-12-28 09:00


### Trying new Notification(...) - Compiler Error
NotificationTest.java:23: error: Notification is abstract; cannot be instantiated
        Notification bad = new Notification("0241234567", "Hello");
                           ^
1 error

This happens because `Notification` is abstract. An abstract class cannot be made into an object directly, even though it has a constructor. The constructor is only for its subclasses to call with `super(...)`. You can only create objects of the concrete subclasses like `SmsNotification`.

### Why Notification is an abstract class while Schedulable is an interface
- `Notification` is an abstract class because all notifications share real state and real code: the `recipient` and `message` fields, the getters, and the `send()` method with the preview / failure logic. Subclasses inherit that shared code instead of rewriting it.
- `Schedulable` is an interface because scheduling is just a capability, not a kind of notification. Not every notification can be scheduled - Push cannot. An interface lets only SMS and Email promise `schedule()`, while Push does not, without forcing a shared parent.
