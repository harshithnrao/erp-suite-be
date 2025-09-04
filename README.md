# ERP Suite Backend
This is the **backend** of the ERP Suite, built with **Spring Boot**, **Spring Security (JWT)**, and modularized across key enterprise resource planning domains like **HRMS**, **CRM**, **SCM**, and **Finance**.

---

## 🔧 Tech Stack

- **Java 17+**
- **Spring Boot 3.x**
- **Spring Data JPA**
- **Spring Security (JWT-based)**
- **POSTGRESQL**
- **Gradle**
- **Lombok**
- **RESTful APIs**

---


Each domain follows a standard MVC package structure:

- module/
- controller/
- service/
- dao/
- dto/
- model/


---

## 🔐 Authentication & Security

This backend uses **JWT (JSON Web Tokens)** for stateless authentication.

- On successful login, a JWT token is issued.
- The token is validated using a custom filter and `SecurityConfig`.


---

## 🧩 Module Breakdown

### ✅ HRMS (Human Resource Management System)
- **Employees, Departments, Attendance, Payroll, Leave Management**
- JWT-based Employee Login & Auth
- Controllers: `EmployeeController`, `LeaveRequestController`, etc.
- Services & DAOs for each entity

### ✅ CRM (Customer Relationship Management)
- **Leads, Customers, Contracts, Feedback, Proposals**
- DTO-rich architecture for frontend compatibility
- Controllers like `CustomerController`, `LeadController`, `ProposalController`

### ✅ SCM (Supply Chain Management)
- **Vendors, Purchase Orders, Inventory, Service Orders**
- Controllers include `ItemController`, `PurchaseOrderController`, etc.
- Models cover everything from `Item`, `RateSheet` to `Zone`

### ✅ Finance
- **Accounts Payable & Receivable, Invoices, Budgets, Transactions**
- Controllers: `InvoiceController`, `TransactionController`
- DTOs like `ReceivableAmountDto`, `TotalTaxDto`, etc.

---

## ⚙️ Running the Application

### 1. Clone the Repository
```
git clone https://github.com/harshithnrao/erp-suite-be.git
cd erp-suite-be
```
### 2. Set Up the Database
Create a POSTGRESQL database (e.g., erp_suite) and configure credentials in:
src/main/resources/application.properties

### 3. Apply SQL Dumps (Optional)
source src/main/resources/insert_dump.sql;
source src/main/resources/sql_dump.sql;

### 4. Run the App
./gradlew bootRun

The app will start on: http://localhost:8080

---
🧑‍💻 Author

Harshith N Rao | Software Developer | https://github.com/harshithnrao

⚠️ This project is a work-in-progress. Actively seeking feedback and collaboration.
