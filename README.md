
# Enterprise Operations Manager (EOM)

## 📌 Overview

**Enterprise Operations Manager (EOM)** is a centralized web-based application designed to streamline enterprise operations by integrating **Customer Management, Inventory Management, and Order Management** into a unified system.

The application eliminates manual inefficiencies, automates stock updates, enforces role-based security, and provides real-time dashboards for better business decision-making.

---

## 🚨 Problem Statement

Enterprises commonly face operational challenges such as:

* Disconnected systems for customers, inventory, and orders
* Manual stock tracking leading to inaccuracies
* Delays in order fulfillment
* Lack of role-based access control (RBAC)
* No real-time business insights
* Absence of automated low-stock alerts

These issues result in:

* Increased operational costs
* Reduced efficiency
* Security risks
* Lower customer satisfaction

---

## 💡 Solution

Enterprise Operations Manager provides:

* ✅ Centralized data management
* ✅ Secure authentication using Spring Security
* ✅ Role-Based Access Control (RBAC)
* ✅ Automated inventory updates
* ✅ Low-stock alerts
* ✅ Real-time business dashboards
* ✅ Order creation with automatic stock deduction
* ✅ Responsive and user-friendly interface

---

## 🏗️ System Architecture

### 1️⃣ Frontend (Web UI)

  * Not ye Developed

### 2️⃣ Backend (Spring Boot)

* REST APIs for business logic
* Spring Security for authentication and authorization
* Spring Data JPA for database operations
* Modular structure:

  * Customer Management Module
  * Inventory Management Module
  * Order Management Module
  * Role & Permission Management Module

---

### 3️⃣ Database (MySQL)

* Relational schema for:

  * Users
  * Roles
  * Customers
  * Inventory
  * Orders
  * Order Items
* Supports transactional integrity
* Ensures real-time data consistency

---

### 🔐 Security Features

* Secure login & session management
* Role-based access (Admin / Staff)
* Fine-grained permission control

---

## 🔄 Application Workflow

1. User logs in securely.
2. Role-based permissions determine accessible modules.
3. Admin manages users, roles, customers, and inventory.
4. Staff creates and tracks orders.
5. Stock is automatically deducted upon order creation.
6. Dashboard updates in real time.
7. Low-stock alerts are triggered when inventory drops below threshold.

---

## ✨ Key Features

### 👥 Customer Management

* Add, update, delete customers
* Track purchase history

### 📦 Inventory Management

* Add and update products
* Automated stock deduction
* Low inventory alerts

### 🛒 Order Management

* Create and manage orders
* Automatic stock updates
* Order tracking

### 📊 Dashboard
* Not done yet (Real-time business metrics, Operational insights)

### 🔐 Role Management

* Admin and Staff roles
* Restricted access control

---

## 🛠️ Technology Stack

| Layer      | Technology           |
| ---------- | -------------------- |
| Backend    | Spring Boot          |
| Security   | Spring Security      |
| Database   | MySQL                |
| ORM        | Spring Data JPA      |
| Build Tool | Maven                |

---

## 🚀 Installation & Setup

### Prerequisites

* Java 17+
* Maven
* MySQL Server
* IDE (IntelliJ / Eclipse / VS Code)

### Steps

1. Clone the repository:

```bash
git clone <repository-url>
```

2. Navigate to project directory:

```bash
cd enterprise-operations-manager
```

3. Configure `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/eom_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

4. Run the application:

```bash
mvn spring-boot:run
```

5. Access in browser:

```
http://localhost:8080
```

---

## 📈 Possible Future Enhancements

### 🔐 Security Enhancements

* Two-Factor Authentication (2FA)
* Single Sign-On (SSO)
* Audit Logging
* IP-based access restriction

### 📊 Dashboard & Analytics

* Advanced charts and graphs
* Export reports (PDF/Excel)
* AI-based stock prediction
* Customizable dashboards

### 👥 Customer Enhancements

* Loyalty program
* Email/SMS integration
* Customer segmentation

### 📦 Inventory Enhancements

* Barcode/QR scanning
* Supplier management
* Batch & expiry tracking
* Multi-warehouse support

### 🛒 Order Enhancements

* Auto-generated invoices (PDF)
* Payment gateway integration
* Real-time delivery tracking

---

## 📌 Project Goals

* Improve operational efficiency
* Reduce manual errors
* Enhance data security
* Provide real-time visibility
* Increase customer satisfaction

---

## 👨‍💻 Author

Developed as part of an enterprise-level system design and full-stack application project.


