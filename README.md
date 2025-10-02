# 💻 LapEase: Production-Ready Laptop Rental Management System

---

## 🚀 Project Overview

LapEase is a comprehensive, feature-rich web application built on **Spring Boot** designed to simulate the core business and logistical processes of a modern equipment rental company. It goes beyond basic CRUD operations to focus on **risk mitigation**, **stock management**, and a **realistic fulfillment workflow**.

This project was developed for academic placement and showcases proficiency in full-stack development, database management, and enterprise-level security practices.

### Key Problem Solved
The project solves the problem of ensuring **secure and reliable transactions** in a high-risk inventory environment by implementing robust sequential gates for fulfillment and identity verification.

---

## ✨ Core Features & Functionality

| Feature Area | Details |
| :--- | :--- |
| **Security** | **BCrypt** hashing of all user passwords (via Spring Security integration) and session-based authentication/authorization. |
| **Inventory & Stock** | Real-time tracking (`quantityInStock`). Stock is **decremented** upon booking and **incremented** upon return/cancellation. |
| **Risk Management (KYC)** | Digital collection of **KYC/National ID** details and a mandatory **Terms Agreement** checkbox during booking. |
| **Fulfillment Workflow** | Enforced sequential Admin actions for logistics: `Pending` → `Mark Out for Delivery` → `Verify ID` (marks as **Delivered**) → `Return` (marks as **Completed**). |
| **Admin Dashboard** | Full CRUD (Create, Read, Update, Delete) management of the laptop catalog and viewing of all detailed rental transaction history. |
| **User Experience** | Customer **Dashboard** for viewing their rental history, **Frontend JavaScript Date Validation**, and custom styled error pages (404/500). |

---

## 🛠️ Tech Stack

* **Backend:** Java 21+ (Spring Boot, Spring Data JPA, Spring Security)
* **Database:** H2 (File-Based Persistent Mode)
* **Templating:** Thymeleaf
* **Build Tool:** Maven

---

## ▶️ Getting Started (Local Setup)

Follow these steps to clone and run the application locally.

### Prerequisites

1.  **Java JDK 21+** installed.
2.  **Maven** installed.
3.  A Git client (Terminal/Git Bash).

### Installation and Run

1.  **Clone the Repository:**
    ```bash
    git clone [https://github.com/sudeepgorbal/lap-ease-rental-system.git](https://github.com/sudeepgorbal/lap-ease-rental-system.git)
    cd lap-ease-rental-system
    ```

2.  **Build and Run the Application:**
    The `ddl-auto=update` property will automatically create the required database tables and insert initial laptop data on the first run.
    ```bash
    # Use -DskipTests to avoid test failures if external database dependencies are missing
    mvn clean install -DskipTests
    mvn spring-boot:run
    ```

3.  **Access the Application:**
    Open your web browser and navigate to:
    `http://localhost:8080/`

---

## 🔑 Initial Credentials (For Testing)

Since the database is persistent, you must create new accounts on the first run.

1.  **Register Admin:** Go to `http://localhost:8080/signup` and create an account with the email: **`admin@lapease.com`**.
2.  **Register Customer:** Create a separate test account (e.g., `test@example.com`).
3.  **Log in as Admin** to access the dashboards:
    * **Laptop Management:** `/admin/laptops`
    * **Rental History:** `/admin/rentals`

---