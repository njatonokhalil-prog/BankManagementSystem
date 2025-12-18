Software Requirements Specification (SRS)
Bank Management System
1. Introduction
1.1 Project Title
Bank Management System
1.2 Purpose
The purpose of this document is to describe the functional and non-functional requirements of the Bank Management System.
This system is developed as part of an academic project in Software Engineering.
1.3 Scope
The Bank Management System is a Java-based application that allows basic bank operations such as account management and payment processing using different payment methods.
2. General Description
2.1 Product Overview
The system allows users to:
- Create a bank account
- Deposit money
- Withdraw money
- Make payments using different payment methods
2.2 Users
- Bank staff (simulation)
- Students (academic use)
2.3 Operating Environment
- Operating System: Linux (Ubuntu) / Windows
- Programming Language: Java
- IDE: Visual Studio Code
- Version Control: Git & GitHub (SSH)
3. Functional Requirements
3.1 Account Management
- The system shall allow the creation of a bank account.
- The system shall allow users to deposit money.
- The system shall allow users to withdraw money.
- The system shall display the account balance.
3.2 Payment Management
- The system shall support payment by cash.
- The system shall support payment by bank card.
- The system shall support payment by cheque.
- The system shall process payments using a common payment interface.
3.3 System Operations
- The system shall allow interaction through a main program.
- The system shall display messages for successful or failed operations.
4. Non-Functional Requirements
4.1 Performance
- The system shall respond immediately to user actions.
4.2 Security
- The system does not store sensitive real banking data.
- GitHub access is secured using SSH keys.
4.3 Maintainability
- The system shall use Object-Oriented Programming principles.
- The code shall be well-structured and readable.
4.4 Portability
- The system shall run on any machine with Java installed.
5. Technical Constraints
- Programming language: Java
- Version control system: Git
- Repository hosting: GitHub
- Development environment: VS Code
6. Project Organization
6.1 Project Structure
- "bank" package: core banking logic
- "payment" package: payment method implementations
6.2 Development Method
- Incremental development
- Regular commits to GitHub
7. Conclusion
This document defines the requirements of the Bank Management System.
The project aims to apply software engineering principles such as modularity, abstraction, and version control.
Author: Ousmane Khalil, NJATONO
Academic Level: INFORMATIQUE L1