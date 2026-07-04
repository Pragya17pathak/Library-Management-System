# 📚 Library Management System

A modern **Java Swing-based Library Management System** with **MySQL database integration** that helps manage books, students, book issuing, returns, and fine calculation through an intuitive graphical interface.

---

## 📌 Project Overview

The Library Management System is a desktop application developed using **Java Swing** and **MySQL**. It provides an easy-to-use interface for librarians to efficiently manage books, students, book transactions, and library records.

The project demonstrates the use of **GUI development**, **JDBC connectivity**, **database management**, and **Object-Oriented Programming (OOP)** concepts.

---

# ✨ Features

- 📖 Add New Books
- 🔍 Search Books by ID or Title
- 👨‍🎓 Student Management
- 📚 Issue Books
- 🔄 Return Books
- 💰 Automatic Fine Calculation
- 📊 Dashboard with Statistics
- 🖥️ Modern Java Swing GUI
- 🗄️ MySQL Database Integration
- 🎨 Custom Application Icon
- 🔒 Secure JDBC Database Connectivity

---

# 🛠️ Technologies Used

| Technology | Description |
|------------|-------------|
| Java | Core Programming Language |
| Java Swing | GUI Development |
| JDBC | Database Connectivity |
| MySQL | Database |
| VS Code | IDE |
| Git | Version Control |
| GitHub | Source Code Hosting |

---

# 📂 Project Structure

```
Library_Management/
│
├── assets/
│   └── library.png
│
├── screenshots/
│   ├── AddBook.png
│   ├── Dashboard.png
│   ├── IssueBook.png
│   ├── Login.png
│   ├── ReturnBook.png
│   ├── SearchBook.png
│   └── student.png
│
├── bin/
│
├── AddBookFrame.java
├── BookDatabase.java
├── Dashboard.java
├── DashboardDatabase.java
├── DashboardHomePanel.java
├── DBConnection.java
├── IssueBookFrame.java
├── IssueDatabase.java
├── LoginFrame.java
├── Main.java
├── MainPanel.java
├── ReturnBookFrame.java
├── ReturnDatabase.java
├── SearchBookFrame.java
├── SidebarPanel.java
├── SplashScreen.java
├── StudentDatabase.java
├── StudentFrame.java
├── library.sql
├── mysql-connector-j-9.7.0.jar
└── README.md
```

---

# 📸 Application Screenshots

## 🔐 Login Page

![Login](screenshots/Login.png)

---

## 📊 Dashboard

![Dashboard](screenshots/Dashboard.png)

---

## 📚 Add Book

![Add Book](screenshots/AddBook.png)

---

## 🔍 Search Book

![Search Book](screenshots/SearchBook.png)

---

## 👨‍🎓 Student Management

![Student Management](screenshots/student.png)

---

## 📖 Issue Book

![Issue Book](screenshots/IssueBook.png)

---

## 🔄 Return Book

![Return Book](screenshots/ReturnBook.png)

---

# ⚙️ Database Setup

### Step 1

Open MySQL Workbench or MySQL Command Line.

### Step 2

Create the database.

```sql
CREATE DATABASE library_db;
```

### Step 3

Import the provided SQL file.

```
library.sql
```

### Step 4

Update your database credentials in

```java
DBConnection.java
```

Example:

```java
DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/library_db",
    "root",
    "YOUR_PASSWORD"
);
```

---

# ▶️ How to Run

## Compile

```bash
javac -cp "mysql-connector-j-9.7.0.jar" -d bin *.java
```

## Run

```bash
java -cp "bin;mysql-connector-j-9.7.0.jar" Main
```

---

# 📖 Modules

### 📚 Book Management

- Add Books
- Search Books
- Update Book Availability

### 👨‍🎓 Student Management

- Register Students
- Search Student Records

### 📖 Book Issue

- Issue Books
- Update Available Quantity

### 🔄 Book Return

- Return Books
- Fine Calculation
- Update Availability

### 📊 Dashboard

- Total Books
- Available Books
- Issued Books
- Total Students

---

# 💻 Skills Demonstrated

- Java Programming
- Object-Oriented Programming
- Java Swing GUI
- JDBC
- MySQL
- SQL Queries
- Database Design
- Exception Handling
- Event Handling
- Git
- GitHub

---

# 🚀 Future Enhancements

- User Authentication
- Admin & Student Login
- Barcode Scanner Integration
- Book Reservation System
- Email Notifications
- PDF Report Generation
- Dark Mode
- Responsive UI
- Cloud Database Support

---

# 👩‍💻 Developer

**Pragya Pathak**

B.Tech Computer Science Engineering

Lovely Professional University

GitHub:
https://github.com/Pragya17pathak

---

# ⭐ Support

If you found this project helpful,

⭐ Star this repository

🍴 Fork the repository

📢 Share it with others

---

## 📜 License

This project is developed for educational purposes.

<<<<<<< HEAD
© 2026 Pragya Pathak. All Rights Reserved.

## 📜 License

This project is developed for educational purposes.

© 2026 Pragya Pathak. All Rights Reserved.
=======
© 2026 Pragya Pathak. All Rights Reserved.
>>>>>>> 2a4a290 (Update README with professional documentation)
