# Zoo Simulator: The Pure Blueprint (JavaBasics_Task_324_V0.1)

## 📖 Description
In the early stages of system design, it is often more important to define **what** an object should do rather than **how** it does it. This project focuses on creating a minimal **Abstract Class** structure. The `Animal` class acts as a baseline contract for the entire zoo simulator. By declaring `makeSound()` as an abstract method without an implementation, we create a strict requirement: any biological entity added to the zoo in the future MUST define its own vocalization, or the code will not compile. This ensures architectural consistency and prevents the existence of silent or "generic" animals.

## 📋 Requirements Compliance
- **Abstract Declaration**: Defined the `Animal` class with the `abstract` keyword to prevent direct instantiation.
- **Pure Abstract Method**: Implemented the `makeSound()` method signature without a body, serving as a placeholder for subclass logic.
- **Architectural Scalability**: Provided a foundation that can be extended by any number of specific animal types (Mammals, Birds, etc.).

## 🚀 Architectural Stack
- Java 8+ (Abstraction, Method Signatures, OOP Design)

## 🏗️ Implementation Details
- **Animal**: The root abstract class that sets the vocalization rule for all descendants.

## 📋 Expected result
*(Note: This task focuses on the structure of the abstract class. To see output, concrete subclasses must be implemented in future tasks.)*

## ⚖️ License
This project is licensed under the **MIT License**.

## 💻 Code Example

Project Structure:

    JavaBasics_Task_324/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── zoo/
    │                     └── Animal.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.zoo;

public abstract class Animal {
    public abstract void makeSound();
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
