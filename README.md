# Spring Boot Exercise Project (Code With Mosh)

## Project Overview
This repository contains exercises from the course *Spring Boot: Mastering the Fundamentals* by Code With Mosh.

**Important:** This is **not an original project**. It is a learning exercise to practice Spring Boot fundamentals, JPA/Hibernate, CRUD operations, and database handling.

### Original Contributions
- Added a `seed` file to populate the database with initial data.
- Improved password handling: passwords are no longer stored in plain text, unlike in the original course exercises.

## Purpose
The goal of this project is to practice:
- Spring Boot configuration (`application.properties` / YAML)
- Creating entities and repositories
- Performing CRUD operations
- Working with custom JPA queries (JPQL / @Query / native SQL)
- Handling relationships, sorting, pagination, and dynamic queries
- Reducing boilerplate code with Lombok 

## Technologies Used
- Java 17+
- Spring Boot
- Spring Data JPA + Hibernate
- Relational Database (MySQL)
- Lombok
- Maven

## Running the Project Locally
1. Clone the repository:

```git clone https://github.com/MKlimecka/Spring-Boot-exercises-part-1-```


2. Configure the database connection in `application.properties`.
3. Run the application:

```mvn spring-boot:run```


Or via your IDE (e.g., IntelliJ).

**Note:** This repository is intended for educational purposes and reflects exercises from the Code With Mosh course. 