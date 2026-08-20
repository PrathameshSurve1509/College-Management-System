# 🎓 College Management System

An Android-based **College Management System** developed using **Java, XML, Firebase, and Android Studio** to simplify and organize common academic and college-related activities.

The application provides separate modules for **Students, Teachers, and Administrators**, with role-based dashboards and functionality.

---

## 📱 Overview

The College Management System is designed to provide a centralized mobile platform for managing academic information and college activities.

The application provides different functionality based on the user's role:

- 👨‍🎓 Student
- 👨‍🏫 Teacher
- 👨‍💼 Administrator

The application uses **Firebase Realtime Database** to store and retrieve application data.

---

## ✨ Features

### 👨‍🎓 Student Module

- Student Login
- Student Dashboard
- View Attendance
- View Notes
- View Notices
- View Timetable
- Access Previous Year Question Papers
- Access Academic Information

### 👨‍🏫 Teacher Module

- Teacher Login
- Teacher Dashboard
- Add Student
- Add Attendance
- Add Notes
- Add Notices
- Manage Academic Information
- Manage Student-related Information

### 👨‍💼 Administrator Module

- Admin Login
- Admin Dashboard
- Add Teacher
- Add Administrator
- Manage College-related Information
- Administrative Functions

---

## 📚 Academic Management

### 📊 Attendance Management

Teachers can manage student attendance by selecting the required subject and date and marking students as **Present** or **Absent**.

Students can access their attendance information through the Student module.

### 📝 Notes Management

Teachers can add academic notes that can be accessed by students.

### 📢 Notice Management

Teachers can add important college notices that can be accessed by students.

### 📅 Timetable

Students can view their timetable according to their academic details:

- Semester
- Division
- Day
- Lecture timings
- Subjects

### 📄 Previous Year Question Papers

Students can access previous year question papers through the application for academic preparation.

---

## 🔐 Role-Based Access

The application provides separate login options for different users.

```text
                    College Management System
                              │
             ┌────────────────┼────────────────┐
             │                │                │
          Student           Teacher           Admin
             │                │                │
           Login            Login             Login
             │                │                │
         Dashboard        Dashboard         Dashboard
             │                │                │
        View Data        Manage Data      Admin Functions
```

---

## 🔥 Firebase Integration

Firebase is used as the backend for storing and retrieving application data.

### Firebase Services Used

- **Firebase Realtime Database**
- **Firebase Authentication**
- **Firebase Storage**
- **Firebase Cloud Messaging (FCM)**

Application data is organized according to different modules and user roles.

Example database sections include:

```text
Firebase Realtime Database
│
├── admin
├── teacher
├── Students
├── Subjects
├── Attendance
├── Notice
└── UploadPDF
```

> Firebase Realtime Database rules should be configured securely before deploying the application in a production environment.

---

## 🛠️ Technologies Used

### 💻 Programming Languages

- **Java**
- **XML**

### 🔧 Development Tools

- **Android Studio**
- **Android SDK**
- **Gradle**
- **Git**
- **GitHub**

### 🔥 Backend

- **Firebase Realtime Database**
- **Firebase Authentication**
- **Firebase Storage**
- **Firebase Cloud Messaging**

### 📱 Android & UI

- **AndroidX**
- **Material Components**
- **ConstraintLayout**
- **Navigation Components**
- **CardView**
- **Activities**
- **XML Layouts**
- **Adapters**
- **Model Classes**

### 🎨 Libraries & Services

- **Lottie**
- **Glide**
- **Picasso**
- **Google Maps API**

---

## 🗂️ Project Structure

```text
College-Management-System/
│
├── app/
│   └── src/
│       └── main/
│           │
│           ├── java/
│           │   └── com/example/vesp/
│           │       │
│           │       ├── admindashboard/
│           │       ├── hamburger/
│           │       ├── studentdashboard/
│           │       └── teacherdashboard/
│           │
│           ├── res/
│           │   ├── drawable/
│           │   ├── drawable-v24/
│           │   ├── font/
│           │   ├── layout/
│           │   ├── mipmap/
│           │   ├── raw/
│           │   ├── values/
│           │   └── xml/
│           │
│           └── AndroidManifest.xml
│
├── gradle/
│   └── wrapper/
│
├── screenshots/
│   ├── admin_dashboard.jpeg
│   ├── attendance.jpeg
│   ├── home.jpeg
│   ├── navigation_drawer.jpeg
│   ├── splash.jpeg
│   ├── student_dashboard.jpeg
│   ├── teacher_dashboard.jpeg
│   └── timetable.jpeg
│
├── .gitignore
├── build.gradle
├── gradle.properties
├── gradlew
├── gradlew.bat
├── README.md
└── settings.gradle
```

---

# 📸 Application Screenshots

The following screenshots demonstrate the major screens and functionality of the application.

---

## 🏠 Home Screen

The home screen provides access to the main college information and application navigation.

<p align="center">
  <img src="screenshots/home.jpeg" alt="Home Screen" width="300">
</p>

---

## 📋 Navigation Drawer

The navigation drawer provides access to different sections of the application, including role-based login options and other college-related functionality.

<p align="center">
  <img src="screenshots/navigation_drawer.jpeg" alt="Navigation Drawer" width="300">
</p>

---

## 👨‍🎓 Student Dashboard

The Student Dashboard provides students with access to academic information and student-related functionality.

