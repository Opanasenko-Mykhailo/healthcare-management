# Healthcare Management System

## Description

The **Healthcare Management System** is a Spring Boot application for managing patient records, appointments, and medications. It provides RESTful APIs to allow medical staff to:

* Manage patients (create, read, update, delete)
* Schedule and track appointments with business rules to prevent overlapping appointments
* Manage medications for patients
* Search patients by name, list upcoming appointments, and list medications for a patient
* Integrate with Google Maps API to get directions to clinics

Technologies used:

* Spring Boot 3
* Spring Web, Spring Data JPA, Hibernate
* MySQL Database
* Lombok
* WebClient (for Google Maps API)
* JUnit 5, Mockito for testing

---

## Setup Instructions

### 1. Prerequisites

* Java 17+
* Maven or Gradle
* MySQL running locally

### 2. Database Configuration

Create a MySQL database named `healthcare_db`:

```sql
CREATE DATABASE healthcare_db;
```

Update **application.properties**:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/healthcare_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=password
spring.jpa.hibernate.ddl-auto=update
google.maps.api.key=YOUR_GOOGLE_MAPS_API_KEY
```

### 3. Run the Application

Using Maven:

```bash
mvn clean spring-boot:run
```

Or using Gradle:

```bash
./gradlew bootRun
```

### 4. Run Tests

Unit and integration tests with coverage:

```bash
# Maven
mvn test
# Gradle
./gradlew test jacocoTestReport
```

---

## REST Endpoints

### 1. Patients

| Method | Endpoint                         | Description             | Request Body | Response                    |
| ------ | -------------------------------- | ----------------------- | ------------ | --------------------------- |
| POST   | `/api/patients`                  | Create a new patient    | JSON Patient | `201 Created`               |
| GET    | `/api/patients/{id}`             | Get patient by ID       | -            | `200 OK` or `404 Not Found` |
| GET    | `/api/patients`                  | List all patients       | -            | `200 OK`                    |
| PUT    | `/api/patients/{id}`             | Update patient          | JSON Patient | `200 OK`                    |
| DELETE | `/api/patients/{id}`             | Delete patient          | -            | `204 No Content`            |
| GET    | `/api/patients/search?name=John` | Search patients by name | -            | `200 OK`                    |

**Example Request:**

```http
POST /api/patients
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Doe",
  "dateOfBirth": "1990-01-01",
  "contactInfo": "123456789"
}
```

### 2. Appointments

| Method | Endpoint                     | Description                | Request Body     | Response         |
| ------ | ---------------------------- | -------------------------- | ---------------- | ---------------- |
| POST   | `/api/appointments`          | Create an appointment      | JSON Appointment | `201 Created`    |
| GET    | `/api/appointments/{id}`     | Get appointment by ID      | -                | `200 OK`         |
| GET    | `/api/appointments`          | List all appointments      | -                | `200 OK`         |
| GET    | `/api/appointments/upcoming` | List upcoming appointments | -                | `200 OK`         |
| PUT    | `/api/appointments/{id}`     | Update appointment         | JSON Appointment | `200 OK`         |
| DELETE | `/api/appointments/{id}`     | Delete appointment         | -                | `204 No Content` |

**Example Request:**

```http
POST /api/appointments
Content-Type: application/json

{
  "patient": { "id": 1 },
  "doctorName": "Dr. Smith",
  "appointmentDate": "2025-09-01T10:00:00",
  "notes": "Regular checkup"
}
```

### 3. Medications

| Method | Endpoint                               | Description                     | Request Body    | Response         |
| ------ | -------------------------------------- | ------------------------------- | --------------- | ---------------- |
| POST   | `/api/medications`                     | Create medication for a patient | JSON Medication | `201 Created`    |
| GET    | `/api/medications/{id}`                | Get medication by ID            | -               | `200 OK`         |
| GET    | `/api/medications/patient/{patientId}` | List medications for a patient  | -               | `200 OK`         |
| PUT    | `/api/medications/{id}`                | Update medication               | JSON Medication | `200 OK`         |
| DELETE | `/api/medications/{id}`                | Delete medication               | -               | `204 No Content` |

**Example Request:**

```http
POST /api/medications
Content-Type: application/json

{
  "patient": { "id": 1 },
  "name": "Aspirin",
  "dosage": "100mg",
  "startDate": "2025-08-28",
  "endDate": "2025-09-05"
}
```

### 4. Google Maps Directions

| Method | Endpoint                      | Description                                      | Query Params                       | Response        |
| ------ | ----------------------------- | ------------------------------------------------ | ---------------------------------- | --------------- |
| GET    | `/api/maps/directions`        | Get directions from origin to destination        | `origin`, `destination`            | `200 OK` (JSON) |
| GET    | `/api/maps/patient-to-clinic` | Get directions from patient's location to clinic | `patientLocation`, `clinicAddress` | `200 OK` (JSON) |

**Example Request:**

```http
GET /api/maps/patient-to-clinic?patientLocation=123+Main+St&clinicAddress=456+Health+Ave
```

---

## Feedback on Using AI for Development

| Aspect                 | Notes                                                                                                                            |
| ---------------------- | -------------------------------------------------------------------------------------------------------------------------------- |
| Ease of Use            | Generating boilerplate code, REST endpoints, and test classes was fast and intuitive.                                            |
| Time Spent             | Reduced setup and implementation time significantly.                                                                             |
| Readiness of Code      | Most of the generated code is ready to run with minimal adjustments.                                                             |
| Challenges             | Some minor adjustments needed for project-specific configurations, validation rules, and external API integration.               |
| Useful Prompts Learned | Asking for **full Gradle/Maven configs**, **unit and integration tests**, and **example requests/responses** was very effective. |

This README provides a **complete guide** for setup, running, testing, and using the Healthcare Management System APIs.
