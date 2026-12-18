# Employee Management System

## 1. Project Overview

The Employee Management System is a Java-based web application designed to manage employee information efficiently.

It provides a common login system for Admin and Employees with role-based access. The Admin can add, view, update, delete, and search employee records. Employees can log in to view their personal details, update their profiles, and change their passwords.

The application uses Java, JSP, Servlets, JDBC, and MySQL to provide a structured and user-friendly employee management solution.

## 2. Technologies Used

**Frontend:**
- HTML5
- CSS3
- Bootstrap 5
- JSP (Java Server Pages)

**Backend:**
- Core Java
- Java Servlets
- JDBC

**Database:**
- MySQL
- MySQL Workbench

**Tools and Server:**
- Eclipse IDE
- Apache Tomcat 9
- MySQL Connector/J

## 3. Features Implemented

### Admin Module
- Admin login.
- View all employee records.
- Add new employees.
- Update employee details.
- Delete employee records.
- Search employees using keywords.
- Admin dashboard to manage employee information.

### Employee Module
- Employee registration and login.
- View personal profile.
- Update personal details such as name, contact number, and address.
- Change password.
- Logout functionality.

### Common Features
- Common login page for Admin and Employees.
- Role-based access control.
- Session management.
- Authentication and authorization filters.
- Form validation.
- Database connectivity using JDBC.
- Responsive user interface using Bootstrap.

## 4. Project Structure

```text
EmployeeManagementSystem
│
├── Java Resources
│   └── src
│       └── com.ems
│           ├── controller
│           │   ├── HomeServlet.java
│           │   ├── LoginServlet.java
│           │   ├── RegisterServlet.java
│           │   ├── LogoutServlet.java
│           │   ├── AdminDashboardServlet.java
│           │   ├── EmployeeDashboardServlet.java
│           │   ├── AddEmployeeServlet.java
│           │   ├── EditEmployeeServlet.java
│           │   ├── DeleteEmployeeServlet.java
│           │   ├── SearchEmployeeServlet.java
│           │   ├── UpdateEmployeeProfileServlet.java
│           │   └── ChangePasswordServlet.java
│           │
│           ├── dao
│           │   ├── UserDAO.java
│           │   ├── UserDAOImpl.java
│           │   ├── EmployeeDAO.java
│           │   ├── EmployeeDAOImpl.java
│           │   └── DAOException.java
│           │
│           ├── model
│           │   ├── User.java
│           │   └── Employee.java
│           │
│           ├── service
│           │   ├── UserService.java
│           │   └── EmployeeService.java
│           │
│           ├── service.impl
│           │   ├── UserServiceImpl.java
│           │   └── EmployeeServiceImpl.java
│           │
│           ├── filter
│           │   ├── AuthenticationFilter.java
│           │   └── AuthorizationFilter.java
│           │
│           ├── util
│           │   └── DBConnection.java
│           │
│           └── bootstrap
│               └── AdminBootstrap.java
│
├── WebContent
│   ├── WEB-INF
│   │   ├── views
│   │   │   ├── login.jsp
│   │   │   ├── register.jsp
│   │   │   ├── admin-dashboard.jsp
│   │   │   ├── employee-dashboard.jsp
│   │   │   ├── add-employee.jsp
│   │   │   ├── edit-employee.jsp
│   │   │   ├── update-profile.jsp
│   │   │   └── change-password.jsp
│   │   │
│   │   └── lib
│   │
│   └── web.xml
│
└── README.md
```

## 5. Database Setup

**Database Name:** `employee_management`

Create the database in MySQL Workbench:

```sql
CREATE DATABASE employee_management;

USE employee_management;
```

**Create Users Table:**

```sql
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'EMPLOYEE') NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

**Create Employees Table:**

```sql
CREATE TABLE employees (
    employee_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL UNIQUE,
    employee_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    department VARCHAR(100) NOT NULL,
    designation VARCHAR(100) NOT NULL,
    salary DECIMAL(10,2) NOT NULL,
    contact VARCHAR(15) NOT NULL,
    address VARCHAR(255),
    joining_date DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_employee_user
    FOREIGN KEY (user_id) REFERENCES users(user_id)
    ON DELETE CASCADE
);
```

**Configure Database Connection:**

Update the MySQL credentials in `DBConnection.java`:

```java
private static final String URL =
    "jdbc:mysql://localhost:3306/employee_management";

private static final String USERNAME = "root";

private static final String PASSWORD = "your_mysql_password";
```

Replace `your_mysql_password` with your actual MySQL password.

## 6. How to Run the Project

1. Install JDK, Eclipse IDE, Apache Tomcat 9, and MySQL.
2. Import or open the Employee Management System project in Eclipse.
3. Create the `employee_management` database in MySQL Workbench.
4. Execute the SQL queries to create the `users` and `employees` tables.
5. Configure database credentials in `DBConnection.java`.
6. Add MySQL Connector/J and JSTL libraries to the project.
7. Run `AdminBootstrap.java` using **Run As → Java Application** to create the default Admin account.
8. Configure Apache Tomcat 9 in Eclipse.
9. Add the project to the Tomcat server.
10. Start the server and select **Run As → Run on Server**.

Open the application in your browser:

```text
http://localhost:8080/EmployeeManagementSystem/login
```

**Default Admin Credentials:**

- Email: admin@gmail.com
- Password: admin123

Employees can register through the registration page.

## 7. Future Enhancements

- Implement password encryption using BCrypt.
- Add employee profile photo upload.
- Add pagination for employee records.
- Export employee details to PDF and Excel.
- Implement attendance management.
- Add leave management functionality.
- Develop salary and payroll management.
- Add email notifications.
- Improve application security and validation.


**Developed by:** **Sravani Bera** 

**Institute:** Codegnan
