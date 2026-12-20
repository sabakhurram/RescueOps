# RescueOps – Emergency Response Management System

RescueOps is a Java-based desktop application designed to manage emergency incidents and coordinate response teams. It provides a centralized interface for reporting emergencies, assigning suitable response teams, and tracking incident progress.

The application uses Java Swing for its graphical user interface and file handling for local data storage.

## Project Overview

RescueOps provides three separate dashboards based on user roles:

### 1. User Dashboard
- Register and log in to an account.
- Report emergency incidents.
- Select incident type and priority.
- Provide incident location and description.
- View previously reported incidents.
- Track incident status and assigned response team.

### 2. Management Dashboard
- View all reported incidents.
- View available response teams.
- Assign suitable teams to incidents.
- Validate team and incident compatibility.
- Update incident statuses.
- Monitor emergency response progress.

### 3. Response Team Dashboard
- Log in using a team account.
- View incidents assigned to the team.
- Access incident details and priority.
- Update incident progress.
- Mark incidents as resolved.

## Emergency Categories

The system supports three types of emergency response teams:

| Team | Responsibility |
|---|---|
| Medical Team | Handles medical emergencies |
| Firefighting Team | Handles fire-related emergencies |
| Traffic Team | Handles traffic-related emergencies |

The system validates team compatibility before allowing an assignment.

## Incident Statuses

RescueOps uses three main incident statuses:

- **Reported:** The incident has been registered.
- **In Progress:** A response team has been assigned and is handling the incident.
- **Resolved:** The incident has been resolved.

## Technologies Used

- **Java** – Core programming language.
- **Java Swing** – Graphical user interface.
- **Java AWT** – GUI layouts and components.
- **ArrayList** – Dynamic storage of users, incidents, and teams.
- **File Handling** – Local data persistence.
- **Exception Handling** – Managing errors and invalid inputs.
- **Git and GitHub** – Version control and source code hosting.
- **Visual Studio Code** – Development environment.

## Object-Oriented Programming Concepts

This project demonstrates the following OOP concepts:

- **Encapsulation:** Private attributes and public getter/setter methods.
- **Inheritance:** MedicalTeam, FirefighterTeam, and TrafficTeam inherit from ResponseTeam.
- **Polymorphism:** Method overriding through the `respondToIncident()` method.
- **Abstraction:** Common team properties and behaviors are organized in the parent class.
- **Method Overloading:** Multiple constructors and methods with different parameter lists.
- **Classes and Objects:** Representing users, incidents, and response teams.

Additional programming concepts include ArrayLists, file handling, exception handling, and GUI event handling.

## Project Structure

```text
RescueOps/
│
├── src/
│   ├── Main.java
│   ├── User.java
│   ├── Incident.java
│   ├── ResponseTeam.java
│   ├── AuthManager.java
│   ├── RescueOpsManager.java
│   ├── LoginFrame.java
│   ├── UserDashboardFrame.java
│   ├── ManagementDashboardFrame.java
│   └── TeamDashboardFrame.java
│
├── data/
│   ├── incidents.txt
│   ├── teams.txt
│   └── users.txt
│
├── .gitignore
└── README.md
```

## Data Storage

RescueOps uses text files to maintain application data:

| File | Description |
|---|---|
| `incidents.txt` | Stores emergency incident records |
| `teams.txt` | Stores response team information |
| `users.txt` | Stores user accounts and password hashes |

The application loads saved records when it starts and saves changes locally.

**Note:** The current version uses local file storage. Data is maintained separately on each computer and is not automatically synchronized between devices.

## Getting Started

### Prerequisites

- Java Development Kit (JDK) installed.
- Visual Studio Code or another Java-compatible IDE.
- Git (optional, for cloning the repository).

### Installation

**1. Clone the repository**

```bash
git clone https://github.com/sabakhurram/RescueOps
```

**2. Navigate to the project directory**

```bash
cd RescueOps
```

**3. Compile the Java files**

```bash
javac -d out src/*.java
```

**4. Run the application**

```bash
java -cp out Main
```

The RescueOps login window will open.

## Default Management Account

The application initializes a default management account.

| Field | Value |
|---|---|
| Email | admin@rescueops.local |
| Password | Admin@12345 |
| Role | Management |

Response team accounts are also initialized by the application using their team IDs.

**Security note:** These are demonstration credentials for the project. Change or remove default credentials before using the application in a real environment.

## System Workflow

1. A user registers or logs in.
2. The user reports an emergency.
3. The incident is stored with a unique ID.
4. Management reviews the reported incident.
5. Management assigns a compatible response team.
6. The assigned team views the incident in its dashboard.
7. The response team updates the incident status.
8. The user tracks the updated incident status.

## Current Limitations

- Uses local text-file storage instead of a centralized database.
- Does not support automatic synchronization between multiple computers.
- Dashboard information requires manual refreshing.
- Does not include real-time notifications.
- Does not provide GPS-based location tracking.
- Does not support automatic team dispatch.

## Future Improvements

Possible future enhancements include:

- Integration with MySQL or PostgreSQL.
- Centralized data storage and multi-device access.
- Real-time incident updates and notifications.
- GPS-based emergency location tracking.
- Response team availability management.
- Incident analytics and reporting.
- Mobile application support.

## Learning Outcomes

Through this project, practical experience was gained in:

- Java application development.
- Object-Oriented Programming.
- Inheritance and polymorphism.
- Java Swing GUI development.
- File handling and data persistence.
- Authentication and password hashing.
- Managing application data using ArrayLists.
- Building a multi-role desktop application.

## Conclusion

RescueOps demonstrates the practical use of Java and Object-Oriented Programming in developing an emergency response management application. It provides a structured approach to emergency reporting, response team assignment, and incident tracking through role-based dashboards.

The project establishes a foundation for a more advanced emergency management system with future possibilities for database integration, real-time communication, and multi-device accessibility.