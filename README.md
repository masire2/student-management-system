# 🎓 Student Management System

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java)
![MySQL](https://img.shields.io/badge/MySQL-00758F?style=for-the-badge&logo=mysql)

## 📌 Overview

This is a Java-based Student Management System built using the MVC (Model-View-Controller) architecture. The system integrates a MySQL database and a file-based search mechanism to manage students, lecturers, courses, scores, and library operations.

---

## 📂 Project Structure

```
student-management-system/
├── src/              # Source code (MVC structure)
│   ├── controller/   # Controller classes
│   ├── dao/          # Data Access Objects
│   ├── model/        # Model classes
│   ├── service/      # Service layer
│   └── view/         # GUI views (Swing)
├── schema.sql        # Database schema
├── run.sh            # Run script
├── lib/              # MySQL connector (optional)
└── README.md
```

---

## 🧠 System Architecture

### 🔹 Planning

* Reviewed existing files and system requirements
* Designed an implementation plan based on modular architecture

---

### 🔹 Models

The system is structured using well-defined models:

* Lecturer
* Book
* BorrowedBook
* Reservation

---

### 🔹 Database Connection & DAOs

Handles all database interactions using JDBC:

* DatabaseConnection utility
* StudentDAO
* LecturerDAO
* CourseDAO
* ScoreDAO
* BookDAO

---

### 🔹 File-Based Search System

* Implements real-time book search
* Supports dynamic search results while typing

---

### 🔹 Views & Controllers

GUI components and logic controllers include:

* Main Dashboard GUI
* Student Management Panels
* Course & Score Management Panels
* Library Management Panels

---

## ✨ Features

* Student and Lecturer management
* Course allocation
* Score recording (CAT & Exam)
* Result processing
* Library system (borrow, return, reserve books)
* Real-time search functionality
* Dual storage system:

  * MySQL Database
  * File-based system

---

## 🛠️ Technologies Used

* Java (Swing for GUI)
* MySQL
* JDBC
* MVC Design Pattern

---

## ⚙️ Setup Instructions

1. Clone the repository:

```bash
git clone https://github.com/your-username/student-management-system.git
```

2. Configure MySQL database

3. Update database connection settings in [`src/dao/DatabaseConnection.java`](src/dao/DatabaseConnection.java)

4. Run the main application:

```bash
./run.sh
```

---

## 📦 Database Schema

The database schema is defined in [`schema.sql`](schema.sql). Import this file into your MySQL database to set up the required tables.

---

## 🔧 Project Structure (Alternative View)

```text
models/
dao/
views/
controllers/
database/
```
