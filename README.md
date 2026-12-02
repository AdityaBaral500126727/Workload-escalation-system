# Workload Escalation System

A Spring Boot and MongoDB-based backend application designed to track employee workloads, identify consecutive overloading, and manage escalations through manager actions.

## Overview

The Workload Escalation System helps monitor employee workload against their defined capacity. It records daily workload assignments and automatically creates an escalation when an employee remains overloaded for **three consecutive days**.

Managers can review escalations, take corrective actions, and maintain an audit trail of decisions until the escalation is resolved.

## Key Features

- **Employee Management:** Create, retrieve, list, and delete employee records.
- **Workload Tracking:** Assign and retrieve daily workloads for employees.
- **Automatic Escalation:** Generate an escalation after three consecutive overloaded days.
- **Workload Normalization:** Automatically resolve an escalation when an employee's assigned workload returns below their capacity.
- **Manager Actions:** Allow managers to reduce workload scope or resolve escalations.
- **Audit Trail:** Record manager actions, comments, dates, and associated escalation details.
- **Dashboard Summary:** Retrieve employee and escalation statistics for dashboard reporting.

## Technology Stack

- **Backend:** Java, Spring Boot
- **Database:** MongoDB
- **API Testing:** Postman
- **Build Tool:** Maven

## How It Works

1. **Employee Creation:** Employee details, including name, email, manager ID, and capacity hours, are stored in MongoDB.
2. **Workload Assignment:** Daily assigned hours are recorded against an employee.
3. **Overload Detection:** The system tracks consecutive days when assigned hours exceed employee capacity.
4. **Escalation Creation:** An escalation is generated when the employee remains overloaded for three consecutive days. Its initial status is `OPEN`.
5. **Manager Intervention:** A manager can take actions such as `REDUCE_SCOPE` or `RESOLVE_ESCALATION`.
6. **Status Tracking:** Manager actions update the escalation status to `IN_PROGRESS` or `RESOLVED`, with each action recorded for audit purposes.
7. **Automatic Resolution:** A normal workload day, where assigned hours are below capacity, can also trigger workload normalization and escalation resolution.

## Escalation Lifecycle

```text
Daily Workload Assignment
          |
          v
Compare Assigned Hours
   Against Capacity Hours
          |
     Overloaded?
       /     \
     No       Yes
     |         |
     v         v
  Normal    Track Consecutive
  Workload  Overloaded Days
                |
                v
       Three Consecutive Days?
                |
               Yes
                |
                v
        Create Escalation
          Status: OPEN
                |
                v
        Manager Intervention
           /          \
          /            \
   REDUCE_SCOPE    RESOLVE_ESCALATION
        |                 |
        v                 v
   IN_PROGRESS         RESOLVED
        |
        v
   Further Manager
       Action
```

## API Endpoints

The following endpoints were tested using Postman.

### 1. Employee Management

| Method | Endpoint | Description |
|---|---|---|
| POST | `/employees` | Create an employee |
| GET | `/employees` | Retrieve all employees |
| GET | `/employees/{id}` | Retrieve an employee by ID |
| DELETE | `/employees/{id}` | Delete an employee by ID |

### 2. Workload Management

| Method | Endpoint | Description |
|---|---|---|
| POST | `/workloads` | Assign daily workload to an employee |
| GET | `/workloads` | Retrieve workload records |

### 3. Escalation Management

| Method | Endpoint | Description |
|---|---|---|
| POST | `/escalation-actions` | Record a manager action on an escalation |
| GET | `/escalation-actions/{escalationId}` | Retrieve escalation action history |

### 4. Dashboard

| Method | Endpoint | Description |
|---|---|---|
| GET | `/dashboard/summary` | Retrieve employee and escalation statistics |

## Sample API Requests

### Create Employee

`POST /employees`

```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "managerId": "MGR001",
  "capacityHours": 8
}
```

### Assign Workload

`POST /workloads`

```json
{
  "assignedHours": 10,
  "date": "2026-06-01",
  "employeeId": "<employeeId>"
}
```

### Record Manager Action

`POST /escalation-actions`

```json
{
  "actionDate": "2026-06-04",
  "actionType": "REDUCE_SCOPE",
  "comment": "Workload scope reduced",
  "employeeId": "<employeeId>",
  "escalationId": "<escalationId>",
  "managerId": "MGR001"
}
```

## Escalation Statuses

| Status | Meaning |
|---|---|
| `OPEN` | Escalation automatically created after three consecutive overloaded days |
| `IN_PROGRESS` | Manager has initiated corrective action |
| `RESOLVED` | Escalation has been resolved |

## Dashboard Summary

The dashboard endpoint returns statistics including:

```json
{
  "openEscalations": 1,
  "resolvedEscalations": 5,
  "totalEmployees": 2
}
```

## Database Collections

The Postman testing document demonstrates the following MongoDB collections:

- `employee` – Stores employee information and capacity hours.
- `workload` – Stores daily workload assignments.
- `escalation` – Stores generated escalations and their current status.
- `escalation_action` – Maintains manager actions and audit records.

## Running the Project

### Prerequisites

- Java Development Kit (JDK)
- Maven
- MongoDB
- Git

### Steps

1. Clone the repository:

```bash
git clone <repository-url>
```

2. Navigate into the project directory:

```bash
cd Workload-escalation-system
```

3. Configure your MongoDB connection in `application.properties`.

4. Build the application:

```bash
mvn clean install
```

5. Start the Spring Boot application:

```bash
mvn spring-boot:run
```

6. Access the API locally:

```text
http://localhost:8080
```

Use Postman to test the endpoints listed above.

## Testing

API functionality was tested using Postman, with corresponding MongoDB records inspected to verify:

- Employee creation, retrieval, and deletion.
- Daily workload assignment.
- Escalation generation after three consecutive overloaded days.
- Escalation resolution after workload normalization.
- Manager actions and escalation status transitions.
- Audit history retrieval.
- Dashboard summary statistics.

---

**Note:** This README documents the API behavior demonstrated in the Postman testing document. Update the setup instructions and repository URL to match the final project configuration.