<p align="center">
  <img src="screenshots/student_dashboard.jpeg" alt="Student Dashboard" width="300">
</p>

---

## 👨‍🏫 Teacher Dashboard

The Teacher Dashboard provides functionality for managing students, attendance, notes, and notices.

<p align="center">
  <img src="screenshots/teacher_dashboard.jpeg" alt="Teacher Dashboard" width="300">
</p>

---

## 📊 Attendance Management

Teachers can select the date and mark students as **Present** or **Absent** for the selected subject.

<p align="center">
  <img src="screenshots/attendance.jpeg" alt="Attendance Management" width="300">
</p>

---

## 📅 Timetable

Students can view their timetable according to their semester, division, and day.

<p align="center">
  <img src="screenshots/timetable.jpeg" alt="Timetable" width="300">
</p>

---

## 👨‍💼 Admin Dashboard

The Admin Dashboard provides administrative functionality such as adding teachers and administrators.

<p align="center">
  <img src="screenshots/admin_dashboard.jpeg" alt="Admin Dashboard" width="300">
</p>

---

## 🚀 Application Workflow

```text
                         Splash Screen
                              │
                              ▼
                         Main Screen
                              │
                              ▼
                      Navigation / Login
                              │
             ┌────────────────┼────────────────┐
             │                │                │
             ▼                ▼                ▼
          Student           Teacher           Admin
           Login             Login             Login
             │                │                │
             ▼                ▼                ▼
          Student           Teacher           Admin
         Dashboard         Dashboard         Dashboard
             │                │                │
       ┌─────┼─────┐     ┌────┼─────┐     ┌────┼────┐
       │     │     │     │    │     │     │    │    │
       ▼     ▼     ▼     ▼    ▼     ▼     ▼    ▼    ▼
   Attendance Notes  PYQ  Student Attendance Notes Teacher Admin
       │      │      │      │      │      │      │     │
       └──────┴──────┴──────┴──────┴──────┴──────┴─────┘
                              │
                              ▼
                     Firebase Realtime DB
```

---

## ⚙️ Requirements

Before running the project, make sure the following are installed:

- Android Studio
- Android SDK
- Java Development Kit (JDK)
- Android Emulator or Android Device
- Git
- Internet connection
- Firebase project configuration

---

## 🚀 How to Run

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/PrathameshSurve1509/College-Management-System.git
```

### 2️⃣ Open the Project

Open the cloned project in **Android Studio**.

### 3️⃣ Gradle Sync

Allow Android Studio to download the required dependencies and complete the Gradle synchronization.

### 4️⃣ Firebase Configuration

Connect the application to the required Firebase project and configure the necessary Firebase services.

### 5️⃣ Configure API Keys

If Google Maps functionality is used, configure the required Google Maps API key.

### 6️⃣ Connect Android Device

Connect a physical Android device or start an Android Emulator.

### 7️⃣ Run the Application

Build and run the application from Android Studio.

---

## 🔑 Login

The application provides separate login interfaces for:

```text
Student Login
Teacher Login
Admin Login
```

The login credentials are validated against the application's Firebase data.

> **Note:** Do not store real passwords, API keys, or other sensitive credentials in the README or public source code.

---

## 🧪 Testing

The application has been tested across major application flows, including:

- User login
- Student module
- Teacher module
- Administrator module
- Attendance management
- Notes
- Notices
- Timetable
- Previous year question papers
- Firebase data retrieval
- Firebase data updates

---

## 🔒 Security Considerations

For production deployment, the following security practices should be followed:

- Configure Firebase Realtime Database rules securely.
- Restrict API keys to authorized applications.
- Avoid storing passwords directly in source code.
- Avoid committing sensitive Firebase configuration files when applicable.
- Use appropriate authentication and authorization mechanisms.
- Apply role-based access control for different users.

---

## 🚧 Future Enhancements

The project can be further enhanced with:

- 💬 Student-Teacher communication
- 📈 Advanced attendance analytics
- 🔔 Improved push notifications
- 📝 Assignment submission
- 🧾 Examination and result management
- 📚 Digital library integration
- 🔐 Improved role-based security
- ☁️ Cloud-based document management
- 📊 Academic performance analytics

---

## 🎯 Learning Outcomes

This project provided practical experience in:

- Android application development
- Java programming
- XML UI development
- Firebase integration
- Firebase Realtime Database
- CRUD operations
- Role-based application modules
- Android Activities and Navigation
- XML layouts
- Adapters and Model Classes
- API integration
- Git and GitHub
- Mobile application development

---

## 📌 Project Highlights

| Category | Details |
|---|---|
| 📱 Platform | Android |
| 💻 Language | Java |
| 🎨 UI | XML |
| 🔥 Backend | Firebase |
| 🗄️ Database | Firebase Realtime Database |
| 🔐 Authentication | Firebase / Role-based Login |
| 🛠️ Development IDE | Android Studio |
| 🌐 Version Control | Git & GitHub |
| 👥 User Roles | Student, Teacher, Administrator |

---

## 👨‍💻 Author

**Prathamesh Surve**

Computer Engineering Student

Interested in Android Development, Java, Firebase, and Software Development.

🔗 **GitHub:** [PrathameshSurve1509](https://github.com/PrathameshSurve1509)

---

## 📄 License

This project was developed for **educational and academic purposes**.

---
