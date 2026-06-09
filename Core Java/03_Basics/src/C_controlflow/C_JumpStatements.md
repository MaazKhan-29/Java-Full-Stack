# ⏭️ Jump Statements in Java

## 📖 Introduction

Jump Statements are used to alter the normal flow of program execution.

Normally, Java executes statements sequentially from top to bottom. However, there are situations where we need to:

* Exit a loop immediately
* Skip a particular iteration
* Improve performance by avoiding unnecessary execution
* Control loop behavior dynamically

For these situations, Java provides **Jump Statements**.

---

# 🎯 What Are Jump Statements?

Jump Statements transfer program control from one point to another.

Instead of following the normal execution sequence, they allow Java to "jump" to a different part of the program.

---

## Basic Idea

```text
Normal Flow

Statement 1
     ↓
Statement 2
     ↓
Statement 3
     ↓
Statement 4
```

With Jump Statements:

```text
Statement 1
     ↓
Statement 2
     ↓
Jump
     ↓
Statement 4
```

Some code is skipped or execution ends early.

---

# 🌍 Why Are Jump Statements Needed?

In real-world applications, we often need to:

✅ Stop searching when data is found

✅ Exit a menu system

✅ Skip invalid inputs

✅ Ignore unwanted values

✅ Improve execution speed

---

## Real-Life Example

Imagine searching for a friend in a classroom.

Without a jump statement:

```text
Check Student 1
Check Student 2
Check Student 3
...
Check Student 100
```

Even after finding your friend, you continue searching.

---

With a jump statement:

```text
Check Student 1
Check Student 2
Friend Found
STOP
```

This saves time and resources.

---

# 📂 Types of Jump Statements

Java provides two primary Jump Statements.

```text
Jump Statements
        │
        ├── break
        │
        └── continue
```

---

# 🔹 1. break Statement

The **break statement** immediately terminates a loop or switch statement.

Once Java encounters a break statement:

```text
Loop Ends Immediately
```

and control moves outside the loop.

---

## Syntax

```java
break;
```

---

# Example: break Statement

```java
for(int i = 1; i <= 10; i++){

    if(i == 5){
        break;
    }

    System.out.println(i);
}
```

---

## Output

```text
1
2
3
4
```

---

## What Happens Internally?

### Iteration 1

```text
i = 1
Print 1
```

---

### Iteration 2

```text
i = 2
Print 2
```

---

### Iteration 3

```text
i = 3
Print 3
```

---

### Iteration 4

```text
i = 4
Print 4
```

---

### Iteration 5

```text
i = 5
break executes
```

Loop terminates immediately.

---

## Flow Diagram

```text
i = 1
  ↓
Print
  ↓
i++
  ↓
i == 5 ?
  │
 No
  │
Repeat
  │
 Yes
  │
break
  │
Exit Loop
```

---

# 🔹 Common Use Cases of break

## Searching

```java
for(int num : numbers){

    if(num == target){
        break;
    }

}
```

Stop searching once the target is found.

---

## Menu Systems

```java
switch(choice){

    case 4:
        break;

}
```

Exit the current case.

---

## Infinite Loops

```java
while(true){

    if(condition){
        break;
    }

}
```

Used to safely terminate an infinite loop.

---

# 🔹 2. continue Statement

The **continue statement** skips the remaining code of the current iteration and immediately moves to the next iteration.

Unlike break:

```text
continue does NOT terminate the loop.
```

It only skips the current iteration.

---

## Syntax

```java
continue;
```

---

# Example: continue Statement

```java
for(int i = 1; i <= 5; i++){

    if(i == 3){
        continue;
    }

    System.out.println(i);
}
```

---

## Output

```text
1
2
4
5
```

Notice:

```text
3 is skipped
```

but the loop continues.

---

## What Happens Internally?

### Iteration 1

```text
i = 1
Print 1
```

---

### Iteration 2

```text
i = 2
Print 2
```

---

### Iteration 3

```text
i = 3
continue executes
```

Remaining statements are skipped.

---

### Iteration 4

