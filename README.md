# Student Management System (CLI-Based)
A console-based Java application to manage student records with add, view,
search, update, and delete features. Built with core Java, OOP, the Collection
Framework (`ArrayList`), and file handling for permanent storage.
## Files
- `Student.java` — model class (encapsulation: private fields, getters/setters)
- `StudentManager.java` — business logic + file handling (load/save `students.txt`)
- `Main.java` — console menu and user input
## How to Run
```bash
javac Main.java Student.java StudentManager.java
java Main
```
## Features
1. Add Student (duplicate ID is rejected)
2. View All Students
3. Search Student by ID
4. Update Student
5. Delete Student
6. Exit
Data is saved automatically to `students.txt` after every add/update/delete,
and loaded again when the program starts.
## Concepts Used
- Classes and objects, encapsulation
- `ArrayList` from the Collection Framework
- File handling with `BufferedReader` / `BufferedWriter`
- Exception handling for invalid input
