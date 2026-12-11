# NeuroFleetX – Smart Fleet Management System

NeuroFleetX is a full-stack fleet management application developed during the **Infosys Springboard Virtual Internship 6.0 (November 2025 – February 2026)**.

The application helps manage fleet operations through role-based access, vehicle booking, fleet monitoring, and intelligent recommendations.

## 🚀 Features

- **User Authentication:** Secure registration and login.
- **Role-Based Access:** Separate access for Admin, Fleet Manager, Driver, and Customer.
- **Vehicle Booking:** Manage and track vehicle bookings.
- **Fleet Management:** Monitor and manage fleet operations.
- **AI-Based Recommendations:** Provide intelligent recommendations to support fleet management decisions.
- **Map Integration:** Interactive maps using Leaflet.
- **Route Support:** Route information using OSRM and location search using Nominatim.

## 🛠️ Tech Stack

### Backend
- Java
- Spring Boot
- Spring Web / REST APIs
- MySQL
- Maven

### Frontend
- React
- JavaScript
- HTML
- CSS

### Mapping and External Services
- Leaflet
- OSRM
- Nominatim

## 🏗️ Architecture

The application follows a client-server architecture.

- **Frontend:** React-based user interface.
- **Backend:** Spring Boot application handling business logic, authentication, APIs, and application operations.
- **Database:** MySQL for persistent data storage.
- **External Services:** OSRM and Nominatim for route and location-related functionality.

## 👥 User Roles

| Role | Responsibilities |
|---|---|
| Admin | Manage application operations and users |
| Fleet Manager | Manage fleet-related activities |
| Driver | Access assigned driving-related operations |
| Customer | Access vehicle booking functionality |

## ⚙️ Getting Started

### Prerequisites

- Java JDK
- Maven
- Node.js and npm
- MySQL

### 1. Clone the repository

```bash
git clone https://github.com/pranathiK25/Neurofleetx_Infosys_springboard.git
cd Neurofleetx_Infosys_springboard
```

### 2. Configure the database

Create a MySQL database and configure the database URL, username, and password in the Spring Boot application's `application.properties` file.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/neurofleetx_db
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

### 3. Run the backend

Navigate to the backend directory containing `pom.xml` and run:

```bash
mvn spring-boot:run
```

### 4. Run the frontend

Navigate to the frontend directory containing `package.json` and run:

```bash
npm install
npm run dev
```

## 📌 Project Information

- **Project:** NeuroFleetX – Smart Fleet Management System
- **Program:** Infosys Springboard Virtual Internship 6.0
- **Duration:** November 2025 – February 2026
- **Repository:** [GitHub – NeuroFleetX](https://github.com/pranathiK25/Neurofleetx_Infosys_springboard)

## 🔮 Future Enhancements

- Improve backend validation and exception handling.
- Enhance API security and authentication.
- Improve fleet analytics and reporting.
- Expand AI-powered recommendation capabilities.
- Add comprehensive backend and integration tests.

- ## 🤝 Contributors

Contributions are welcome! We appreciate everyone who takes the time to improve NeuroFleetX.

If you'd like to contribute:

1. Fork this repository.
2. Create a new branch for your changes.
3. Make your changes and test them.
4. Commit your changes with a meaningful commit message.
5. Push your branch to your fork.
6. Open a Pull Request describing your changes.

### Contribution Guidelines
- Follow the existing project structure and coding conventions.
- Write clean, readable, and maintainable code.
- Test your changes before submitting a Pull Request.
- Provide a clear description of the changes made.
- Avoid submitting unrelated changes.

We welcome contributions from developers of all experience levels. Happy coding! 🚀

## 👩‍💻 Author

**Pranathi Sai Kalavagunta**

- GitHub: [pranathiK25](https://github.com/pranathiK25)
- Certificate: <img width="988" height="692" alt="image" src="https://github.com/user-attachments/assets/7531840e-410f-45ba-abb3-1b9b3cde3e41" />


---

*Developed as part of the Infosys Springboard Virtual Internship 6.0.*
