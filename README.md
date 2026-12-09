# 💰 Online Personal Finance Management Platform

**JAVA CREW**

An online personal finance management platform designed to help users manage their income, expenses, budgets, savings, and financial goals in one place.

## 📌 About the Project

The Online Personal Finance Management Platform is a Java-based web application that helps users track their financial activities and manage their money efficiently.

The platform provides an easy-to-use interface where users can register, log in, record transactions, monitor their budgets, and track their financial goals.

## ✨ Features

- **User Registration & Login** – Secure account creation and authentication.
- **Dashboard** – View important financial information in one place.
- **Transaction Management** – Add, edit, delete, and view transactions.
- **Budget Management** – Create and manage personal budgets.
- **Financial Goals** – Set and track savings goals.
- **Transaction History** – View previous financial transactions.
- **Admin Panel** – Admin registration and dashboard functionality.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| JSP | Dynamic web pages |
| Servlets | Request handling |
| HTML & CSS | Frontend development |
| MySQL | Database management |
| JDBC | Database connectivity |
| Maven | Dependency management |
| Apache Tomcat 10.1 | Web application server |
| jBCrypt | Password hashing |

## 📂 Project Structure

```text
JAVA CREW/
│
├── src/
│   └── main/
│       ├── java/
│       │   ├── com/kuber/
│       │   ├── dao/
│       │   ├── database/
│       │   ├── model/
│       │   ├── service/
│       │   └── servlet/
│       │
│       └── webapp/
│           ├── login.jsp
│           ├── register.jsp
│           ├── dashboard.jsp
│           ├── budget.jsp
│           ├── financial-goals.jsp
│           ├── transaction-history.jsp
│           └── ...
│
├── pom.xml
└── README.md
```

## ⚙️ Requirements

Before running the project, install:

- Java JDK 25
- Apache Maven
- MySQL Server
- Apache Tomcat 10.1
- IntelliJ IDEA or another Java IDE

## 🚀 Installation & Setup

### 1. Clone the Repository

```bash
git clone https://github.com/Princekr1532/Online-Personal-Finance-Management-Platform.git
```

### 2. Open the Project

Open the `JAVA CREW` folder in IntelliJ IDEA as a Maven project.

### 3. Configure the Database

Create a MySQL database:

```sql
CREATE DATABASE money_management;
```

Configure your MySQL connection in the project's `DBConnection.java` file.

Update the database URL, username, and password according to your local MySQL configuration.

### 4. Build the Project

Run the following command from the project directory:

```bash
mvn clean package
```

### 5. Run the Application

Deploy the generated WAR file from the `target` folder to Apache Tomcat 10.1.

Start the Tomcat server and open:

```text
http://localhost:8080/JAVA-CREW-1.0-SNAPSHOT/
```

Use the deployed application context path if it differs.

## 🔐 Security

- Password hashing using jBCrypt.
- Database connectivity through JDBC.
- Server-side request processing using Java Servlets.

## 🎯 Project Objective

The main objective of this project is to provide a simple and effective platform for personal financial management. It helps users maintain financial records, control spending, manage budgets, and work towards their savings goals.
## 👨‍💻 Team Members

| S. No. | Developer Name | Role | Email |
|:---:|---|---|---|
| 1 | **Prince Kumar** | Developer | prince.25scse1180471@galgotiasuniversity.ac.in |
| 2 | **OM Yadav** | Countributor | om.25scse1410202@galgotiasuniversity.ac.in |
| 3 | **Ashutosh Mishra** | Countributor | ashutosh.25scse1410406@galgotiasuniversity.ac.in |
| 4 | **Manish Kumar** | Countributor | manish.25scse1410313@galgotiasuniversity.ac.in |

**Project Name:** Online Personal Finance Management Platform

**Team Name:** JAVA CREW

**University:** Galgotias University

## 👨‍💻 Team

**JAVA CREW**

Project: Online Personal Finance Management Platform

## 📄 License

This project is developed for educational purposes.
