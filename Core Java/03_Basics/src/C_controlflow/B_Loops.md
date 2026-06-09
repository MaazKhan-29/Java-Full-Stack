# 🔄 Loops in Java

## 📖 Introduction

Loops are used to execute a block of code repeatedly until a specified condition becomes false.

Instead of writing the same statement multiple times, loops allow Java to automate repetition.

Because loops repeat tasks, they are also known as **Iteration Statements**.

---

# 🎯 What Are Loops?

A loop repeatedly executes a block of code as long as a condition remains true.

### Basic Idea

```text
Condition
    │
 True?
    │
   Yes
    │
Execute Block
    │
Check Again
    │
   ...
    │
  False
    │
Exit Loop
```

---

## Example

Without a loop:

```java
System.out.println("Hello");
System.out.println("Hello");
System.out.println("Hello");
System.out.println("Hello");
System.out.println("Hello");
```

---

With a loop:

```java
for(int i = 1; i <= 5; i++){
    System.out.println("Hello");
}
```

Both produce:

```text
Hello
Hello
Hello
Hello
Hello
```

But the loop version is shorter and easier to maintain.

---

# 🌍 Why Are Loops Needed?

Imagine printing:

```text
Hello
```

100 times.

Without loops:

```java
System.out.println("Hello");
System.out.println("Hello");
System.out.println("Hello");
...
```

You would need to write the same statement repeatedly.

---

With loops:

```java
for(int i = 1; i <= 100; i++){
    System.out.println("Hello");
}
```

Only a few lines of code are required.

---

## Benefits of Loops

```text
Less Code

Better Readability

Code Reusability

Easy Maintenance

Automation Of Repetitive Tasks
```

---

# 📂 Types of Loops in Java

Java provides four major looping statements.

```text
Loops
 │
 ├── for Loop
 │
 ├── while Loop
 │
 ├── do-while Loop
 │
 └── Enhanced for-each Loop
```

---

# 🔹 1. for Loop

The **for loop** is used when the number of iterations is known beforehand.

---

## Syntax

```java
for(initialization;
    condition;
    update){

    // Loop Body

}
```

---

## Components

### Initialization

Runs once at the beginning.

```java
int i = 1;
```

---

### Condition

Checked before each iteration.

```java
i <= 5
```

---

### Update

Executed after each iteration.

```java
i++
```

---

# Example

```java
for(int i = 1; i <= 5; i++){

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
5
```

---

## Execution Flow

```text
Initialize i = 1
        │
Check i <= 5
        │
       Yes
        │
 Print i
        │
     i++
        │
Check Again
```

Repeats until:

```text
i > 5
```

---

# 🔹 2. while Loop

The **while loop** is used when the number of iterations is not known in advance.

The loop continues as long as the condition remains true.

---

## Syntax

```java
while(condition){

    // Loop Body

}
```

---

## Example

```java
int i = 1;

while(i <= 5){

    System.out.println(i);

    i++;

}
```

---

## Output

```text
1
2
3
4
5
```

---

## Execution Flow

```text
Check Condition
       │
      Yes
       │
 Execute Body
       │
 Update Value
       │
Check Again
```

---

## Important Rule

If the condition is false initially:

```java
int i = 10;

while(i <= 5){

    System.out.println(i);

}
```

Output:

```text
No Output
```

The loop never executes.

---

# 🔹 3. do-while Loop

The **do-while loop** is similar to the while loop.

The difference is:

```text
Condition Checked After Execution
```

This guarantees at least one execution.

---

## Syntax

```java
do{

    // Loop Body

}
while(condition);
```

---

## Example

```java
int i = 1;

do{

    System.out.println(i);

    i++;

}
while(i <= 5);
```

---

## Output

```text
1
2
3
4
5
```

---

# Key Difference

### while Loop

```text
Condition First
Then Execute
```

---

### do-while Loop

