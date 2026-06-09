# 🎓 Student Class

## 📖 Introduction

`Student` is a simple Java class that represents a Student entity.

It is used to store information related to a student and demonstrate the basic concepts of **Classes and Objects** in Object-Oriented Programming (OOP).

This class acts as a blueprint from which multiple student objects can be created.

---

# 🎯 Purpose of This Class

This class demonstrates:

* ✅ Class Creation
* ✅ Object Creation
* ✅ Instance Variables
* ✅ Methods
* ✅ Real-World Entity Modeling
* ✅ Java Class Structure

---

# 🏗️ Understanding the Student Class

A class represents a blueprint or template.

The `Student` class defines what information every student object should contain.

```text
Student
   ├─ Name
   ├─ Age
   ├─ Roll Number
   └─ Address
```

Whenever a new Student object is created, it receives these properties.

---

# 📦 Properties (Instance Variables)

The Student class contains the following instance variables:

```java
String Name;
int Age;
int Roll_No;
String Address;
```

These variables store information specific to each student object.

---

## 1️⃣ Name

Stores the student's name.

Example:

```text
Asif
John
Sam
Alex
```

---

## 2️⃣ Age

Stores the student's age.

Example:

```text
18
20
21
25
```

---

## 3️⃣ Roll Number

Stores the student's roll number.

Example:

```text
101
102
103
104
```

---

## 4️⃣ Address

Stores the student's residential address.

Example:

```text
Mumbai
Delhi
Pune
Bangalore
```

---

# ⚙️ Behavior (Method)

Objects not only store data but also perform actions.

In this class:

```java
DisplayInfo()
```

represents the behavior of a Student object.

---

## DisplayInfo() Method

This method displays all information stored inside the Student object.

Example:

```java
std1.DisplayInfo();
```

---

### Sample Output

```text
Student Details

Name     : Asif
Age      : 21
Roll No  : 29
Address  : Mumbai
```

---

# 🧠 Understanding Object Creation

The class itself does not store actual data.

Data is stored inside objects created from the class.

---

## Example

```java
Student std1 = new Student();
```

---

### Breakdown

```java
Student
```

Class Name

---

```java
std1
```

Reference Variable

---

```java
new Student()
```

Creates a Student object in memory.

---

# 📋 Example Object

```java
Student std1 = new Student();

std1.Name = "Asif";
std1.Age = 21;
std1.Roll_No = 29;
std1.Address = "Mumbai";
```

---

### Object State

```text
std1
 ├─ Name     = Asif
 ├─ Age      = 21
 ├─ Roll_No  = 29
 └─ Address  = Mumbai
```

---

# 🔄 Multiple Objects from One Class

One class can create multiple objects.

Example:

```java
Student std1 = new Student();
Student std2 = new Student();
Student std3 = new Student();
```

---

### Visual Representation

```text
Student Class
      │
      ├── std1
      ├── std2
      └── std3
```

Each object stores its own independent data.

---

# ⚠️ Why is Student Not Declared Public?

In Java, a source file can contain multiple classes.

However, there is an important rule.

---

## Java Rule

```text
One .java File
        ↓
Only One Public Top-Level Class
```

---

## Invalid Example

```java
public class ClassAndObject {
}

public class Student {
}
```

❌ Compilation Error

Reason:

```text
Two Public Top-Level Classes
In One File
```

---

## Valid Example

```java
public class ClassAndObject {
}

class Student {
}
```

✅ Valid

---

# 📁 If Student Needs to Be Public

Move it into a separate file.

---

## File Structure

```text
Student.java
```

---

## Code

```java
public class Student {
}
```

Now the class can be public.

---

# 🔹 Alternative Approach: Nested Classes

A class can also be declared inside another class.

Such classes are called:

```text
Nested Classes
or
Inner Classes
```

---

## Example

```java
public class Outer {

    public static class Inner {

    }

}
```

---

### Why Does This Work?

Because:

```text
Outer
    ↓
Top-Level Class

Inner
    ↓
Member of Outer
```

The Inner class is not a separate top-level class.

---

# 🔄 Top-Level vs Nested Classes

| Feature                       | Top-Level Class | Nested Class |
| ----------------------------- | --------------- | ------------ |
| Declared Outside Class        | ✅ Yes           | ❌ No         |
| Declared Inside Another Class | ❌ No            | ✅ Yes        |
| Only One Public Per File      | ✅ Yes           | ❌ No         |
| Can Be Private                | ❌ No            | ✅ Yes        |
| Can Be Protected              | ❌ No            | ✅ Yes        |
| Can Be Static                 | ❌ No            | ✅ Yes        |

---

# 📚 Why Nested Classes Are Not Used Here

This example focuses on:

```text
Class
   ↓
Object
   ↓
Data
   ↓
Methods
```

which are beginner-level OOP concepts.

Nested Classes are usually introduced later when learning:

* Advanced OOP
* Inner Classes
* Anonymous Classes
* Lambda Expressions

---

# 🏦 Real-Life Analogy

Think of the Student class as a Student Registration Form.

The form defines:

```text
Name
Age
Roll Number
Address
```

Every new student receives the same form structure.

---

### Example

```text
Student Form
      ↓
Asif
      ↓
Student Object

Student Form
      ↓
John
      ↓
Student Object
```

The blueprint remains the same, but the data changes.

---

# 📌 Key Concepts Demonstrated

### Class

```java
class Student
```

Blueprint for student objects.

---

### Object

```java
std1
```

Actual student entity.

---

### Instance Variables

```java
Name
Age
Roll_No
Address
```

Store student data.

---

### Method

```java
DisplayInfo()
```

Displays student information.

---

### Object Creation

```java
new Student()
```

Creates a student object.

---

### Java Access Rules

```text
One Public Top-Level Class
Per .java File
```

---

# 🎯 Learning Outcome

After studying this class, you should understand:

* What a Class is
* What an Object is
* How Student objects are created
* How Data is stored inside Objects
* How Methods work
* Java's Public Class Rule
* Difference between Top-Level and Nested Classes



---

# ✅ Summary

The `Student` class is a simple blueprint used to create Student objects.

It demonstrates:

* Object-Oriented Programming fundamentals
* Instance Variables
* Methods
* Object Creation
* Java's Public Class Rule
* Introduction to Nested Classes

This class serves as an excellent beginner example for understanding how real-world entities are modeled using Classes and Objects in Java.
