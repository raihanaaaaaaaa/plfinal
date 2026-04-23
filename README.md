Donation Tracker

Abdimutalipova Raihana  


Project Description  
Donation Tracker is a console-based Java application designed to manage donation records in a simple and structured way.  

The system allows users to:
- add new donations  
- view all records  
- update existing donations  
- delete records  
- save data to a file  
- load data automatically when the program starts  
- export data to CSV format  

This project was developed to practice Object-Oriented Programming (OOP), file handling, and building a structured console application in Java.

 Project Purpose and Goals  
The main goals of this project are:
- to apply OOP principles in a real project  
- to implement CRUD functionality  
- to learn how file persistence works in Java  
- to build a user-friendly command-line interface  
- to organize code into modular structure  

 Technologies and Concepts Used  

 Object-Oriented Programming (OOP)
- Encapsulation: All class fields are private and accessed via getters and setters  
- Inheritance: DonationRecord inherits from Donation class  
- Polymorphism: Method `getInfo()` is overridden to provide different output  

 Core Java Concepts
- Scanner for user input  
- ArrayList for dynamic storage  
- FileReader / FileWriter for file handling  
- BufferedReader / BufferedWriter for efficient I/O  
- Exception handling using try-catch  

 Data Persistence  
All donation records are stored in a file called `data.txt`.  
When the application starts, data is automatically loaded from this file.  
This ensures that information is not lost after closing the program.

Additionally, data can be exported to `export.csv` for external use (for example Excel).


 Features (CRUD System)
1. Create – add new donation  
2. Read – display all donations  
3. Update – modify existing records  
4. Delete – remove records  
5. Save – store data into file  
6. Load – import data from file  
7. Export – save data to CSV  




 Testing (Test Cases)

 Test 1: Add valid donation  
Input:
Ali  
ali@mail.com  
100  

Expected Output:
Record is added and displayed in list

 Test 2: Invalid email  
Input:
Ali  
wrongemail  

Expected Output:
Error message: Invalid email

 Test 3: Delete record  
Input:
Index = 0  

Expected Output:
Record is removed from the list



 Challenges and Solutions  

 Challenge 1: File handling errors  
Problem: Program could crash if file does not exist  
Solution: Used try-catch to handle missing file safely  

Challenge 2: Input validation  
Problem: Users could enter invalid email or empty values  
Solution: Created Validator class to check input before saving  

 Challenge 3: Managing updates by index  
Problem: Incorrect index could break program  
Solution: Added boundary checks in update and delete methods  



 How to Run the Project  
1. Open project in IntelliJ IDEA  
2. Run Main.java  
3. Use console menu to interact with the system  

 Conclusion  
This project helped me understand how real-world applications work using OOP principles, file handling, and structured programming. It improved my skills in Java and problem solving.