```text
Execute First
Then Check Condition
```

---

## Example

```java
int i = 10;

do{

    System.out.println(i);

}
while(i <= 5);
```

Output:

```text
10
```

Even though the condition is false.

---

# 🔹 4. Enhanced for-each Loop

The Enhanced for loop is used to traverse arrays and collections.

It automatically accesses each element one by one.

---

## Syntax

```java
for(DataType variable : collection){

}
```

---

## Example

```java
int[] numbers = {
    10,
    20,
    30,
    40,
    50
};

for(int number : numbers){

    System.out.println(number);

}
```

---

## Output

```text
10
20
30
40
50
```

---

## How It Works

```text
numbers
 │
 ├── 10
 ├── 20
 ├── 30
 ├── 40
 └── 50

for-each

10
20
30
40
50
```

---

## Advantages

```text
Cleaner Syntax

No Index Management

Less Error-Prone

Easy Array Traversal
```

---

# 🔄 How Loops Work

Every loop follows the same basic cycle.

---

## Step 1

Start Loop

---

## Step 2

Check Condition

---

## Step 3

Execute Loop Body

---

## Step 4

Update Loop Variable

---

## Step 5

Check Condition Again

---

## Step 6

Repeat Until Condition Becomes False

---

## Generic Flow

```text
Start
  │
Initialize
  │
Check Condition
  │
 ┌───────┐
 │ True  │
 └───────┘
      │
 Execute Body
      │
 Update
      │
Check Again
      │
 False
      │
 Exit
```

---

# ⚠ Infinite Loops

An Infinite Loop occurs when the condition never becomes false.

---

## Example

```java
while(true){

    System.out.println("Running");

}
```

---

## Output

```text
Running
Running
Running
Running
...
Forever
```

---

## Why Does It Happen?

Because:

```java
true
```

always remains true.

---

# 🏦 Real-Life Analogy

Imagine climbing stairs.

---

### Start

```text
Step = 1
```

---

### Condition

```text
Step <= 10
```

---

### Action

```text
Climb One Step
```

---

### Update

```text
Step++
```

---

### Repeat

Continue until:

```text
Step > 10
```

Then stop.

This is exactly how loops work.

---

# 📊 Comparison of Loops

| Loop     | Best Use Case                 |
| -------- | ----------------------------- |
| for      | Number of iterations known    |
| while    | Condition-based repetition    |
| do-while | Must execute at least once    |
| for-each | Traversing arrays/collections |

---

# 📌 Key Concepts Covered

### for Loop

```java
for(...){

}
```

Known iterations.

---

### while Loop

```java
while(...){

}
```

Condition-controlled repetition.

---

### do-while Loop

```java
do{

}
while(...);
```

Executes at least once.

---

### for-each Loop

```java
for(item : collection){

}
```

Traverses collections and arrays.

---

### Infinite Loop

```java
while(true){

}
```

Never terminates.

---

# 🎯 Learning Outcome

After studying this topic, you should understand:

* What loops are
* Why loops are needed
* How iteration works
* How the for loop works
* How the while loop works
* How the do-while loop works
* How the enhanced for-each loop works
* The differences between various loops
* How infinite loops occur

---

# 🧠 Learning Progression

```text
Variables
    ↓
Operators
    ↓
Conditions
    ↓
Decision Making
    ↓
Loops
    ↓
for Loop
    ↓
while Loop
    ↓
do-while Loop
    ↓
for-each Loop
```

Loops are one of the most powerful programming tools because they allow programs to perform repetitive tasks efficiently.

---

# ✅ Summary

Loops are used to execute a block of code repeatedly until a condition becomes false.

Java provides four main loops:

```text
for

while

do-while

for-each
```

These loops help:

* Reduce code duplication
* Automate repetitive tasks
* Improve maintainability
* Process large amounts of data efficiently

Understanding loops is essential because almost every real-world Java application uses iteration in some form.
