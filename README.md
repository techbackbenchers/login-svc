# Login functionality with database-backed authentication using Spring Boot, Spring Security, and Thymeleaf

A Spring Boot web application for account registration and session-based login. It uses Spring boot, MVC and Thymeleaf for the UI, Spring Security for authentication using PostgreSQL with Spring Data JPA to manage user credentials.

## Features

- Register an account with a full name, email address, and password.
- Authenticate with the registered email address and password.
- Store passwords using BCrypt hashing in database.
- Assign newly registered accounts the `USER` role.
- View a protected dashboard with the signed-in user's name and role.
- Log out through Spring Security.

The dashboard currently presents UI sections for statistics, activities, and navigation that do not yet have backing controllers or data.

## Requirements

- JDK 25
- PostgreSQL

The repository includes the Gradle wrapper, so a separate Gradle installation is not required.

## Configuration

The application listens on port `9090` and expects PostgreSQL connection settings. Configure these environment variables before starting it:

| Variable | Description | Example |
| --- | --- | --- |
| `DB_URL` | JDBC URL for the PostgreSQL database | `jdbc:postgresql://localhost:5432/login_db` |
| `DB_USERNAME` | Database username | `postgres` |
| `DB_PASSWORD` | Database password | |

For example, in PowerShell:

```powershell
$env:DB_URL = "jdbc:postgresql://localhost:5432/login_db"
$env:DB_USERNAME = "postgres"
$env:DB_PASSWORD = "your-local-password"
```

Create the `login_db` database in PostgreSQL before starting the application. Hibernate is configured to update the schema automatically (`ddl-auto: update`); this project does not currently use a database migration tool.

## Run

From the repository root:

```powershell
.\gradlew.bat bootRun
```

Open [http://localhost:9090/login](http://localhost:9090/login) to sign in or follow the registration link to create an account.

## Main routes

| Method | Path | Behavior |
| --- | --- | --- |
| `GET` | `/login` | Show the login page |
| `POST` | `/login` | Authenticate through Spring Security |
| `GET` | `/register` | Show the registration form |
| `POST` | `/register` | Create an account; duplicate usernames are reported on the login page |
| `GET` | `/dashboard` | Show the authenticated user's dashboard |
| `POST` | `/logout` | Log out and redirect to `/login` |

The login username is the email address entered during registration. The registration form includes a terms checkbox, but the server currently does not process or persist terms acceptance.

## Tests

Run the test suite with:

```powershell
.\gradlew.bat test
```

The current test suite contains a Spring application context-load test.

### Reference Documentation
For further reference, please consider the following sections:

* [Official Gradle documentation](https://docs.gradle.org)
* [Spring Boot Gradle Plugin Reference Guide](https://docs.spring.io/spring-boot/4.2.1/gradle-plugin)
* [Create an OCI image](https://docs.spring.io/spring-boot/4.2.1/gradle-plugin/packaging-oci-image.html)
* [Thymeleaf](https://docs.spring.io/spring-boot/4.2.1/reference/web/servlet.html#web.servlet.spring-mvc.template-engines)
* [Spring Security](https://docs.spring.io/spring-boot/4.2.1/reference/web/spring-security.html)

### Guides
The following guides illustrate how to use some features concretely:

* [Handling Form Submission](https://spring.io/guides/gs/handling-form-submission/)
* [Securing a Web Application](https://spring.io/guides/gs/securing-web/)
* [Spring Boot and OAuth2](https://spring.io/guides/tutorials/spring-boot-oauth2/)
* [Authenticating a User with LDAP](https://spring.io/guides/gs/authenticating-ldap/)

### Additional Links
These additional references should also help you:

* [Gradle Build Scans – insights for your project's build](https://scans.gradle.com#gradle)
