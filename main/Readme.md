# 🛒 E-Commerce Store Management System

## 📖 Project Overview
The E-Commerce Store is a console-based Java application that allows users to browse products, add them to a digital shopping cart, and calculate the final checkout total. This project serves as a comprehensive demonstration of Object-Oriented Programming (OOP) fundamentals, specifically built to fulfill the V1.0 - V4.0 course requirements.

## 🎯 OOP Concepts Demonstrated

### V1.0 & V2.0: Classes, Objects, & Encapsulation
* **Classes & Objects:** The system uses a blueprint class (`Product`) to instantiate real-world objects. In `Main.java`, we create instances of these objects using the `new` keyword and store them in a shopping cart.
* **Encapsulation:** Data security is maintained by hiding fields. In the `Product` class, attributes like the product's name and base price are marked as `private`. They can only be accessed or modified through public `getter` and `setter` methods, adhering strictly to Java encapsulation rules.

### V3.0: Inheritance
* **IS-A Relationship:** The project demonstrates inheritance using the `extends` keyword. We have two subclasses: `Electronics` and `Clothing`. 
* Both subclasses inherit the base properties and methods from the parent `Product` class (e.g., a Smartphone *IS-A* Product). They utilize the `super()` keyword in their constructors to efficiently initialize the parent fields.

### V4.0: Polymorphism
This project heavily utilizes runtime polymorphism to make the code flexible and scalable:
* **Method Overriding:** The base `calculateFinalPrice()` method in the `Product` class is overridden in the subclasses. `Electronics` adds a 15% tax, while `Clothing` applies a $5 flat discount.
* **Upcasting & Dynamic Method Dispatch:** In `Main.java`, an `ArrayList<Product>` (Parent reference) is used to store both `Electronics` and `Clothing` (Child objects). During checkout, a `for-each` loop calls `calculateFinalPrice()` on every item. Because of dynamic method dispatch, the Java Virtual Machine (JVM) automatically determines which specific overridden method to run based on the object's actual type at runtime.

## 🚀 How to Run the Program

### Prerequisites
* Java Development Kit (JDK) installed.
* A terminal, command prompt, or IDE (like VS Code).

### Execution Steps
1. Open your terminal and navigate to the root folder of this project.
2. Compile all the Java files by running:
   ```bash
   javac main/Main.java products/*.java