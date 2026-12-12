# Laundry Order Management System (LOMS)

## 1. Project Description
The Laundry Order Management System is a Java-based, CLI (Command Line Interface) application built to handle the end-to-end lifecycle of laundry orders. It was developed to demonstrate core software engineering concepts, including relational data integrity, strict state-machine transitions, and resilient file-based persistence.

## 2. System Rules & Constraints
The application enforces several strict business rules to ensure data validity:
*   **Identification:** Customers are identified by unique, auto-incremented IDs. Phone numbers must be exactly 10 digits and are strictly unique across the database.
*   **Order Quantities:** Orders must contain exactly three service categories (Wash, Dry, Iron). Each category accepts a maximum quantity of 50. An order cannot be placed if all quantities are zero.
*   **Financials:** Service rates are hardcoded (Wash: ₹50, Dry: ₹30, Iron: ₹20). Total charge is dynamically calculated based on user input.
*   **State Machine:** Orders are bound to a strict lifecycle: `PENDING` ➔ `READY` ➔ `COLLECTED`. Reversing the state or skipping a step is programmatically blocked.

## 3. Technical Stack & Implementation Details
*   **Language:** Java (Standard Edition)
*   **Paradigm:** Object-Oriented Programming (OOP)
*   **Storage:** Plain Text Files (Pipe-delimited `.txt` format)
*   **User Interface:** Console/Terminal (Scanner class)

### Core Technical Highlights:
*   **Transactional Integrity:** If saving an order or customer to the text file fails (e.g., I/O error), the application automatically performs an in-memory rollback, removing the unsaved entity from the active session to prevent data desynchronization.
*   **Atomic Writes:** File saves are performed by writing to a temporary `.tmp` file first, then replacing the target file. This prevents data corruption if the application crashes mid-write.
*   **Strict Parsing:** The `FileManager` performs rigorous validation on startup. If a text file is manually edited and contains bad formatting, missing fields, or duplicate IDs, the system halts and provides the exact line number of the error.

## 4. Application Workflow
1. **Startup:** Loads `customers.txt` and `orders.txt`. Rebuilds internal `HashSets` for IDs and phone numbers to ensure fast lookups.
2. **Staff Operations:** Register users, create orders, advance order statuses, and generate financial reports.
3. **Customer Operations:** Secure login via Customer ID to view personal order history and billing details.
4. **Shutdown:** Gracefully exits, ensuring all previously modified data is safely flushed to disk.

## 5. Directory Structure
```text
/Laundry-Tracker
 ├── src/
 │    ├── Main.java            # Console UI & Menu routing
 │    ├── LaundryService.java  # Core business logic & validation
 │    ├── FileManager.java     # File I/O & atomic write operations
 │    ├── LaundryOrder.java    # Order domain model & state logic
 │    ├── Customer.java        # Customer domain model
 │    ├── Staff.java           # Staff domain model
 │    └── User.java            # Abstract base class
 └── data/
      ├── customers.txt        # Auto-generated customer database
      ├── orders.txt           # Auto-generated order database
      └── report.txt           # Optional generated report
