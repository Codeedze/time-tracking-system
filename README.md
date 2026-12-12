# Time Tracking System

A Java Full-Stack application (Desktop GUI + Web Application) for tracking employee work hours, built for the SCSE 3rd Semester Live Project.

## Team Members & Contributions

| Name | Roll Number | Role & Contributions |
| :--- | :--- | :--- |
| **Kshitiz Shukla** | 25SCSE101077 | **Lead Full-Stack Developer & Architect**<br><br>• Designed the core MVC architecture.<br>• Developed the Backend layer (DAOs, Services, and Models).<br>• Implemented the Database Singleton connection and Transaction Management.<br>• Built and deployed the Web Servlets (Login, Dashboard, Routing) to Tomcat.<br>• Integrated the Multithreading background tasks. |
| **Siddhansh Dubey** | 25SCSE101093 | **Frontend & UI/UX Developer**<br><br>• Designed the CSS and HTML layouts for the JSP pages (Login, Admin, Employee).<br>• Ensured responsive design and clean aesthetics across the web interface.<br>• Created the User Management web forms and input validation. |
| **Muhammad Hanjila** | 25SCSE101137 | **Database Engineer & QA**<br><br>• Designed the MariaDB schema, tables, and foreign key constraints.<br>• Wrote the SQL scripts for data population and testing.<br>• Assisted in debugging JDBC connection issues during server deployment. |
| **Ansh Sharma** | 25SCSE101098 | **Reporting & Documentation**<br><br>• Integrated JFreeChart libraries to generate dynamic server-side graphs.<br>• Authored the project documentation and setup instructions.<br>• Conducted manual testing of the transaction rollback scenarios and background thread execution. |

<br>

**Course:** 3rd Semester SCSE — 2029 Passout  
**University:** Galgotias University  
**Program:** GUVI Live Project

---

## 🧪 Testing & Validation
The project includes automated backend tests to ensure data integrity:
*   **Transaction Management:** Run `src/test/TestTransaction.java` to verify that deleting a non-existent user triggers a database rollback without crashing the system.
*   **Multithreading:** Run `src/test/TestService.java` to verify that the `AutoSaveThread` safely drains the `TimeLogManager` queue and saves pending logs exactly once without race conditions.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Frontend (Desktop) | Java Swing (GUI) |
| Frontend (Web) | JSP, HTML, CSS |
| Backend (Web) | Java Servlets |
| Database | MariaDB (MySQL-compatible) |
| Connectivity | JDBC + PreparedStatement |
| Charts | JFreeChart 1.5.4 |
| Concurrency | Java Threads + `synchronized` |
| Driver | MariaDB Connector/J 3.3.5 |

---

## Features

### Admin
- User management (Create, Read, Update, Delete)
- View all employees' time logs
- Reports with bar, pie, and log-count charts using JFreeChart
- System settings for work hours and break time
- Transactional user deletion (user and related logs deleted atomically)

### Employee
- Log daily work hours with validation
- View personal logs and total hours
- Personal productivity reports

---

---

##  Innovation & Extra Effort (Review 2)

To exceed the basic requirements of a standard CRUD web application, the following advanced features were implemented:

1. **Server-Side Dynamic Charting:** Integrated the **JFreeChart** library directly into a Servlet (`ReportServlet.java`). The server dynamically generates the graphical reports as PNG images on the fly and streams them to the browser.
2. **Concurrency in a Web Environment:** Successfully adapted the Review 1 Multithreading logic for the Web. An `AppContextListener` boots the `AutoSaveThread` as a background daemon when Tomcat starts, ensuring pending time logs are safely saved without blocking user web requests.
3. **Session Security Filter:** Implemented an `AuthFilter.java` (implements `javax.servlet.Filter`) that intercepts all incoming HTTP requests, ensuring that unauthorized users cannot access the Admin or Employee dashboards by simply typing the URL.

## Architecture

```text
Browser (JSP/HTML) / Desktop (Java Swing)
      |
      v
Servlet (Controller)
      |
      v
Service Layer (Interfaces + Implementations)
      |
      v
DAO Layer (JDBC + PreparedStatement + Transactions)
      |
      v
MariaDB (users | time_logs | settings)
