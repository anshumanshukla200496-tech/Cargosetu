
# CargoSetu 🚚

**Connecting Cargo Owners with Transporters — Simplifying Goods Transportation.**

CargoSetu is a cargo booking and transportation platform currently under development. It aims to connect farmers, merchants, businesses, and other cargo owners with transporters who can move their goods from one location to another.

The goal is to make goods transportation more accessible, transparent, and convenient through a digital platform.

## Problem Statement

Finding reliable and affordable transportation for agricultural goods, raw materials, and commercial cargo can be challenging. Cargo owners may struggle to find available transporters, compare prices, and coordinate deliveries efficiently.

## Proposed Solution

CargoSetu aims to provide a digital platform where:

- Cargo owners can find and book suitable transportation.
- Transporters can discover available delivery opportunities.
- Users can manage bookings and track transportation requests.
- Pricing and booking information can be communicated transparently.

The platform is being developed with a focus on simplicity, accessibility, and scalability.

## Technology Stack

### Backend
- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- Maven
- PostgreSQL

### Frontend
- React
- Vite
- Bootstrap

### Development Tools
- IntelliJ IDEA
- Visual Studio Code
- Git and GitHub
- DBeaver

> Note: The technology stack represents the planned and currently used development tools. Integration and implementation are ongoing.

## Development Status

CargoSetu is currently under active development.

### Completed
- Spring Boot backend project setup.
- PostgreSQL database configuration.
- Initial User entity and repository.
- Basic service layer structure.
- GitHub repository setup and version control.

### In Progress
- User registration and authentication.
- Backend REST API development.
- Frontend development and backend integration.

### Planned
- Cargo booking management.
- Transporter onboarding and management.
- Booking status tracking.
- Secure authentication and authorization.
- Cloud deployment using AWS.


## Project Structure

```text
CargoSetu/
│
├── Backend/
│   └── cargosetu/
│       ├── src/
│       │   ├── main/
│       │   │   ├── java/com/cargosetu/
│       │   │   │   ├── config/
│       │   │   │   ├── controller/
│       │   │   │   ├── dto/
│       │   │   │   ├── entity/
│       │   │   │   ├── enums/
│       │   │   │   ├── exception/
│       │   │   │   ├── repository/
│       │   │   │   ├── security/
│       │   │   │   └── service/
│       │   │   └── resources/
│       │   └── test/
│       └── pom.xml
│
└── README.md
```

> The frontend directory will be added when frontend development begins.


## Getting Started

Follow these steps to run the CargoSetu backend locally.

### Prerequisites

Make sure you have installed:

- Java 21
- Maven
- PostgreSQL
- IntelliJ IDEA (recommended)

### Installation

1. Clone the repository:

```bash
git clone https://github.com/anshumanshukla200496-tech/Cargosetu.git
```

2. Navigate to the backend project:

```bash
cd Cargosetu/Backend/cargosetu
```

3. Create a PostgreSQL database named `cargosetu`.

4. Configure your database credentials in `application.properties` using environment variables:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/cargosetu
spring.datasource.username=postgres
spring.datasource.password=${DB_PASSWORD}
```

5. Set the `DB_PASSWORD` environment variable with your PostgreSQL password.

6. Run the application:

```bash
mvn spring-boot:run
```

The backend will start locally on port `8080` by default.


