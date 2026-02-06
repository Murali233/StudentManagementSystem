# Student Management System

A Java-based console application for managing student records with MySQL database integration.

## Features

- ✅ Add new students
- ✅ View all students
- ✅ Search student by roll number
- ✅ Delete student records
- ✅ Update student information (name and college name)

## Technologies Used

- **Java** (JDK 21)
- **MySQL** (Database)
- **JDBC** (Java Database Connectivity)

## Project Structure

```
STUDENT MANAGEMENT SYSTEM/
├── src/
│   ├── dao/              # Data Access Objects
│   │   ├── StudentDaoInterface.java
│   │   └── studentDao.java
│   ├── db/               # Database Connection
│   │   └── DBConnection.java
│   ├── model/            # Data Models
│   │   └── student.java
│   └── main/             # Main Application
│       └── client.java
└── lib/                  # External Libraries (MySQL Connector)
```

## Setup Instructions

### Prerequisites
- Java JDK 21 or higher
- MySQL Server
- MySQL Connector/J (JDBC driver)

### Database Setup
1. Create a MySQL database
2. Create the `student_details` table:
```sql
CREATE TABLE student_details (
    rollno INT PRIMARY KEY AUTO_INCREMENT,
    sname VARCHAR(100),
    clgname VARCHAR(100),
    city VARCHAR(50),
    percentage DOUBLE
);
```

### Configuration
Update the database connection details in `DBConnection.java`:
- Database URL
- Username
- Password

### Compilation and Execution

#### Compile:
```bash
javac -d bin -cp "lib\*" src\dao\*.java src\db\*.java src\model\*.java src\main\*.java
```

#### Run:
```bash
java -cp "bin;lib\*" client
```

## Usage

The application provides a menu-driven interface:
1. **Add Student** - Add a new student record
2. **Show All Students** - Display all student records
3. **Show Student By Id** - Search and display a specific student
4. **Delete Student** - Remove a student record
5. **Update Student** - Update name or college name
6. **Exit** - Close the application

## Author

Created as a learning project for database-driven Java applications.
