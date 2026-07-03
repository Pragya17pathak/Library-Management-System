# 📚 Library Management System

A modern **Library Management System** developed using **Java Swing**, **MySQL**, **JDBC**, and **C++**. The application provides an easy-to-use graphical interface for managing books, students, book issuing, returns, and fine calculation.

---

## 📌 Features

- 🔐 Secure Login System
- 📊 Interactive Dashboard
- 📖 Add New Books
- 🔍 Search Books by ID or Title
- 👨‍🎓 Student Management
- 📚 Issue Books
- 🔄 Return Books
- 💰 Fine Calculation using C++
- 🗄️ MySQL Database Integration
- 🎨 Modern Java Swing User Interface
- 🚀 Splash Screen
- 🖼️ Custom Application Icon

---

## 🛠️ Technologies Used

| Technology | Purpose |
|------------|---------|
| Java | Core Application |
| Java Swing | Graphical User Interface |
| MySQL | Database |
| JDBC | Database Connectivity |
| C++ | Fine Calculation Module |
| VS Code | Development Environment |
| Git & GitHub | Version Control |

---

## 📂 Project Structure

```
Library_Management
│
├── assets/
│   └── library.png
│
├── bin/
│
├── AddBookFrame.java
├── Dashboard.java
├── LoginFrame.java
├── StudentFrame.java
├── SearchBookFrame.java
├── IssueBookFrame.java
├── ReturnBookFrame.java
├── Main.java
├── SplashScreen.java
│
├── BookDatabase.java
├── StudentDatabase.java
├── DashboardDatabase.java
├── IssueDatabase.java
├── ReturnDatabase.java
├── DBConnection.java
│
├── Fine.cpp
├── Fine.exe
├── Library.h
│
├── library.sql
├── mysql-connector-j-9.7.0.jar
└── README.md
```

---

## ⚙️ Prerequisites

Before running the project, make sure you have:

- Java JDK 17 or later
- MySQL Server
- VS Code or any Java IDE
- MySQL Connector/J (`mysql-connector-j-9.7.0.jar`)

---

## 🗄️ Database Setup

1. Open MySQL Workbench.
2. Create a new database (for example, `library_management`).
3. Import the provided `library.sql` file.
4. Update your database credentials in `DBConnection.java` if needed.

---

## ▶️ How to Run

### Compile

```bash
javac -d bin *.java
```

### Run

```bash
java -cp bin Main
```

---

## 💻 Application Modules

- Login Authentication
- Dashboard
- Book Management
- Student Management
- Book Issue
- Book Return
- Fine Calculation
- Database Connectivity

---

## 💰 Fine Calculation

The fine calculation module is implemented in **C++**.

Java executes `Fine.exe` whenever a book is returned, demonstrating integration between Java and C++.

---

## 📸 Screenshots

> Add screenshots of the application here.

Suggested screenshots:

- Login Page
- Dashboard
- Add Book
- Search Book
- Student Management
- Issue Book
- Return Book

---

## 🚀 Future Enhancements

- QR Code Based Book Management
- Barcode Scanner Integration
- Email Notifications
- Password Encryption
- User Roles (Admin / Librarian / Student)
- Report Generation (PDF & Excel)
- Book Reservation System
- Dark Mode

---

## 👩‍💻 Developed By

**Pragya Pathak**

B.Tech Computer Science Engineering

Lovely Professional University

---

## 📄 License

This project is developed for educational purposes.

---

⭐ If you found this project useful, consider giving it a star on GitHub!