Student Information System – Test Cases

Test Case 1: Add and View Student
Input:
Choice: 1
Student Name: Pradeesh
Age: 21
Grade: A
Student ID: ST101
Contact: 9876543210
Choice: 2

Expected Result: Student details should be added and displayed.
Actual Result: Student added successfully. Student details were displayed in a formatted table.
Status: Passed


Test Case 2: Update Student Details
Input:
Choice: 3
Student ID: ST101
New Name: PRADEESH
New Age: 21
New Grade: B
Choice: 2

Expected Result: Existing student details should be updated.
Actual Result: Student updated successfully. Updated details were displayed.
Status: Passed


Test Case 3: Search Student by Name
Input:
Choice: 5
Search option: 2 (Search by Student Name)
Student Name: PRADEESH T

Expected Result: The matching student record should be displayed.
Actual Result: Student Found. The matching student details were displayed.
Status: Passed


Test Case 4: Invalid Input Validation
Input:
Choice: 1
Student Name: Pradeesh
Age: abc
Age: 20
Grade: D

Expected Result: The system should reject non-numeric age input and invalid grades.
Actual Result: Displayed "Invalid input! Please enter a number." for the age and "Error: Invalid grade" for the invalid grade.
Status: Passed


Test Case 5: Delete Student Record
Input:
Choice: 1
Student Name: Pt
Age: 22
Grade: A
Student ID: st101
Contact: 09834567
Choice: 4
Student ID to delete: st101
Choice: 2

Expected Result: The selected student record should be deleted.
Actual Result: Student deleted successfully. The system displayed "No student records found."
Status: Passed


Conclusion
All five test cases were successfully executed. The application supports adding, viewing, updating, searching, and deleting student records, along with basic input validation.
