# 💉 Vaccine Management System

## 📌 Project Overview
The Vaccine Management System is a Java-based application developed using Spring Boot and Spring Data JPA. It helps manage vaccine details by performing database operations such as adding, retrieving, checking availability, and deleting vaccine records.

## 🚀 Features
- Register a new vaccine.
- Register multiple vaccines in a batch.
- Retrieve all vaccine details.
- Fetch vaccine details using vaccine ID.
- Check vaccine availability.
- Count the total number of registered vaccines.
- Delete vaccine records by ID.
- Delete multiple vaccine records.

## 🛠️ Technologies Used
- **Java 17** – Programming Language
- **Spring Boot** – Application Framework
- **Spring Data JPA** – Database Operations
- **Hibernate** – ORM Framework
- **MySQL** – Database
- **Maven** – Dependency Management
- **Lombok** – Reduces Boilerplate Code
- **Eclipse / Spring Tool Suite** – Development Environment

## 📂 Project Structure
```text
VaccineManagement
│
├── src/main/java
│   └── com.cat
│       ├── VaccineManagementApplication.java
│       ├── model
│       │   └── VaccineDetails.java
│       ├── repo
│       │   └── VaccineRepo.java
│       └── service
│           ├── IVaccineMngmt.java
│           └── VaccineMngmtService.java
│
├── src/main/resources
│   └── application.properties
│
├── src/test
│
└── pom.xml
```

## ⚙️ Database Configuration

1. Install MySQL.
2. Create a database named `indhudb`.
3. Configure your database username and password in `application.properties`.

Example configuration:

```properties
spring.application.name=VaccineManagement
spring.datasource.url=jdbc:mysql://localhost:3306/indhudb
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=update
```

## ▶️ How to Run the Project

1. Clone the repository:
```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

2. Open the project in Eclipse or Spring Tool Suite.

3. Configure the MySQL database.

4. Update the database credentials in `application.properties`.

5. Run the `VaccineManagementApplication.java` file.

## 🎯 Learning Outcomes
- Understanding Spring Boot application development.
- Implementing CRUD operations using Spring Data JPA.
- Connecting Java applications with MySQL.
- Understanding the Repository and Service layers.
- Performing database operations using Hibernate.

## 👩‍💻 Author
**Indhu**

B.Tech – Computer Science and Engineering

---

⭐ If you find this project useful, feel free to explore the repository!
