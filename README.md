# hospital-management-system-java
A Spring Boot 3.3.5 (Java 17) console application demonstrating service-layer dependency injection, auto-generated hospital codes, ArrayList storage, Map-based listing, and lookup operations by code.

# Hospital Management System (`springboot05`)

A Spring Boot & Maven console application demonstrating OOP principles, constructor-based dependency injection (`@Service`, `CommandLineRunner`), collections (`ArrayList`, `LinkedHashMap`), and auto-generated hospital codes.

## Features
- **Spring Boot Architecture**: Configured with `spring-boot-starter` and Maven, running operations automatically on startup via `CommandLineRunner`.
- **Auto-Generated Hospital Codes**: Automatically assigns unique codes starting from `100` (`100`, `101`, `102`, ...) using a static counter.
- **In-Memory Storage**: Stores `Hospital` objects inside an `ArrayList<Hospital>`.
- **List Hospitals**: Returns a `Map<Integer, String>` mapping each hospital code to its name via `getHospitals()`.
- **Search by Code**: Retrieves full `Hospital` details for a valid code via `getHospitalDetails(int hospitalCode)`, returning `null` if not found.

## Tech Stack
- **Language:** Java 17
- **Framework:** Spring Boot 4.0.9
- **Build Tool:** Maven
- **Collections:** `ArrayList`, `LinkedHashMap`, `List`, `Map`
- **IDE:** Eclipse IDE
- ## How to Run

## Project Structure
```text
springboot05/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── hospital/
        │           ├── Hospital.java         # Entity class with auto-generated hospitalCode & toString()
        │           ├── HospitalService.java  # @Service layer for adding, listing, and searching hospitals
        │           └── HospitalFinder.java   # @SpringBootApplication entry point (CommandLineRunner)
        └── resources/
            └── application.properties
```

## How to Run

### 1. Clone the repository
```bash
git clone [https://github.com/Utkarsh-FSD/springboot05.git](https://github.com/Utkarsh-FSD/springboot05.git)
cd springboot05
