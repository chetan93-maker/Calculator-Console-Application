# Java Console Calculator

A simple yet functional console-based calculator implemented in Java. This application provides basic arithmetic operations through an intuitive command-line interface.

## Features

- **Basic Arithmetic Operations**:
  - Addition (+)
  - Subtraction (-)
  - Multiplication (*)
  - Division (/)
- **User-Friendly Interface**: Clear menu-driven console interface
- **Error Handling**: Prevents division by zero and handles invalid inputs
- **Continuous Operation**: Allows multiple calculations without restarting
- **Clean Exit**: Proper program termination with thank you message

## Technologies Used

- Java
- Scanner class for user input
- Object-oriented programming principles

## Project Structure
Calculator/
├── src/
│ └── com/
│ └── calc/
│ └── Calculator.java
├── README.md
└── .gitignore

text

## How to Run

### Prerequisites
- Java JDK 8 or higher installed
- Basic command-line knowledge

### Steps to Execute

1. **Clone the repository**:
   ```bash
   git clone https://github.com/your-username/java-console-calculator.git
   cd java-console-calculator
Compile the Java file:

bash
javac src/com/calc/Calculator.java
Run the application:

bash
java -cp src com.calc.Calculator
Alternatively, using an IDE:
Import the project into your preferred Java IDE (Eclipse, IntelliJ IDEA, VS Code)

Run the Calculator.java file directly from the IDE

Usage
Run the program

Enter the first number when prompted

Enter the second number when prompted

Choose an operation from the menu:

1 for Addition

2 for Subtraction

3 for Multiplication

4 for Division

5 to Exit

View the result

Continue with more calculations or exit by choosing option 5

Example Session
text
---Java Console Calculator---
Enter first number...
10
Enter second number...
5
Choose Operation:....
1.Addition(+)
2.Subtraction(-)
3.Multiplication(*)
4.Division(/)
5.Exit
Enter choice:.....
4
result: 2.0
Code Overview
The main components of the calculator:

add(double num1, double num2): Performs addition

subtract(double num1, double num2): Performs subtraction

multiply(double num1, double num2): Performs multiplication

division(double num1, double num2): Performs division with zero-check

main(String[] args): Handles user interaction and menu flow

Error Handling
Division by zero returns NaN with an error message

Invalid menu choices are caught and handled gracefully

Proper resource management with Scanner closure

Future Enhancements
Potential improvements for this calculator:

Add more operations (modulus, power, square root)

Implement calculation history

Add support for decimal precision control

Create a GUI version

Add unit tests

Contributing
Contributions are welcome! Please feel free to submit pull requests or open issues for bugs and feature requests.

License
This project is open source and available under the MIT License.

Note: This is a beginner-friendly project designed for learning Java fundamentals including methods, conditional statements, loops, and user input handling.
