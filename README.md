Student Information System
Project Overview
 The Student Information System is a menu-driven Java application used to manage student records.

Features

 1.Add student details
 2.View all student records
 3.Update student information
 4.Delete student records
 5.Search students by ID or name
 6.Validate age and grade inputs

Technologies Used

 1.Java
 2.Scanner class
 3.ArrayList
 4.VS Code
 5.JDK 21

Project Structure
Java_Internship/
├── README.md
├── src/
│   ├── Student.java
│   └── StudentInformationSystem.java
├── docs/
│   └── Student_Information_System_Documentation.pdf
└── test_data/
    ├── Test_Cases.md
    └── Sample_Student_Data.md


How to Run

 1.Open the project folder in VS Code.
 2.Open the terminal.
 3.Compile the Java files:

   javac src\Student.java src\StudentInformationSystem.java


Run the application:

   java -cp src StudentInformationSystem

Testing
 Test cases and execution results are provided in the test_data folder.

Documentation
 Detailed project documentation and screenshots are available in the docs folder.

Note
 Student records are stored using an ArrayList during program execution. Records are not saved permanently after the application closes.
