# ⚡ EduTrack — Student Course Registration System
> Java Spring Boot + MySQL JDBC + Vanilla HTML/CSS/JS

---

## 📁 Project Structure

```
student-reg-system/
├── backend/                         ← Spring Boot Maven project
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/studentreg/
│       │   ├── StudentRegistrationApplication.java
│       │   ├── config/CorsConfig.java
│       │   ├── model/               (Student, Course, Registration, ApiResponse)
│       │   ├── exception/           (handlers + custom exceptions)
│       │   ├── dao/                 (StudentDAO, CourseDAO, RegistrationDAO)
│       │   ├── service/             (StudentService, CourseService, RegistrationService)
│       │   └── controller/          (StudentController, CourseController, RegistrationController)
│       └── resources/
│           ├── application.properties
│           └── schema.sql
└── frontend/
    └── index.html                   ← Single-page app (open in browser)
```

---

## ✅ Prerequisites

| Tool | Version | Download |
|------|---------|----------|
| Java JDK | 17+ | https://adoptium.net |
| Maven | 3.8+ | https://maven.apache.org |
| MySQL | 8.0+ | https://dev.mysql.com/downloads |
| A browser | Any modern | — |

---

## 🚀 Step-by-Step: How to Run

### STEP 1 — Set up the Database

Open MySQL Workbench or terminal and run:

```sql
-- Option A: via terminal
mysql -u root -p < backend/src/main/resources/schema.sql

-- Option B: paste schema.sql into MySQL Workbench and click ▶ Run
```

This creates the database `student_reg_db` and inserts 4 sample students,
4 courses, and 4 registrations automatically.

---

### STEP 2 — Configure Database Password

Edit `backend/src/main/resources/application.properties`:

```properties
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD   ← change this
```

---

### STEP 3 — Run the Backend

```bash
cd backend
mvn clean spring-boot:run
```

Wait for this line:
```
✅  Student Registration API started → http://localhost:8080/api
```

To verify, open: http://localhost:8080/api/students

---

### STEP 4 — Open the Frontend

Simply open `frontend/index.html` in any browser:
- Double-click the file, OR
- Use VS Code + Live Server extension (right-click → Open with Live Server)

The app auto-connects to `http://localhost:8080/api`.

---

## 🌐 REST API Reference

### Students  `/api/students`
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST   | `/api/students` | Add new student |
| GET    | `/api/students` | Get all students |
| GET    | `/api/students/{id}` | Get student by ID |
| PUT    | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |

### Courses  `/api/courses`
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST   | `/api/courses` | Add new course |
| GET    | `/api/courses` | Get all courses |
| GET    | `/api/courses/{id}` | Get course by ID |
| PUT    | `/api/courses/{id}` | Update course |
| DELETE | `/api/courses/{id}` | Delete course |

### Registrations  `/api/registrations`
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST   | `/api/registrations` | Register student for course |
| GET    | `/api/registrations` | All registrations |
| GET    | `/api/registrations/student/{id}` | Courses for a student |
| DELETE | `/api/registrations/{id}` | Remove registration |

---

## 📦 Sample Request Bodies

**Add Student:**
```json
{ "name": "Alice Johnson", "email": "alice@example.com", "department": "Computer Science" }
```

**Add Course:**
```json
{ "courseName": "Java Full Stack", "trainerName": "Mr. Rajan" }
```

**Register:**
```json
{ "studentId": 1, "courseId": 2 }
```

---

## ⚙️ Business Rules Enforced

- ✅ A student can register for multiple courses
- ✅ A course can have multiple students  
- ✅ Duplicate registration (same student + same course) is blocked with HTTP 409
- ✅ Duplicate email on student creation is blocked
- ✅ Deleting a student/course cascades to remove their registrations
- ✅ All inputs validated with proper error messages

---

## 🛠 Troubleshooting

| Problem | Fix |
|---------|-----|
| `Access denied for user 'root'` | Update password in `application.properties` |
| `Unknown database student_reg_db` | Run `schema.sql` first |
| `Port 8080 already in use` | Change `server.port=8081` in properties |
| Frontend shows "Cannot reach API" | Make sure backend is running |
| CORS error in browser | Backend's `CorsConfig.java` allows all origins — check backend is running |
