# 📚 Logical Operators in Java

## 🔹 What Are Logical Operators?

Logical Operators are used to combine or manipulate boolean expressions (`true` or `false` values).

The result of every logical operation is always:

```text
true
false
```

Logical Operators are commonly used in:

* `if` statements
* `if-else` statements
* Loops
* Decision Making
* Validation Checks

### Example

```java
boolean isAdult = true;
boolean hasLicense = true;
```

Here:

* `isAdult` and `hasLicense` → Operands
* `&&` → Logical Operator

---

# 1️⃣ Logical AND Operator (`&&`)

## Purpose

Returns `true` only when **both conditions are true**.

## Syntax

```java
condition1 && condition2
```

## Example

```java
(10 > 5) && (20 > 10)
```

## Output

```text
true
```

## Truth Table

| Condition 1 | Condition 2 | Result |
| ----------- | ----------- | ------ |
| true        | true        | true   |
| true        | false       | false  |
| false       | true        | false  |
| false       | false       | false  |

### Real-Life Example

```java
boolean isAdult = true;
boolean hasLicense = true;

if(isAdult && hasLicense){
    System.out.println("Can Drive");
}
```

Both conditions must be true.

---

# 2️⃣ Logical OR Operator (`||`)

## Purpose

Returns `true` if **at least one condition is true**.

## Syntax

```java
condition1 || condition2
```

## Example

```java
(10 > 5) || (20 < 10)
```

## Output

```text
true
```

## Truth Table

| Condition 1 | Condition 2 | Result |
| ----------- | ----------- | ------ |
| true        | true        | true   |
| true        | false       | true   |
| false       | true        | true   |
| false       | false       | false  |

### Real-Life Example

```java
boolean admin = false;
boolean moderator = true;

if(admin || moderator){
    System.out.println("Access Granted");
}
```

Only one condition needs to be true.

---

# 3️⃣ Logical NOT Operator (`!`)

## Purpose

Reverses the boolean value.

## Syntax

```java
!condition
```

## Example

```java
!(10 > 5)
```

## Output

```text
false
```

## Truth Table

| Condition | Result |
| --------- | ------ |
| true      | false  |
| false     | true   |

### Real-Life Example

```java
boolean accountBlocked = false;

if(!accountBlocked){
    System.out.println("Login Allowed");
}
```

The NOT operator reverses the value.

---

# ⚡ Short-Circuit Evaluation

Java uses **Short-Circuit Evaluation** with `&&` and `||`.

This improves performance because Java avoids evaluating unnecessary conditions.

---

## AND Operator (`&&`)

If the first condition is `false`, Java does not evaluate the second condition.

### Example

```java
false && someMethod()
```

Since the first condition is already `false`, the result can never become `true`.

Therefore:

```text
Second Condition Not Executed
```

---

## OR Operator (`||`)

If the first condition is `true`, Java does not evaluate the second condition.

### Example

```java
true || someMethod()
```

Since the first condition is already `true`, the result can never become `false`.

Therefore:

```text
Second Condition Not Executed
```

---

# 📊 Summary Table

| Operator | Name        | Purpose                               |            |                                        |
| -------- | ----------- | ------------------------------------- | ---------- | -------------------------------------- |
| `&&`     | Logical AND | True only if both conditions are true |            |                                        |
| `        |             | `                                     | Logical OR | True if at least one condition is true |
| `!`      | Logical NOT | Reverses a boolean value              |            |                                        |

---

# 💡 Applications of Logical Operators

Logical Operators are widely used in:

* Age Verification
* Login Systems
* Banking Applications
* Eligibility Checking
* Access Control
* Security Validation
* Decision Making
* Loops and Conditions

---

# 🏦 Real-Life Examples

## Driving Eligibility

```java
age >= 18 && hasLicense
```

A person must be an adult **and** have a license.

---

## Website Access

```java
isAdmin || isModerator
```

Admins and moderators are allowed access.

---

## Account Status Check

```java
!isBlocked
```

User can continue only if the account is not blocked.

---

# 🎯 Learning Outcome

After studying this topic, you should understand:

* What Logical Operators are.
* How `&&`, `||`, and `!` work.
* Truth Tables for Logical Operators.
* Short-Circuit Evaluation.
* Real-world use cases of Logical Operators.
* How Logical Operators are used in conditions and decision-making.



---

# ✅ Summary

Logical Operators are used to combine or manipulate boolean expressions in Java. They always return a boolean value (`true` or `false`).

Java provides three Logical Operators:

```text
&&  → Logical AND
||  → Logical OR
!   → Logical NOT
```

These operators are essential for creating complex conditions and form the foundation of decision-making logic in Java programs.
