# Hibernate Banking App

A simple **core banking** application built with **Java** and **Hibernate (JPA)** using **MySQL** for persistence. It demonstrates clean domain modeling, transaction-safe money operations, and layered architecture (Entity → DAO/Repository → Service). Ideal for showcasing Java + ORM fundamentals for entry-level Java Developer roles.

---

## ✨ Features
- **Customer onboarding**: create/update customers, open accounts.
- **Account operations**: deposit, withdraw, transfer (atomic).
- **Transactions history**: per-account ledger with timestamps.
- **Validation & exception handling**: prevents overdrafts and invalid operations.
- **DAO/Service pattern** with Hibernate Session/Transaction management.
- **Config-driven** database connection via `hibernate.cfg.xml` (or JPA `persistence.xml`).

---

## 🛠 Tech Stack
- Java 8+ (or whichever version you used)
- Hibernate ORM
- MySQL (or other relational DB)
- Maven/Gradle (specify build tool)
- JUnit/TestNG (mention if tests included)
- (Optional) Logging: SLF4J + Logback

---

## 🚀 Getting Started

### Prerequisites
- Install Java JDK (version X)
- Install MySQL and create database `banking_db` (or desired name)
- (Optional) Install Maven/Gradle

### Setup
1. Clone the repository  
   ```bash
   git clone https://github.com/vivekjaiswal04/hibernate-banking-app.git
   cd hibernate-banking-app
