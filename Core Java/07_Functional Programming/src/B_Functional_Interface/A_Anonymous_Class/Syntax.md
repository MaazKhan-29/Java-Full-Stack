# Anonymous Class Syntax

An Anonymous Class is created using the `new` keyword followed by a class or interface, and its implementation is written immediately inside a pair of curly braces `{}`.

General Syntax:

```java
new ParentType() {

    // Fields

    // Methods

};
```

The `ParentType` can be:

- An Interface
- An Abstract Class
- A Concrete Class

---

# 1. Anonymous Class Using an Interface

An interface cannot be instantiated directly.

Instead, an Anonymous Class implements the interface and creates its object in a single statement.

## Syntax

```java
InterfaceName obj = new InterfaceName() {

    @Override
    public void methodName() {

        // Implementation

    }

};
```

### Explanation

- `new InterfaceName()` starts the creation of an Anonymous Class.
- `{}` contains the implementation of the interface methods.
- The object reference is stored in the interface type.

---

# 2. Anonymous Class Using an Abstract Class

An abstract class also cannot be instantiated directly.

An Anonymous Class extends the abstract class and provides implementations for its abstract methods.

## Syntax

```java
AbstractClass obj = new AbstractClass() {

    @Override
    public void abstractMethod() {

        // Implementation

    }

};
```

### Explanation

- Creates a subclass without giving it a name.
- Implements all required abstract methods.
- Creates the object immediately.

---

# 3. Anonymous Class Using a Concrete Class

An Anonymous Class can also extend a normal class.

This is generally used to override existing methods for a one-time implementation.

## Syntax

```java
ClassName obj = new ClassName() {

    @Override
    public void methodName() {

        // New Implementation

    }

};
```

### Explanation

- Extends an existing concrete class.
- Overrides required methods.
- Creates the object instantly.

---

# Anonymous Class Structure

```java
ParentType obj = new ParentType() {

    // Variables

    // Instance Initializer (Optional)

    // Method Implementations

};
```

An Anonymous Class may contain:

- Instance variables
- Instance methods
- Initializer blocks
- Overridden methods

It **cannot contain constructors** because it has no class name.

---

# Important Rules

- No class name.
- Created and instantiated in one statement.
- Constructor is not allowed.
- Can extend only one class.
- Can implement only one interface.
- Can override methods.
- Can access members of the enclosing class.
- Can access final or effectively final local variables.

---

# Object Creation Flow

```text
new ParentType()
        │
        ▼
Compiler Creates
Anonymous Subclass
        │
        ▼
Method Implementations
        │
        ▼
Object Creation
        │
        ▼
Reference Stored
```

---

# Syntax Comparison

## Normal Class

```java
class Demo implements Greeting {

    @Override
    public void greet() {

    }

}

Greeting g = new Demo();
```

---

## Anonymous Class

```java
Greeting g = new Greeting() {

    @Override
    public void greet() {

    }

};
```

Notice that no separate implementation class is created.

---

# Key Points

- `new` creates the object.
- `{}` defines the Anonymous Class body.
- The compiler generates an unnamed subclass behind the scenes.
- The reference type is the parent class or interface.
- Anonymous Classes reduce boilerplate code for one-time implementations.