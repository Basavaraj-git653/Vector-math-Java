# oopsj-microproject-10

Micro project on Simple Calculator with Expression Loop

# Simple Calculator with Expression Loop

## OOP with Java – Micro-Project

**Course Code:** 1BCS302
**Project Title:** Simple Calculator with Expression Loop
**Difficulty Level:** Basic

---

## 1. Team Details

| Name                   | USN        | GitHub Username  |
| ---------------------- | ---------- | ---------------- |
| Basavaraj Hirekurabar  | 2BL25CS030 | Basavaraj-git653 |

---

## 2. Problem Statement

Develop a Java calculator that repeatedly reads an expression such as `12 + 5`, evaluates it and displays the result until the user types `exit`.

The program performs the following operations:

1. Addition, subtraction, multiplication, division and remainder.
2. Selects the operation using a switch statement.
3. Repeats using a do-while loop.
4. Rejects invalid input and division by zero.

---

## 3. Objectives

- To use arithmetic operators in Java.
- To use switch for decision-making.
- To use a do-while loop for repeated execution.
- To validate user input.

---

## 4. Concepts Used

| Concept          | Description                                | Implemented In |
| ---------------- | ------------------------------------------ | -------------- |
| switch           | Selects the operation.                     | evaluate()     |
| do-while         | Repeats until exit.                        | main()         |
| Operators        | Performs +, -, *, / and %.                 | evaluate()     |
| Input Validation | Checks format, numbers, operator and zero. | evaluate()     |

---

## 5. Project Structure

```text
Simple-Calculator/
│
├── README.md
│
├── src/
│   └── SimpleCalculator.java
│
├── output.txt
│
└── .gitignore
```

---

## 6. Description of Java Files

### SimpleCalculator.java

This is the main Java class of the project.

Responsibilities:

- `main()` reads expressions in a do-while loop.
- `evaluate()` validates and calculates each expression.

---

## 7. How to Compile and Run

### Requirements

- Java Development Kit (JDK 8 or higher).
- Visual Studio Code or any Java-supported IDE.
- Windows PowerShell or Command Prompt.

### Step 1: Open the project folder

Open the terminal inside the main project directory.

### Step 2: Navigate to the src folder

```powershell
cd src
```

### Step 3: Compile the Java file

```powershell
javac SimpleCalculator.java
```

### Step 4: Execute the program

```powershell
java SimpleCalculator
```

---

## 8. Sample Input and Expected Output

| Input   | Expected Output                            |
| ------- | ------------------------------------------ |
| 12 + 5  | Result: 17.0                               |
| 20 - 8  | Result: 12.0                               |
| 6 * 7   | Result: 42.0                               |
| 15 / 4  | Result: 3.75                               |
| 10 % 3  | Result: 1.0                                |
| 8 / 0   | Cannot divide by zero.                     |
| abc + 2 | Invalid number.                            |
| 5 ^ 2   | Invalid operator.                          |
| 5+2     | Invalid input. Use: number operator number |
| exit    | Calculator closed.                         |

---

## 9. Features of the Project

- Runs continuously until the user exits.
- Handles decimal numbers.
- Shows clear error messages.
- Prevents division by zero.

---

## 10. Conclusion

The Simple Calculator with Expression Loop project demonstrates switch, do-while, operators and input validation in Java.

It improved our understanding of decision-making, loops and safe handling of user input.

---

**Project:** Simple Calculator with Expression Loop
**Course:** OOP with Java (1BCS302)
