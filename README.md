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
