
# DCIT 201 – Java OOP Assignment 1

## Student Information
- Full Name: Asare Kevin Sintim
- Student ID: 22479606
- GitHub Repository: [Paste your repository link]

## Question 1: Encapsulation

## Question 1: Encapsulation – Mobile Money Wallet

### How to Run
Navigate into the q1-encapsulation folder and run:

```bash
javac *.java
java WalletTest
```

### Program Output
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Successful transfer: true
Withdrawal above balance: false
Withdrawal above daily limit: false
PIN change: true
Withdrawal with new PIN: true
Invalid phone number caught: Phone number must be 10 digits and start with 0.

--- FINAL WALLET DETAILS ---
Kevin Sintim (024****567): GHS 5300.00
Kwesi Asare (020****543): GHS 500.00
Wallet 1 transactions: 4
Wallet 2 transactions: 1

Process finished with exit code 0

### In Your README

**1. Why does the class have no setBalance() and no getPin()?**

The class does not have a setBalance() method because the balance should only be modified through controlled methods such as deposit(), withdraw() and transfer(). This ensures that all transactions follow the required validation rules.

It does not have a getPin() method because the PIN is confidential information. Exposing it could allow unauthorized users to access the wallet and perform transactions.

**2. What could go wrong if balance were public?**

If balance were public, other classes could directly modify it without following the wallet's transaction rules. For example, someone could increase the balance without depositing money or change it to a negative value. This would compromise the security and reliability of the wallet.


## Question 2: Inheritance
### How to Run
### Program Output
### In Your README

## Question 3: Polymorphism
### How to Run
### Program Output
### In Your README

## Question 4: Abstraction
### How to Run
### Program Output
### In Your README

## AI Tool Declaration
[Explain whether you used AI tools and how.]
