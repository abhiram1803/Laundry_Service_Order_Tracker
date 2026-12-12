# 🧺 Laundry Service Order Tracker

A robust, console-based Java application designed to streamline daily operations for a laundry business. Built with a focus on data integrity, strict state management, and defensive programming.

## 📖 Overview

The Laundry Service Tracker provides a dual-interface system allowing staff to manage customer profiles, generate orders, and track their lifecycle, while enabling customers to view their personal profiles and order statuses. 

The system guarantees data consistency through a text-based persistence layer featuring atomic file writes and in-memory rollbacks to prevent data corruption.

## ✨ Key Features

*   **Role-Based Access:** Separate, tailored menus for `Staff` (admin operations) and `Customer` (view-only access).
*   **Strict Workflow Engine:** Orders follow a strict state machine: `PENDING` → `READY` → `COLLECTED`. Invalid transitions are automatically rejected.
*   **Automated Billing:** Instantly calculates order totals based on quantities for Wash (₹50), Dry (₹30), and Iron (₹20).
*   **Smart Validation:** Prevents duplicate customer registration via phone numbers, and ensures quantities stay within allowed limits (0-50).
*   **Fail-Safe Persistence:** Uses atomic file writes (temp file replacement) and in-memory rollback mechanisms if disk operations fail.
*   **Business Reporting:** Generates real-time summaries of total sales and order statuses.

## 🏗️ Architecture & OOP Design

The project is structured using clean Object-Oriented principles:

*   **Inheritance & Polymorphism:** An abstract `User` class is extended by `Customer` and `Staff` classes, enforcing a unified `showProfile()` contract.
*   **Encapsulation:** Defensive copying (e.g., cloning arrays in `LaundryOrder`) and unmodifiable list views prevent external mutation of internal state.
*   **Separation of Concerns:**
    *   `Main.java`: Console UI and user interaction.
    *   `LaundryService.java`: Core business logic, state validation, and rollback handling.
    *   `FileManager.java`: Disk I/O, parsing, and atomic file operations.
    *   `LaundryOrder.java` / `Customer.java`: Domain models.

## 📂 Data Persistence Format

Data is stored locally in a `data/` directory using pipe-delimited (`|`) text files:

*   `customers.txt` → `id|name|phone`
*   `orders.txt` → `id|customerId|washQty,dryQty,ironQty|status`
*   `report.txt` → Generated summary of business metrics.

## 🚀 How to Run

1.  Ensure you have **Java (JDK 8 or higher)** installed.
2.  Clone this repository or download the source files.
3.  Compile the project:
    ```bash
    javac *.java
    
