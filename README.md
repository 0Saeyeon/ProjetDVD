# ProjetDVD — DVD Library Management System

ProjetDVD is a full-stack Java web application for organizing a shared DVD collection. It was developed as an academic project and subsequently modernized for my web development portfolio.

The application combines a relational database, Java servlets, server-rendered Thymeleaf views, and a responsive dark interface. Users can manage their own DVDs, browse the shared catalog, and track which DVDs are currently held by other users.

## Features

- User authentication with BCrypt password verification and session-based access control.
- DVD creation, viewing, editing and deletion (CRUD).
- Search by French or original title, sorting, and pagination.
- Two catalog layouts: gallery and list, with the preferred view remembered in local browser storage.
- DVD ownership, current-holder tracking, borrowing and returning.
- Owner-aware management actions and server-side validation.
- Detailed DVD records, including release year, category, duration, cast, director, summary, language, format and cover image.
- Responsive dark interface with shared navigation, reusable CSS and local demonstration artwork.

## Application Preview

### Sign in

![Login screen](docs/screenshots/login.png)

### DVD catalog — gallery

![Gallery view](docs/screenshots/gallery.png)

### DVD catalog — list

![List view](docs/screenshots/list.png)

### DVD details and management

| DVD details                                     | Add a DVD                                     |
|-------------------------------------------------|-----------------------------------------------|
| ![DVD details](docs/screenshots/dvd-detail.png) | ![Add DVD form](docs/screenshots/add-dvd.png) |

### Borrowed DVDs

![Borrowed DVDs](docs/screenshots/borrowed-dvds.png)

### Mobile layout

<img src="docs/screenshots/mobile.png" alt="Responsive mobile layout of ProjetDVD" width="307">

## Technology Stack

| Layer                | Technologies                                                |
|----------------------|-------------------------------------------------------------|
| Frontend             | HTML5, CSS3, JavaScript, Thymeleaf 3.1                      |
| Backend              | Java 17, Jakarta Servlet 6.0                                |
| Persistence          | Jakarta Persistence (JPA), Hibernate ORM 6.4                |
| Database             | MySQL-compatible database; tested locally with MariaDB 10.4 |
| Authentication       | BCrypt, HTTP sessions, authentication filter                |
| Build and deployment | Apache Maven, WAR packaging, Apache Tomcat 10.1             |
| Version control      | Git, GitHub                                                 |

## Architecture

The application follows an MVC-style architecture and separates the view, request handling, domain model and database access layers.

```mermaid
flowchart LR
    A[Browser] --> B[Authentication filter]
    B --> C[Jakarta Servlets]
    C --> D[DAO layer]
    D --> E[JPA / Hibernate]
    E --> F[(MySQL / MariaDB)]
    C --> G[Thymeleaf templates]
    G --> A
```

- **Model:** Java entities represent DVDs, users, categories and roles.
- **View:** Thymeleaf renders the HTML pages; CSS and JavaScript handle responsive layouts and display preferences.
- **Controller:** Jakarta Servlets process HTTP requests, validate inputs and coordinate application operations.
- **Data access:** DAOs execute database queries and transactions through JPA and Hibernate.
- **Authentication:** An application filter protects authenticated routes and sessions.

## Project Structure

```text
ProjetDVD/
├── db/
│   └── demo-data.sql
├── docs/
│   └── screenshots/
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
│   │   │   └── persistence.example.xml
│   │   └── templates/
│   │       ├── login.html
│   │       ├── layout.html
│   │       └── dvd-*.html
│   └── webapp/
│       ├── css/projetdvd.css
│       └── images/posters/
├── pom.xml
└── README.md
```

## Getting Started (Local Development)

### Prerequisites

- JDK 17
- Apache Maven
- MySQL 8.0 or a compatible MariaDB server
- Apache Tomcat 10.1
- A local database user with permission to create or update tables in the demonstration database

### 1. Clone the project

```bash
git clone https://github.com/0Saeyeon/ProjetDVD.git
cd ProjetDVD
```

### 2. Create a fresh demonstration database

In your local database administration tool, execute:

```sql
CREATE DATABASE IF NOT EXISTS projetdvd_demo
CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 3. Configure JPA locally

Copy `src/main/resources/META-INF/persistence.example.xml` to `persistence.xml` in the same directory.

Set the JDBC URL to your local database, enter your own database username and password, and ensure `hibernate.hbm2ddl.auto` is set to `update` for the initial schema creation. For example, for a local development database:

```xml
<property name="jakarta.persistence.jdbc.url"
          value="jdbc:mysql://127.0.0.1:3306/projetdvd_demo?useSSL=false&amp;serverTimezone=UTC"/>
```

If your local MySQL 8 server requires public key retrieval for authentication, configure its JDBC connection accordingly; use a verified TLS connection for a production environment. For MariaDB, use settings compatible with your server. Keep the password in your private local configuration and never commit it.

### 4. Build and deploy

```bash
mvn clean package
```

Deploy `target/ProjetDVD.war` to Tomcat's `webapps` directory and start Tomcat. Keep the default application context name `/ProjetDVD`.

Open [http://localhost:8080/ProjetDVD/login](http://localhost:8080/ProjetDVD/login).

Try submitting the login form once to initialize JPA and the database schema. An invalid-credentials message is expected before adding the demonstration users. Verify that the tables `utilisateur` and `dvd` now exist.

### 5. Load sample data

Import [db/demo-data.sql](db/demo-data.sql) into your local `projetdvd_demo` database (e.g. using phpMyAdmin or MySQL Workbench). It contains three fictional demonstration accounts and 20 sample films, with the local artwork already linked.

The script only inserts data when both target tables are empty. Do not import personal or production data into this demonstration database.

### 6. Sign in

Use one of these **local, fictional demonstration accounts**:

| Email           | Password  | Role             |
|-----------------|-----------|------------------|
| admin@demo.test | Demo2026! | ADMIN            |
| alex@demo.test  | Demo2026! | SUPERUTILISATEUR |
| emma@demo.test  | Demo2026! | UTILISATEUR      |

The shared password is intended only for a local demo with fictional data. Do not reuse it in a public or production deployment.

## Testing

The following scenarios were manually verified on the local application:

- Authentication and logout.
- DVD creation, viewing, modification and deletion.
- Search, sorting and pagination.
- Borrowing and returning a DVD.
- User-specific DVD collections.
- Gallery/list switching and responsive mobile layouts.

## Skills Demonstrated

Java web development · MVC · Object-oriented programming · Relational database design · JPA/Hibernate · Server-side rendering · Authentication and access control · CRUD · Responsive frontend development · Git and Maven · Local application deployment

## Project Status

Academic project modernized as a web development portfolio showcase. The application is currently tested locally. A hosted public demo is a future enhancement.

The included cover images are original demonstration illustrations, not official movie posters. The sample film catalog and accounts are provided for educational demonstration.

**Repository:** [github.com/0Saeyeon/ProjetDVD](https://github.com/0Saeyeon/ProjetDVD)
