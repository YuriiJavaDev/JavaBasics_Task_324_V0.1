## Abstraction in OOP: Why and How to Use It.

### 1. The Concept of Abstraction

In short: **abstraction** is the art of looking at complex things simply.

In programming, abstraction is the process of identifying the **common characteristics and behavior** of a group of objects, while ignoring specific details (such as how something works "under the hood"). Imagine drawing a map of a city: it shows roads, buildings, and rivers, but omits details like the color of the curtains in each window. The map is an abstraction of the city.

**In OOP, abstraction is the creation of classes and interfaces that reflect only the properties and actions important to the task, hiding unnecessary details.**

#### Real-World Examples

- **Transportation** is an abstraction. It doesn't matter whether it's a bus, a bicycle, or a spaceship—the main thing is that all vehicles have one thing in common: they can move, they have passengers, and they have a driver. - An **animal** is also an abstraction. All animals can breathe, eat, and move—but how exactly they do this depends on the specific species.
- A **payment** is an abstraction in banking software. You don't always care whether the payment is by card, PayPal, or Bitcoin—the main thing is that it can be processed and the result obtained.

#### Why is abstraction important?

- To think less about details that are irrelevant to solving the current problem.
- To design systems that are easier to extend and maintain.
- To work with objects through a common interface, without worrying about the specific implementation.

### 2. Abstraction in Java

In Java, abstraction is implemented by two main tools:

1. **Abstract classes** (**abstract class**)
2. **Interfaces** (**interface**)

