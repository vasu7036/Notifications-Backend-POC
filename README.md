# Notifications POC — Spring Boot REST API

## Stack
- Java 17, Spring Boot 3.2
- Spring Data JPA + H2 (in-memory, swap with MySQL/PostgreSQL for prod)
- Lombok, Bean Validation

## Run

```bash
./mvnw spring-boot:run
```

Server starts on `http://localhost:8080`  
H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:notificationsdb`)

---

## Notification Types

| Enum Value | Description |
|---|---|
| `TASK_ASSIGNED` | Lead assigned a task to a user |
| `TASK_COMPLETED` | A task was marked complete |
| `DUE_DATE_REMINDER` | Task is due soon / overdue |
| `COMMENT_MENTION` | Someone mentioned the user in a comment |

---

## API Endpoints

### Create Notification
```
POST /api/v1/notifications
Content-Type: application/json

{
  "recipientUserId": 1,
  "senderUserId": 2,
  "type": "TASK_ASSIGNED",
  "title": "Arun assigned you a task",
  "description": "Build the login page"
}
```

### Get All Notifications for a User
```
GET /api/v1/notifications?userId=1
```

### Get Unread Notifications
```
GET /api/v1/notifications/unread?userId=1
```

### Get Unread Count (for badge)
```
GET /api/v1/notifications/unread/count?userId=1
```

### Filter by Type
```
GET /api/v1/notifications/filter?userId=1&type=TASK_ASSIGNED
```

### Mark Single Notification as Read
```
PATCH /api/v1/notifications/{id}/read
```

### Mark All as Read
```
PATCH /api/v1/notifications/read-all?userId=1
```

### Delete a Notification
```
DELETE /api/v1/notifications/{id}
```

### Delete All for a User
```
DELETE /api/v1/notifications?userId=1
```

---

## Response Envelope

All responses are wrapped in:

```json
{
  "success": true,
  "message": "Notifications fetched",
  "data": [ ... ]
}
```

---

## Project Structure

```
src/main/java/com/poc/notifications/
├── NotificationsApplication.java   ← entry point
├── DataSeeder.java                 ← seeds sample data on startup
├── controller/
│   ├── NotificationController.java ← REST endpoints
│   └── GlobalExceptionHandler.java ← error handling
├── service/
│   └── NotificationService.java    ← business logic
├── repository/
│   └── NotificationRepository.java ← JPA queries
├── model/
│   └── Notification.java           ← JPA entity
├── dto/
│   ├── CreateNotificationRequest.java
│   ├── NotificationResponse.java
│   └── ApiResponse.java
└── enums/
    └── NotificationType.java
```

---

## Switching to MySQL / PostgreSQL

In `application.properties`, replace:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/notificationsdb
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

And add the MySQL dependency to `pom.xml`:

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>
```
