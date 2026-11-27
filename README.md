# Simple Calculator – Java Swing GUI Application

## 1. Project Overview

The Simple Calculator is a desktop-based graphical user interface (GUI) application developed using Java Swing. It performs basic mathematical calculations through an interactive calculator interface.

The application provides buttons for numbers, arithmetic operators, percentage calculation, decimal values, and other useful operations. It also displays the complete mathematical equation along with the calculated result.

This project demonstrates the practical implementation of Object-Oriented Programming (OOP) concepts and GUI development in Java.

## 2. Objectives

- To develop a simple and user-friendly calculator application.
- To understand Java Swing and GUI components.
- To implement basic arithmetic operations.
- To apply Object-Oriented Programming concepts.
- To understand event handling using ActionListener.
- To handle invalid operations such as division by zero.

## 3. Features

- User-friendly graphical interface.
- Addition (+).
- Subtraction (−).
- Multiplication (*).
- Division (/).
- Percentage calculation (%).
- Decimal number support.
- Positive and negative number conversion (P/N).
- Clear all (Clr).
- Delete last digit (del).
- Complete equation display.
- Result display.
- Division-by-zero error handling.

## 4. Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Swing | GUI development |
| AWT | Layout management and styling |
| ActionListener | Button event handling |
| VS Code / IntelliJ IDEA | Development environment |

## 5. Project Structure

```text
SimpleCalculator/
│
├── SimpleCalculator.java
│
└── README.md
```

## 6. How to Run the Project

### Requirements

- Java Development Kit (JDK 8 or later).
- Any Java-supported IDE or terminal.
- Basic knowledge of Java programming.

### Step 1: Save the Source Code

Save the calculator source code in a file named:

```text
SimpleCalculator.java
```

### Step 2: Open the Terminal

Navigate to the directory containing the Java file.

### Step 3: Compile the Program

```bash
javac SimpleCalculator.java
```

### Step 4: Execute the Program

```bash
java SimpleCalculator
```

The calculator GUI window will open.

## 7. Sample Operations

| Operation | Input | Output |
|---|---|---|
| Addition | 10 + 5 | 15 |
| Subtraction | 15 − 5 | 10 |
| Multiplication | 5 * 7 | 35 |
| Division | 20 / 4 | 5 |
| Percentage | 50 % | 0.5 |

### Example Output

```text
Equation: 5 * 7 =
Result:   35
```

## 8. Object-Oriented Programming Concepts Used

### 1. Class and Object

The application is developed using the `SimpleCalculator` class. An object of this class is created in the main method to launch the calculator.

### 2. Encapsulation

The calculator's variables and methods are declared inside the class. Private access modifiers are used to control access to internal data.

### 3. Abstraction

Methods such as `calculate()`, `clear()`, `percentage()`, and `backspace()` hide the internal implementation and provide simple operations.

### 4. Event Handling

ActionListener is used to detect button clicks and perform the corresponding calculator operations.

## 9. Error Handling

The application handles common errors, including:

- Division by zero.
- Invalid numerical input.
- Invalid mathematical results.

Appropriate error messages are displayed when an invalid operation occurs.

## 10. Applications

- Performing basic mathematical calculations.
- Understanding desktop GUI application development.
- Learning Java Swing components.
- Practising event-driven programming.
- Understanding OOP concepts through a practical project.

## 11. Future Enhancements

- Scientific calculator functions.
- Calculation history.
- Keyboard input support.
- Dark and light themes.
- Advanced mathematical operations.

## 12. Conclusion

The Simple Calculator project successfully demonstrates the development of a graphical desktop application using Java Swing. It provides essential mathematical operations through an interactive interface.

This project helped in understanding Java GUI components, event handling, exception handling, and Object-Oriented Programming concepts. It also provides a foundation for developing more advanced desktop applications.

---

**Project:** Simple Calculator – OOP GUI Application  
**Language:** Java  
**Framework:** Java Swing  
**Project Type:** Individual Mini Project
