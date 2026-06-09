# 🔀 Decision Making in Java

## 📖 Introduction

Decision Making is a fundamental part of programming that allows a program to choose between different execution paths based on conditions.

Without decision making, a program would execute every statement sequentially from top to bottom without considering different situations.

Decision Making enables programs to:

* Make choices
* Perform validations
* Execute different actions based on input
* Simulate real-world decision processes

---

# 🎯 What is Decision Making?

Decision Making is the process of evaluating a condition and executing a specific block of code depending on whether the condition is **true** or **false**.

### Basic Idea

```text
Condition
    │
 ┌──┴──┐
 │     │
True  False
 │     │
Execute Skip / Execute Other Block
```

---

## Example

```java
int age = 20;

if(age >= 18){
    System.out.println("Eligible to Vote");
}
```

### Output

```text
Eligible to Vote
```

Since the condition is true, the code inside the `if` block executes.

---

# 🌍 Why Decision Making is Needed?

Real-world applications constantly make decisions.

Examples:

```text
Login Validation

ATM Withdrawals

Online Shopping Discounts

Bank Transactions

Voting Eligibility

Student Grade Calculation

Admission Systems

Seat Booking Applications
```

Without decision making:

```text
Every Statement Would Execute
Regardless Of The Situation
```

which would make programs useless.

---

# 📂 Types of Decision Making Statements

Java provides five major decision-making statements.

```text
Decision Making Statements
           │
 ┌─────────┼─────────┐
 │         │         │
if      if-else   switch
 │
else-if Ladder
 │
Nested if
```

---

# 🔹 1. if Statement

The simplest decision-making statement.

It executes a block of code only when a condition is true.

---

## Syntax

```java
if(condition){
    // Code To Execute
}
```

---

## Example

```java
int age = 20;

if(age >= 18){
    System.out.println("Eligible to Vote");
}
```

---

## Flow

```text
Condition
    │
 True?
    │
  Yes
    │
Execute Block
```

---

## Output

```text
Eligible to Vote
```

---

## Important Observation

If the condition becomes false:

```java
int age = 15;

if(age >= 18){
    System.out.println("Eligible to Vote");
}
```

Output:

```text
(No Output)
```

The block is skipped.

---

# 🔹 2. if-else Statement

Used when there are two possible outcomes.

One block executes if the condition is true.

Another block executes if the condition is false.

---

## Syntax

```java
if(condition){
    // True Block
}
else{
    // False Block
}
```

---

## Example

```java
int marks = 35;

if(marks >= 40){
    System.out.println("Pass");
}
else{
    System.out.println("Fail");
}
```

---

## Output

```text
Fail
```

---

## Flow

```text
Condition
    │
 ┌──┴──┐
 │     │
True  False
 │     │
Pass  Fail
```

---

# 🔹 3. else-if Ladder

Used when multiple conditions must be checked.

Java evaluates conditions from top to bottom.

The first matching condition executes.

Remaining conditions are ignored.

---

## Syntax

```java
if(condition1){

}
else if(condition2){

}
else if(condition3){

}
else{

}
```

---

## Example

```java
int marks = 85;

if(marks >= 90){
    System.out.println("Grade A");
}
else if(marks >= 75){
    System.out.println("Grade B");
}
else{
    System.out.println("Grade C");
}
```

---

## Output

```text
Grade B
```

---

## Flow

```text
Marks = 85

marks >= 90 ?
      │
     No
      │
marks >= 75 ?
      │
     Yes
      │
 Grade B
```

---

## Important Rule

Only one block executes.

Once a matching condition is found:

```text
Remaining Conditions Are Ignored
```

---

# 🔹 4. Nested if

A Nested if means an `if` statement inside another `if`.

Used when multiple conditions depend on each other.

---

## Syntax

```java
if(condition1){

    if(condition2){

    }

}
```

---

## Example

```java
boolean usernameCorrect = true;
boolean passwordCorrect = true;

if(usernameCorrect){

    if(passwordCorrect){

        System.out.println("Login Successful");

    }

}
```

---

## Output

```text
Login Successful
```

---

## Flow

```text
Username Correct?
        │
       Yes
        │
Password Correct?
        │
       Yes
        │
Login Successful
```

---

## Real-World Use Case

```text
ATM Login

Username Verification
        ↓
Password Verification
        ↓
Access Account
```

---

# 🔹 5. switch Statement

Used when a variable can have many possible values.

Instead of writing multiple `if-else` statements, a switch can make code cleaner.

---

## Modern Syntax (Java 14+)

```java
switch(variable){

    case value1 -> statement;

    case value2 -> statement;

}
```

---

## Example

```java
int day = 2;

switch(day){

    case 1 -> System.out.println("Monday");

    case 2 -> System.out.println("Tuesday");

}
```

---

## Output

```text
Tuesday
```

---

## Flow

```text
day = 2
   │
   ▼
switch(day)
   │
case 2
   │
Tuesday
```

---

# 🔄 How Decision Making Works

Every decision-making statement follows the same basic process.

---

## Step 1

Evaluate a condition.

```java
age >= 18
```

---

## Step 2

Check the result.

```text
True

or

False
```

---

## Step 3

Execute the appropriate block.

```text
True  → Execute One Block

False → Execute Another Block
```

---

# 🏦 Real-Life Analogy

Imagine a security guard at a movie theater.

---

## Rule

```text
Age >= 18
```

---

## Decision

```text
Condition True
      ↓
Allow Entry

Condition False
      ↓
Deny Entry
```

The guard makes a decision based on a condition.

Java works exactly the same way.

---

# 📊 Comparison of Decision Statements

| Statement      | Purpose                                   |
| -------------- | ----------------------------------------- |
| if             | Execute code when condition is true       |
| if-else        | Choose between two options                |
| else-if Ladder | Choose among multiple options             |
| Nested if      | Check dependent conditions                |
| switch         | Select one option from many fixed choices |

---

# 📌 Key Concepts Covered

### if Statement

```java
if(condition){
}
```

Executes only when true.

---

### if-else Statement

```java
if(condition){
}
else{
}
```

Chooses between two blocks.

---

### else-if Ladder

```java
if(...)
else if(...)
else
```

Used for multiple conditions.

---

### Nested if

```java
if(...){

    if(...){

    }

}
```

Condition inside another condition.

---

### switch Statement

```java
switch(value){

}
```

Used for multiple fixed choices.

---

# 🎯 Learning Outcome

After studying this topic, you should understand:

* What Decision Making is
* Why Decision Making is necessary
* How conditions are evaluated
* How `if` statements work
* How `if-else` statements work
* How `else-if` ladders work
* How Nested `if` statements work
* How `switch` statements work
* When to use each decision-making statement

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
if
    ↓
if-else
    ↓
else-if
    ↓
Nested if
    ↓
switch
```

Decision Making is one of the most important concepts in programming because it enables programs to behave differently based on different situations.

---

# ✅ Summary

Decision Making allows Java programs to choose different execution paths based on conditions.

Java provides:

```text
if

if-else

else-if Ladder

Nested if

switch
```

These statements help programs:

* Make decisions
* Validate input
* Control execution flow
* Simulate real-world logic

Without Decision Making, programs would execute every statement sequentially and would not be able to respond intelligently to different situations.
