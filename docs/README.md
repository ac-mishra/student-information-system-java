# Student Information System Documentation

# 1. Introduction

The Student Information System is a console-based Java application developed to manage student records efficiently. The system allows users to perform CRUD operations (Create, Read, Update, Delete) through a menu-driven interface.

This project was developed using Core Java concepts and demonstrates Object-Oriented Programming principles, input handling, validation, collections, and exception handling.

---

# 2. Objectives

The main objectives of this project are:

- To understand Java programming fundamentals
- To practice Object-Oriented Programming concepts
- To implement CRUD operations
- To use ArrayList for dynamic data storage
- To handle user input using Scanner
- To implement validation and exception handling
- To build a menu-driven application

---

# 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| IntelliJ IDEA | Development IDE |
| Maven | Project management |
| ArrayList | Data storage |
| Scanner | User input |

---

# 4. Project Features

## Functional Features

- Add Student
- View Students
- Search Student by ID
- Search Student by Name
- Partial name search
- Update Student Details
- Delete Student Records
- Duplicate Student ID prevention

## Validation Features

- Age validation
- Grade validation
- Exception handling
- Invalid menu handling

---

# 5. Project Structure

```text
StudentInformationSystem
│
├── src
│   └── main
│       └── java
│           └── org.example
│               ├── Student.java
│               ├── StudentManager.java
│               ├── ValidationUtils.java
│               └── StudentInformationSystem.java
│
├── docs
│   └── project-documentation.md
│
├── screenshots
│
├── test_data
│
└── README.md
```

---

# 6. Class Explanation

## Student.java

This class represents a student object.

### Attributes:
- studentId
- name
- age
- grade
- contact

### Responsibilities:
- Store student data
- Provide getters and setters
- Display student details

---

## StudentManager.java

This class manages student operations.

### Responsibilities:
- Add student
- View students
- Search students
- Update records
- Delete records
- Check duplicate IDs

### Data Structure Used:
```java
ArrayList<Student>
```

---

## ValidationUtils.java

This class contains validation methods.

### Responsibilities:
- Validate age
- Validate grade
- Validate contact details

### Methods:
- isValidAge()
- isValidGrade()
- isValidContact()

---

## StudentInformationSystem.java

This is the main class of the application.

### Responsibilities:
- Display menu
- Handle user input
- Connect all classes together
- Control program execution

---

# 7. OOP Concepts Used

| Concept | Usage |
|---|---|
| Class | Student class |
| Object | Student objects |
| Encapsulation | Private variables |
| Constructor | Student constructor |
| Methods | CRUD operations |

---

# 8. Algorithms Used

## Add Student Algorithm
1. Take student input
2. Validate data
3. Check duplicate ID
4. Create object
5. Add to ArrayList

---

## Search Student Algorithm
1. Take keyword input
2. Convert to lowercase
3. Compare with student ID and name
4. Return matching student

---

## Update Student Algorithm
1. Search student by ID
2. Update fields
3. Save updated values

---

## Delete Student Algorithm
1. Search student
2. Remove from ArrayList
3. Display success message

---

# 9. Exception Handling

The project uses try-catch blocks to handle invalid user input.

Example:
```java
try {
    choice = sc.nextInt();
} catch (Exception e) {
    System.out.println("Invalid input!");
}
```

This prevents application crashes.

---

# 10. Sample Test Data

| ID | Name | Age | Grade | Contact |
|---|---|---|---|---|
| S001 | Amrit Chandan | 21 | 88.5 | amrit@gmail.com |
| S002 | Rahul Sharma | 22 | 91.0 | rahul@gmail.com |

---

# 11. How To Run The Project

## Step 1
Open project in IntelliJ IDEA.

## Step 2
Open:
```text
StudentInformationSystem.java
```

## Step 3
Click Run button.

## Step 4
Use menu options to manage student records.

---

# 12. Testing

## Tested Features

| Feature | Status |
|---|---|
| Add Student | Passed |
| View Students | Passed |
| Search Student | Passed |
| Update Student | Passed |
| Delete Student | Passed |
| Validation | Passed |
| Exception Handling | Passed |

---

# 13. Challenges Faced

- Handling invalid input
- Managing Scanner buffer issues
- Implementing search functionality
- Preventing duplicate IDs

---

# 14. Future Improvements

- File handling
- Database integration
- GUI application
- Login authentication
- Export student reports

---

# 15. Conclusion

The Student Information System project successfully demonstrates Core Java programming concepts and CRUD operations using a console-based application.

The project helped in understanding:
- Object-Oriented Programming
- Collections
- Validation
- Exception Handling
- User Input Handling
- Java Project Structure

---

# 16. Developed By

Amrit Chandan Mishra