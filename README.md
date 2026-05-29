# 🚌 Bus Management & Tracking System

A full-stack web application for managing school/college bus routes, tracking attendance, and keeping students, drivers, and admins in sync.

## 🛠️ Tech Stack

**Backend:**
- Java 21
- Spring Boot 4.0
- Spring Security + JWT Authentication
- Spring Data JPA / Hibernate
- MySQL

**Frontend (Coming Soon):**
- React 18
- Tailwind CSS
- Axios

## 👥 User Roles

| Role | Features |
|------|----------|
| 🎓 Student | Register/Login, View bus route & timing, Mark attendance, Get notifications |
| 🚘 Driver | Login, View assigned route, Update delay/traffic status |
| 🛠️ Admin | Full dashboard, Manage buses & routes, Push notifications |

## ✨ Features

- ✅ JWT based Authentication & Authorization
- ✅ Role-based access control (Student, Driver, Admin)
- ✅ Bus route & stop management
- ✅ Seat availability tracking
- ✅ "Not coming today" attendance button
- ✅ Driver can update traffic/delay status
- ✅ Holiday notifications by admin
- ✅ Admin dashboard

## 📁 Project Structure

```
src/main/java/com/busapp/busmanagement/
├── entity/
│   ├── User.java
│   ├── Bus.java
│   ├── Route.java
│   ├── Attendance.java
│   ├── Notification.java
│   └── DelayAlert.java
├── repository/
│   ├── UserRepository.java
│   ├── BusRepository.java
│   ├── RouteRepository.java
│   ├── AttendanceRepository.java
│   ├── NotificationRepository.java
│   └── DelayAlertRepository.java
├── service/
│   └── AuthService.java
├── controller/
│   └── AuthController.java
├── security/
│   ├── JwtUtil.java
│   └── SecurityConfig.java
└── dto/
    ├── RegisterRequest.java
    ├── LoginRequest.java
    └── AuthResponse.java
```

## 🚀 Getting Started

### Prerequisites
- Java 21
- Maven
- MySQL / XAMPP

### Setup

1. Clone the repository
```bash
git clone https://github.com/RahulUniyal/bus-management-system.git
```

2. Database setup
```sql
CREATE DATABASE bus_management_db;
```

3. Configure `application.properties`
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bus_management_db
spring.datasource.username=root
spring.datasource.password=
```

4. Run the application
```bash
mvn spring-boot:run
```

5. API will be available at
```
http://localhost:8080
```

## 🔐 API Endpoints

| Method | Endpoint | Description | Access |
|--------|----------|-------------|--------|
| POST | /api/auth/register | Register new user | Public |
| POST | /api/auth/login | Login & get JWT token | Public |
| GET | /api/buses | Get all buses | Student, Driver, Admin |
| GET | /api/buses/{id}/route | Get bus route | Student, Driver |
| POST | /api/attendance/absent | Mark absent for today | Student |
| PUT | /api/buses/{id}/delay | Update delay status | Driver |
| POST | /api/notifications/holiday | Send holiday notification | Admin |
| GET | /api/admin/dashboard | Admin dashboard | Admin |

## 👨‍💻 Developer

**Rahul Uniyal**
- GitHub: [@RahulUniyal](https://github.com/RahulUniyal)

## 📝 License

This project is open source and available under the [MIT License](LICENSE).
