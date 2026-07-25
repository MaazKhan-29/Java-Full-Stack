# Anonymous Class Implementation

Anonymous Classes can be used to provide one-time implementations of:

- Interfaces
- Abstract Classes
- Concrete Classes

Instead of creating a separate class, the implementation is written directly while creating the object.

---

# 1. Implementation Using an Interface

## Step 1: Interface

```java
interface Greeting {

    void greet();

}
```

---

## Step 2: Anonymous Class

```java
public class Main {

    public static void main(String[] args) {

        Greeting g = new Greeting() {

            @Override
            public void greet() {
                System.out.println("Hello");
            }

        };

        g.greet();

    }

}
```

### Output

```
Hello
```

---

# 2. Implementation Using an Abstract Class

## Step 1

```java
abstract class Animal {

    abstract void sound();

}
```

---

## Step 2

```java
public class Main {

    public static void main(String[] args) {

        Animal a = new Animal() {

            @Override
            void sound() {
                System.out.println("Dog Barking");
            }

        };

        a.sound();

    }

}
```

### Output

```
Dog Barking
```

---

# 3. Implementation Using a Concrete Class

## Step 1

```java
class Student {

    void study() {
        System.out.println("Studying");
    }

}
```

---

## Step 2

```java
public class Main {

    public static void main(String[] args) {

        Student s = new Student() {

            @Override
            void study() {
                System.out.println("Studying Java");
            }

        };

        s.study();

    }

}
```

### Output

```
Studying Java
```

---

# Real-World Example 1 - Runnable

```java
public class Main {

    public static void main(String[] args) {

        Runnable r = new Runnable() {

            @Override
            public void run() {
                System.out.println("Thread Running");
            }

        };

        Thread t = new Thread(r);
        t.start();

    }

}
```

---

# Real-World Example 2 - Comparator

```java
Comparator<Integer> comparator = new Comparator<Integer>() {

    @Override
    public int compare(Integer a, Integer b) {
        return a - b;
    }

};
```

---

# Why Anonymous Classes Were Introduced

Before Java 1.1

```text
Interface
      ↓
Create Separate Class
      ↓
Create Object
```

Example

```java
class GreetingImpl implements Greeting {

    @Override
    public void greet() {

    }

}

Greeting g = new GreetingImpl();
```

Too much code for a one-time implementation.

---

Java 1.1 Solution

```text
Interface
      ↓
Anonymous Class
      ↓
Object Created Immediately
```

Much shorter.

---

# But There Was Still a Problem...

Consider this example.

```java
Runnable r = new Runnable() {

    @Override
    public void run() {
        System.out.println("Running...");
    }

};
```

Although the implementation contains only **one method**, we still have to write:

- `new Runnable()`
- `{ }`
- `@Override`
- `public`
- `void run()`
- Curly braces

Most of this code is **boilerplate**.

The developer only wants to provide the implementation of **run()**, but Java requires writing an entire Anonymous Class.

---

# Evolution

```text
Separate Class
        │
        ▼
Anonymous Class
        │
        ▼
Still Boilerplate Code
        │
        ▼
Need for a Better Solution
```

---

# Java 8 Solution

Java 8 introduced:

- Functional Interface
- Lambda Expression
- Method Reference

The previous code

```java
Runnable r = new Runnable() {

    @Override
    public void run() {
        System.out.println("Running...");
    }

};
```

became

```java
Runnable r = () -> System.out.println("Running...");
```

Java removed all unnecessary syntax and kept only the implementation of the abstract method.

---

# Anonymous Class vs Lambda Expression

| Anonymous Class | Lambda Expression |
|-----------------|-------------------|
| Creates an anonymous class | Implements the Functional Interface's abstract method |
| More boilerplate | Less boilerplate |
| Can implement interfaces and extend classes | Works only with Functional Interfaces |
| Suitable for larger implementations | Suitable for concise implementations |
| Introduced in Java 1.1 | Introduced in Java 8 |

---

# Key Takeaways

- Anonymous Classes reduce the need for separate implementation classes.
- They are useful for one-time implementations.
- They still require considerable boilerplate code.
- Lambda Expressions were introduced to further simplify implementations of Functional Interfaces.
- Understanding Anonymous Classes is the key to understanding Lambda Expressions.