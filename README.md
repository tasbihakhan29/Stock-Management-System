# 🗃️ Stock Management System

## 📌 Project Overview

**Stock Management System** is a console-based Java application developed to manage inventory operations such as adding new stock items, updating item quantities, selling items, and identifying low stock. This project is designed using **object-oriented programming principles** in Java and showcases the use of abstract classes, interfaces, and inheritance.

---

## 🎯 Academic Context

- **Project Name**: Stock Management System  
- **Academic Year**: 2nd Year Diploma in Computer Engineering  
- **Institute**: Government Polytechnic, Yavatmal  
- **Board**: MSBTE (Maharashtra State Board of Technical Education)  
- **Language Used**: Java (Core)  
- **Project Type**: Console-Based Java Application  
- **Submitted By**: *Tasbiha Khan*

---

## ⚙️ Technologies Used

- Programming Language: **Java**
- Input Handling: **Scanner Class**
- Concepts Applied: **OOP (Inheritance, Abstraction, Interfaces)**

---

## 🧩 Features

| Feature              | Description                                                                 |
|----------------------|-----------------------------------------------------------------------------|
| ➕ Add Item           | Add item name, unique ID, and quantity to stock                             |
| 🔁 Update Quantity    | Modify quantity of an existing item using its ID                            |
| ➖ Sell Item          | Reduce quantity of an item (simulate sale)                                  |
| 👁️ View Items        | Display all items with their IDs, names, and quantities                     |
| ⚠️ Low Stock Alert    | Identify items whose quantity is below threshold (less than 10)             |
| ❌ Exit Program       | Gracefully exit the system                                                   |

---

## 🧠 Object-Oriented Concepts Applied

- **Abstraction** – via abstract class `stock`
- **Inheritance** – `manage` and `view` classes extend and reuse functionality
- **Polymorphism** – method overriding with interface implementation
- **Interfaces** – `inventory` and `remove` for modular design
- **Encapsulation** – managed data access through class structure

---

## 🗂️ Project Structure

project5.java
├── abstract class stock       # Common properties and abstract method
├── class manage               # Adding and updating stock items
├── interface inventory,
│        remove                # Viewing and removing functionality
├── class view                 # Implements UI logic and low stock view
└── class project5             # Main menu driver class

🚀 How to Run
Save the code as project5.java.

Open terminal or command prompt.

Compile the code:

bash
javac project5.java
Run the program:

java project5
📷 Sample Console Output

                         STOCK MANAGEMENT
                         *****************

                         1. Add item
                         2. Update quantity
                         3. Sell item
                         4. View Items
                         5. View low stock items
                         6. Exit

                         Enter your choice [1-6] ?
✅ Validations
Ensures item ID is unique.

Prevents selling more than available quantity.

Displays warnings when no items are added yet.

📈 Future Scope
Switch from static arrays to ArrayList.

Add file/database storage for data persistence.

Implement a GUI version using Java Swing or JavaFX.

Add user login and item search functionality.

👨‍💻 Developed By
👩‍💻 Tasbiha Khan
📚 Diploma in Computer Engineering
🏫 Government Polytechnic, Yavatmal
📅 Year: Second Year (3rd sem) – 2023
🔗 Board: MSBTE

📄 License
This project is submitted as part of academic coursework and can be used or extended with proper citation.
