# Java Student Management System

A small menu-driven Java application for maintaining student records in memory. It demonstrates core Java, object-oriented design, collections, input validation, and exception handling without external dependencies.

## Features

- Add, list, search, update, and delete students
- Positive integer IDs with duplicate prevention
- Required name and course fields
- Marks restricted to the inclusive range 0–100
- Invalid menu and field input is handled without terminating the application

## Technologies and concepts

Java 8+, `ArrayList`/`List`, `Scanner`, encapsulation, constructors, methods, a simple model class, validation with `IllegalArgumentException`, and `try/catch` for parsing user input.

Records live only for the current run; the application does not persist data to disk.

## Run

From this folder, with a JDK installed:

```bash
javac -d out src/Student.java src/StudentManagementSystem.java
java -cp out StudentManagementSystem
```

Windows PowerShell uses the same commands. Java 8 or later is required. No build tool or dependency download is needed.

## Example session

```text
========================================
       STUDENT MANAGEMENT SYSTEM
========================================
1. Add student       2. Display all
3. Search by ID      4. Update student
5. Delete student    0. Exit
Choose an option: 1
Student ID: 101
Name: Asha Sharma
Course: Computer Science
Marks (0-100): 88.5
Student added successfully.
Choose an option: 2
ID       NAME                     COURSE              MARKS
----------------------------------------------------------
101      Asha Sharma              Computer Science    88.50
Choose an option: 0
Goodbye!
```

## Manual test cases

| Case | Input/action | Expected result |
|---|---|---|
| Add/list | Add ID 101, then display | Student appears with entered fields |
| Search | Search for 101 | Matching student is displayed |
| Update | Update 101 with new course and marks | Updated values appear on display |
| Delete | Delete 101, then search | Delete succeeds; search reports not found |
| Duplicate ID | Add ID 101 twice | Second record is rejected |
| Invalid ID | Enter `abc` or `-1` | Prompt repeats; program continues |
| Invalid marks | Enter `105`, `-2`, or `abc` | Clear validation message and retry |
| Blank field | Submit an empty name/course | Prompt repeats |

## Future enhancements

Persist records to a file or database, sort and filter students, add automated unit tests, and support GPA or grade calculations.
