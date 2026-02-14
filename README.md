📝 Random Phrase Generator (Java)
This is a practical project developed to exercise fundamental Java programming concepts. The application reads words or phrase fragments from external .txt files, organizes them into dynamic lists, and performs a random combination to generate unique sentences.

🚀 Technologies and Applied Concepts
While building this project, I consolidated the following skills:

Object-Oriented Programming (OOP): Separation of concerns between classes (Main and DataGenerator).

Dynamic Lists (ArrayList): Using the Java Collections Framework to store data that grows as needed.

File Handling (I/O): Technical reading of text files using File and Scanner classes.

Exception Handling (Try-Catch): Implementation of robust logic to handle errors, such as missing files.

Randomization: Utilizing the Random class to shuffle and pick indices within the lists.

Code Reusability: Creating generic methods that can read different files without duplicating logic.

🛠️ How It Works
The project is built on two main pillars:

DataGenerator.java: Responsible for "scanning" text files and transforming each line into an item within an ArrayList<String>.

Main.java: The entry point class that orchestrates the execution, requests the reading of three files (subjects, verbs, and contexts), and displays the final result in the console.

📂 File Structure
For the program to run correctly, ensure the following files are in the project's root directory:

subjects.txt -> e.g., "The programmer", "The cat", "The system".

verbs.txt -> e.g., "wrote", "knocked over", "optimized".

contexts.txt -> e.g., "the entire code.", "the coffee on the desk.", "the database."

💻 Execution Example
When running the code, the system picks one element from each list and generates something like:

------------------------
The programmer optimized the entire code.
