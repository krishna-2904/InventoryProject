📦 Inventory Management System (Java)

A Java-based Inventory Management System developed using Core Java, JDBC, Servlets, Swing GUI, and MVC architecture.
This project demonstrates object-oriented design, database connectivity, and web application concepts.

🔧 Technologies Used

Java (JDK 8+)

Swing (GUI version)

JDBC (SQLite Database)

Apache Tomcat 9

Servlets (jakarta.servlet)

HTML & CSS (Frontend)

MVC Architecture

🧠 Project Architecture (MVC)
Model       → Product, GeneralProduct, PerishableProduct
DAO Layer   → ProductDAO, ProductDAOImpl
Controller  → AddProductServlet, ViewProductServlet, DeleteProductServlet
View        → Swing GUI + HTML pages

📁 Project Structure
InventoryProject/
│
├── src/
│   ├── Product.java
│   ├── GeneralProduct.java
│   ├── PerishableProduct.java
│   ├── InventoryManager.java
│   ├── InventoryGUI.java
│   ├── ProductDAO.java
│   ├── ProductDAOImpl.java
│   ├── DBConnection.java
│   ├── AddProductServlet.java
│   ├── ViewProductServlet.java
│   └── DeleteProductServlet.java
│
├── WebContent/
│   ├── index.html
│   ├── addProduct.html
│   └── viewProduct.html
│
├── inventory.db
├── README.md

✨ Features
🖥 Desktop (Swing)

Add products

Update products

Delete products

Display inventory in table form

🌐 Web (Servlets)

Add product using HTML form

View products using servlet

Delete products from database

📦 Product Types

General Products

Perishable Products (with expiry date)

⚙ How to Run (Swing Version)
javac *.java
java InventoryGUI

⚙ How to Run (Web Version)

Install Apache Tomcat 9

Copy project folder to:

apache-tomcat-9.0.113/webapps/InventoryProject


Start Tomcat:

startup.bat


Open browser:

http://localhost:8080/InventoryProject/

🗄 Database

SQLite

Auto-managed using JDBC

File: inventory.db

🎯 Learning Outcomes

Object Oriented Programming

MVC Architecture

JDBC Database Connectivity

Servlet Lifecycle

GUI Development using Swing

Web Application Deployment

👨‍💻 Author

Krishna
Engineering Student
Java & Backend Developer