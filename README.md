# Account Family (Hierarchical Inheritance)

OOP with Java (1BCS302) micro-project, Problem No. 47.

**Student:** Mohammad Afnan Aziz Ahamed Mulla  
**USN:** 2BL25CS056 | **Roll No:** 52 | **Class:** 3rd Semester A  
**Course Coordinator:** Prof. Pratap Solapur

## Problem Statement
A bank offers savings, current and fixed deposit accounts. All have an account number,
holder name and balance, but each follows its own rules for withdrawal and interest.

| Class | Withdrawal rule | Yearly interest |
|---|---|---|
| `SavingsAccount` | Balance must stay at least 1000 | 4% |
| `CurrentAccount` | Overdraft up to 5000 | None |
| `FixedDepositAccount` | Not allowed before maturity | 7% |

## Concepts Used
Hierarchical inheritance, `super`, method overriding, runtime polymorphism, arrays of objects.

## How to Run
```bash
javac -d out src/AccountFamily.java
java -cp out AccountFamily
```

## Project Structure
```
src/AccountFamily.java   source code
output/output.txt        sample run
```
