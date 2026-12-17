
# 🎬 ProjetDVD — DVD Library Management System

## Overview

ProjetDVD is a full-stack Java web application developed
as part of my academic training in web development.

The application allows authenticated users to manage
a DVD collection, search for movies, and manage DVD
borrowing and returns.

## Features

- User authentication and logout
- BCrypt password verification
- Session management and access control
- Add, edit, delete and view DVDs
- Search DVDs by title
- Pagination
- DVD borrowing and returns
- Database persistence

## Technologies Used

| Technology       | Purpose                         |
|------------------|---------------------------------|
| Java 17          | Backend development             |
| Jakarta Servlets | Request handling                |
| Thymeleaf        | Dynamic web pages               |
| HTML / CSS       | User interface                  |
| Hibernate        | Object-relational mapping       |
| JPA              | Data persistence                |
| MySQL            | Relational database             |
| BCrypt           | Password verification           |
| Maven            | Dependency and build management |
| Apache Tomcat    | Application server              |

## Application Architecture

The application follows an MVC-style architecture,
separating presentation, request handling, business
logic and database access.

- Model: Java entities
- View: Thymeleaf templates
- Controller: Jakarta Servlets
- DAO: Database access operations
- Filters: Authentication and access control

## Project Structure

    ProjetDVD/
    ├── src/main/
    │   ├── java/com/projetdvd/
    │   │   ├── config/
    │   │   ├── dao/
    │   │   ├── filters/
    │   │   ├── model/
    │   │   ├── servlets/
    │   │   └── util/
    │   ├── resources/
    │   │   ├── META-INF/
    │   │   └── templates/
    │   └── webapp/
    ├── pom.xml
    ├── .gitignore
    └── README.md

## Getting Started

### Prerequisites

- Java JDK 17
- Maven
- MySQL Server
- Apache Tomcat 10.1
- IntelliJ IDEA or another Java IDE

### Installation

1. Clone the repository:

       git clone https://github.com/0Saeyeon/ProjetDVD.git

2. Open the project in your IDE.

3. Configure your MySQL database.

4. Copy persistence.example.xml to persistence.xml
   inside src/main/resources/META-INF/.

5. Update the database connection settings with
   your local credentials.

6. Build the application:

       mvn clean package

7. Deploy the generated WAR file to Tomcat.

## Security

Database credentials are excluded from version control.
A configuration template is provided for local setup.

## Skills Demonstrated

- Object-oriented programming
- Full-stack Java development
- MVC architecture
- CRUD operations
- Relational database management
- User authentication
- Dependency management
- Git version control

## Screenshots

Application screenshots will be added soon.

## Project Status

Academic project developed for educational purposes
and showcased as part of my web development portfolio.

## Author

GitHub: https://github.com/0Saeyeon
