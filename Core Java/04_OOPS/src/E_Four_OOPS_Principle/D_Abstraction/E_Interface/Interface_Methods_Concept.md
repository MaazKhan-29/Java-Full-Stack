# Interface Methods - Abstract vs Non-Abstract

## Rule

In an interface, any method **without** the keywords `default`, `static`, or `private` is **implicitly `public abstract`**.

### Example

```java
interface Animal {

    void sound();

}
```

The compiler internally treats it as:

```java
interface Animal {

    public abstract void sound();

}
```

---

# Methods That Are NOT Abstract

Methods declared with the following keywords are **not abstract** because they already contain an implementation.

## 1. Default Method (Java 8)

```java
interface Animal {

    default void sleep() {
        System.out.println("Sleeping...");
    }

}
```

- Has a method body.
- Can be inherited and overridden.
- Not abstract.

---

## 2. Static Method (Java 8)

```java
interface Animal {

    static void info() {
        System.out.println("Animal Interface");
    }

}
```

- Belongs to the interface itself.
- Called using the interface name.
- Not abstract.

---

## 3. Private Method (Java 9+)

```java
interface Animal {

    private void helper() {
        System.out.println("Helper Method");
    }

}
```

- Used only inside the interface.
- Cannot be accessed by implementing classes.
- Not abstract.

---

# Quick Rule

| Method Declaration | Abstract? | Reason |
|--------------------|-----------|--------|
| `void m();` | ✅ Yes | Implicitly `public abstract` |
| `default void m() {}` | ❌ No | Has implementation |
| `static void m() {}` | ❌ No | Has implementation |
| `private void m() {}` | ❌ No | Has implementation |

---

# Easy Trick to Remember

Ask yourself:

**Does the method have a body (`{}`)?**

### No Body

```java
void display();
```

✅ **Abstract**

---

### Has Body

```java
default void display() { }
```

❌ **Not Abstract**

```java
static void display() { }
```

❌ **Not Abstract**

```java
private void display() { }
```

❌ **Not Abstract**

---

# Interview Point

- Every normal interface method is **implicitly `public abstract`**.
- `default`, `static`, and `private` methods are **not abstract** because they already provide an implementation.
- Since Java 8, interfaces can contain both abstract and non-abstract methods.