In this lecture, we will focus on abstract classes. (We'll get to interfaces very soon!)

An abstract class is a class that isn't intended for creating objects directly. It provides a common basis (template) for other classes. An abstract class can define both implemented methods (with a body) and abstract methods (without a body)—those that must be implemented in descendants.

An abstract method is a method without an implementation, meaning it has no body. It specifies, "All descendants of this class must implement this method in their own way."

#### Example: Shape abstraction

```java
public abstract class Shape {
    public abstract void draw(); // Abstract method—no body!
}
```

Here we say, "All shapes can be drawn, but I don't know how exactly—let each descendant decide for themselves."

#### Why isn't it always necessary to know the implementation details?

When you use abstraction, you work with an object through its "face"—the set of methods it must support. How exactly this method works is unimportant.

For example, you call **payment.process()** on an object to process a payment. How it's implemented doesn't matter—as long as it works. This allows you to:

- Replace one implementation with another without rewriting the code that uses it.
- Simplify testing (implementations can be replaced with stubs).
- Make code more flexible and resilient to change.

### 3. Benefits of Abstraction

**Simplifying Code Design and Maintenance**

Abstraction eliminates unnecessary thought. You don't need to know how a car's engine works to control it—all you need is a steering wheel, pedals, and the instruction to "go forward." The same applies to code: when you work with an abstract class or interface, you see only what you need.

**Ease of System Extensibility**

When your system is built on abstractions, you can easily add new types of objects. For example, if you have an abstract class called **Shape**, you can add a new shape type called **Triangle** without changing the existing code.

**De-coupling of Components**

When different parts of a program communicate only through abstractions, they can be changed independently. It's like a plug and socket: if the standard matches, you can plug any device into the socket.

### 4. Practical Examples

Let's see what abstraction looks like in practice. We'll use examples that can be embedded in your sample application so you can get your hands on them.

#### Example 1: Shape Class

```java
public abstract class Shape {
    public abstract void draw();
}
```

Now let's create some concrete shapes:

```java
public class Circle extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a circle");
    }
}

public class Rectangle extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a rectangle");
    }
}
```

Using abstraction:

```java
    Shape s1 = new Circle();
    Shape s2 = new Rectangle();
    
    s1.draw(); // Draw a circle
    s2.draw(); // Draw a rectangle
```

Here we work with variables of type **Shape** – and it doesn't matter what shape is inside. That's the power of abstraction!

#### Example 2: Payment Class

```java
public abstract class Payment {

    public abstract void process();
}
```

Concrete implementations:

```java
public class CreditCardPayment extends Payment {
    @Override
    public void process() {
        System.out.println("Processing payment");
    }
}
```

#### Example 3: Payment Class

```java
public abstract class Payment {

    public abstract void process();
}
```

Concrete implementations:

```java
public class CreditCardPayment extends Payment {
    @Override
    public void process() {
        System.out.println("Processing credit card payment");
    }
}

public class PaypalPayment extends Payment {
    @Override
    public void process() {
        System.out.println("Processing payment via PayPal");
    }
}
```

Usage:

```java
    Payment[] payments = {
        new CreditCardPayment(),
        new PaypalPayment()
    };
    
    for (Payment p : payments) {
        p.process();
    }
```

As a result, each payment is processed differently, but the code that calls them doesn't care about this.

### 5. Abstraction and Implementation Details: How to Avoid Confusion

#### Abstraction is "what," not "how."

When you design an abstraction, you answer the question: "What should an object do?"

And implementation details are "How does it do it?"

For example:

- **Abstraction:** "Any shape should be able to be drawn (**draw()**)."
- **Implementation Details:** "A circle is drawn using a circle, a rectangle using four lines."

#### Real-Life Analogy

Think of a TV remote control. You don't care how it transmits a signal—the important thing is that it has a "power on," "channel change," and "volume up" button. This is an abstraction—a set of buttons you can press. The engineers developing the remote control must think about the implementation details.

### 6. How to Identify Abstractions in a Program

#### Step 1. Find Commonalities

Look at the objects in your domain. What do they have in common? For example, all vehicles can drive, all animals can eat, all payments can be processed.

#### Step 2. Define an Abstract Class

Create an abstract class that will contain only the common features of all objects.

```java
public abstract class Transport {
    public abstract void move();
}
```

#### Step 3. Implement the Details in Subclasses

```java
public class Car extends Transport {
    @Override
    public void move() {
        System.out.println("The car is driving on the road");
    }
}

public class Bicycle extends Transport {
    @Override
    public void move() {
        System.out.println("The bicycle is pedaling");
    }
}
```

#### Step 4. Use Abstraction in Code

```java
    Transport[] transports = {
        new Car(),
        new Bicycle()
    };
    
    for (Transport t : transports) {
        t.move();
    }
```

Your code works with abstractions—and doesn't depend on implementation details.

### 7. Abstraction vs. Detail: A Balance

**A typical beginner mistake** is trying to make an abstraction too detailed or, conversely, too general.

- If an abstraction is too general (for example, an "Object" class with a "doSomething" method), it doesn't provide any benefit. - If an abstraction is too detailed (for example, "A circle with a red outline and a radius of 5"), it loses its meaning—it's easier to write a concrete class right away.

**Golden Rule:** An abstraction should reflect only what is truly general and important to your task.

### 8. Common Mistakes When Working with Abstraction

**Mistake №1: Trying to create an object of an abstract class.**

Abstract classes are not designed for creating objects directly. If you try to write **Shape s = new Shape();**, the compiler will return an error: **Cannot instantiate the type Shape**. This is like trying to buy a simple "transportation" class in a store. It won't work: you have to choose a specific bicycle, car, or bus.

**Mistake №2: Forgetting to implement an abstract method in a subclass.**

If a class inherits an abstract class but doesn't implement all of its abstract methods, it too becomes abstract—and can't be instantiated. Make sure you've implemented all required methods.

**Mistake №3: Mixing abstraction and implementation details.**

If you start adding details to an abstract class that only one subclass needs, this is a sign of poor abstraction. For example, if the abstract **Payment** class adds a **cardNumber** field, but not all payments are processed by card.

**Mistake №4: Overusing abstractions.**

Don't create an abstraction for the sake of abstraction. If your system only has one object type and it will never be extended, abstraction will only complicate the code.
