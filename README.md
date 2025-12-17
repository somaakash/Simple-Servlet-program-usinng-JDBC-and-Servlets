# Simple Login Application using Java Servlet & JDBC

This is a beginner-level Java web application that demonstrates a **login system** using **Servlets, JDBC, MySQL, and HttpSession**.

---

## 📌 Project Description

In this project:
- A user enters **username** and **password**
- The application checks whether the entered values match the data stored in the **MySQL database**
- If credentials are correct, the user is redirected to the **Home page**
- If credentials are incorrect, an **invalid login message** is shown
- A **logout** option is provided which ends the session

This project was developed as part of learning **Java Web Development** at **[Codegnan](https://codegnan.com).**

---

## 🛠 Technologies Used

- Java (JDK 8+)
- Java Servlets
- JDBC
- MySQL
- HTML
- Apache Tomcat
- Eclipse IDE

---


## ⚙ How the Application Works

1. User opens the **login page**
2. Enters username and password
3. `LoginServlet` retrieves the values
4. JDBC checks credentials from MySQL database
5. If matched:
   - Session is created
   - User is redirected to Home page
6. If not matched:
   - Error message is displayed
7. Logout invalidates the session

---

## 🗄 Database Details

**Database Name:** `creden_tials`  
**Table Name:** `userdetails`

Check the sql file in this repo.

----
## 🚀 How to Run the Project

Import the project into Eclipse
Add MySQL JDBC Driver to the project
Configure Apache Tomcat Server
Create database and table in MySQL
Update database credentials in LoginServlet
Run the project on server
Open browser and visit:http://localhost:8080/YourProjectName/index.html