```text
i = 4
Print 4
```

---

### Iteration 5

```text
i = 5
Print 5
```

---

# Flow Diagram

```text
Check Condition
       │
      Yes
       │
i == 3 ?
   │
 ┌─┴─┐
 │Yes│
 └─┬─┘
   │
continue
   │
Next Iteration

Otherwise

Print Value
   │
Next Iteration
```

---

# 🔹 Common Use Cases of continue

## Skip Invalid Data

```java
for(int age : ages){

    if(age < 0){
        continue;
    }

    System.out.println(age);
}
```

Negative values are ignored.

---

## Skip Even Numbers

```java
for(int i = 1; i <= 10; i++){

    if(i % 2 == 0){
        continue;
    }

    System.out.println(i);
}
```

Output:

```text
1
3
5
7
9
```

---

## Skip Empty Inputs

```java
if(name.isEmpty()){
    continue;
}
```

Useful in data processing.

---

# 📊 Difference Between break and continue

| Feature                       | break             | continue               |
| ----------------------------- | ----------------- | ---------------------- |
| Purpose                       | Exit Loop         | Skip Current Iteration |
| Loop Ends?                    | ✅ Yes             | ❌ No                   |
| Remaining Iterations Execute? | ❌ No              | ✅ Yes                  |
| Common Use                    | Search, Exit Menu | Ignore Invalid Data    |

---

## Visual Comparison

### break

```text
1
2
3
4
STOP
```

Loop terminates completely.

---

### continue

```text
1
2
(skip 3)
4
5
```

Loop continues after skipping one iteration.

---

# 🔄 break vs continue Flow

## break

```text
Loop
  ↓
Condition Met
  ↓
break
  ↓
Exit Loop
```

---

## continue

```text
Loop
  ↓
Condition Met
  ↓
continue
  ↓
Skip Current Iteration
  ↓
Next Iteration
```

---

# 🏦 Real-Life Analogy

Imagine a teacher checking attendance.

---

## break Example

Teacher is searching for one specific student.

```text
Student 1
Student 2
Student 3
Target Found
STOP Searching
```

This behaves like:

```java
break;
```

---

## continue Example

Teacher skips absent students.

```text
Student 1 → Present
Student 2 → Present
Student 3 → Absent (Skip)
Student 4 → Present
Student 5 → Present
```

This behaves like:

```java
continue;
```

---

# ⚠ Common Beginner Mistake

Many beginners think:

```java
continue;
```

ends the loop.

This is incorrect.

---

### Example

```java
for(int i = 1; i <= 5; i++){

    if(i == 3){
        continue;
    }

    System.out.println(i);
}
```

Output:

```text
1
2
4
5
```

The loop still continues.

---

# 📌 Key Concepts Covered

### break

```java
break;
```

Immediately exits the loop.

---

### continue

```java
continue;
```

Skips the current iteration.

---

### Loop Control

```text
Normal Flow
     ↓
Jump Statement
     ↓
Modified Flow
```

---

### Performance Improvement

```text
Avoid Unnecessary Execution
```

---

# 🎯 Learning Outcome

After studying this topic, you should understand:

* What Jump Statements are
* Why they are needed
* How break works
* How continue works
* The difference between break and continue
* Where these statements are commonly used
* How they affect loop execution
* How they improve program efficiency

---

# 🧠 Learning Progression

```text
Variables
    ↓
Operators
    ↓
Decision Making
    ↓
Loops
    ↓
Loop Control
    ↓
Jump Statements
    ↓
break
    ↓
continue
```

Jump Statements provide additional control over loop execution and are commonly used in real-world Java programs.

---

# ✅ Summary

Jump Statements are used to alter the normal flow of program execution.

Java provides two primary Jump Statements:

```text
break
continue
```

### break

```java
break;
```

* Terminates the loop immediately
* Transfers control outside the loop

---

### continue

```java
continue;
```

* Skips the current iteration
* Continues with the next iteration

These statements are powerful tools for controlling loops, improving efficiency, and writing cleaner Java programs.
