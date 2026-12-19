# Core Java & OOP — Interview Q&A (Chapter 4: Q33–Q44)

Source: *Java Backend Developer — Short Answer Handbook*

---

### Q33. Explain the four pillars of Object-Oriented Programming (OOP) with practical examples.

Encapsulation keeps state and the operations that protect it together; abstraction exposes essential behaviour while hiding implementation details. Inheritance lets a subtype reuse or specialize behaviour from a parent type.

Polymorphism allows code to work through a common interface while runtime implementations vary. For example, an `OrderService` can depend on a `PaymentProcessor` interface and invoke different payment implementations without knowing their internal details.

---

### Q34. What is the difference between abstraction and encapsulation?

Abstraction focuses on what an object exposes and hides unnecessary implementation details. An interface such as `PaymentGateway` defines operations without exposing how a provider processes a payment.

Encapsulation protects internal state and controls how it changes, usually through private fields and validated methods. Abstraction simplifies use; encapsulation protects correctness and invariants.

---

### Q35. What is the difference between an abstract class and an interface?

An abstract class can hold instance state, constructors and both abstract and concrete methods, and a class can extend only one class. It is useful when related types share implementation and state.

An interface defines a contract and supports multiple implementation inheritance. Modern interfaces can also contain default, static and private methods, but they do not replace an abstract base class when shared instance state is needed.

---

### Q36. Why were default and private methods introduced in Java interfaces?

Default methods allow interfaces to evolve by adding behaviour without forcing every existing implementation to add a method immediately. This was especially important for library evolution, such as adding methods to collection interfaces.

Private interface methods let default or static methods share internal helper logic without exposing that helper as part of the public contract. They are implementation details of the interface.

---

### Q37. What is the difference between `==` and `equals()`? Explain the `equals()` and `hashCode()` contract.

For object references, `==` checks whether both references point to the same object, while `equals()` checks logical equality as defined by the class. Primitive `==` compares values.

If two objects are equal according to `equals()`, they must return the same `hashCode`. Unequal objects may share a hash code. Correct implementations should be consistent, symmetric, transitive and handle null safely; this contract is essential for hash-based collections.

---

### Q38. Why is `String` immutable in Java? Explain String Pool.

String immutability makes strings safe to share, supports stable hash codes and helps with security-sensitive values such as class names and configuration keys. It also allows the runtime to reuse string instances.

The String Pool stores canonical string literals and interned strings. A literal may reuse an existing pooled object, while `new String("text")` explicitly creates a distinct `String` object, even if its content matches a pooled value.

---

### Q39. What is the difference between `String`, `StringBuilder` and `StringBuffer`?

`String` is immutable, so operations that appear to modify it create another `String`. `StringBuilder` is mutable and generally preferred for repeated concatenation within one thread.

`StringBuffer` is also mutable but synchronizes its methods, which can add overhead. For most local string-building tasks I use `StringBuilder`; I use `StringBuffer` only when its synchronized behaviour is specifically required.

---

### Q40. How many objects are created, and what are the results of these comparisons?

```java
String s1 = "abc";
String s2 = new String("abc");
String s3 = new String("xyz");
String s4 = s2;
String s5 = s1;
System.out.println(s4 == s2);
System.out.println(s2.equals(s1));
```

Assuming the literals are not already in the pool, the literals `"abc"` and `"xyz"` create or reuse two pooled `String` objects. The two `new String` expressions create two additional heap `String` objects, so there are four distinct `String` objects in the simple fresh-pool scenario.

`s4` and `s2` refer to the same object, so the first output is `true`. `s2` and `s1` have equal contents, so `equals()` returns `true` for the second output. The exact number of newly allocated pooled objects can differ if those literals were already interned.

---

### Q41. How would you create a custom immutable class? Is Java Record immutable?

I make the class `final` where appropriate, keep fields `private` and `final`, initialize all state in the constructor, expose no mutators and defensively copy mutable inputs and outputs. I also ensure referenced objects cannot mutate the class's observable state.

Records are shallowly immutable: their component fields are `final`, but a component can reference a mutable object such as a `List`. A record containing a mutable collection may still expose mutable state unless it copies or wraps that collection.

---

### Q42. What is the difference between checked and unchecked exceptions? Explain `throw`, `throws` and `try-with-resources`.

Checked exceptions must be caught or declared by the compiler; unchecked exceptions are `RuntimeException` subclasses and do not have that compile-time requirement. Checked exceptions often represent recoverable conditions, while unchecked exceptions commonly indicate programming or validation failures.

`throw` raises an exception instance; `throws` declares possible exceptions in a method signature. Try-with-resources automatically closes `AutoCloseable` resources, including when an exception occurs, reducing resource leaks.

---

### Q43. In which situations might the `finally` block not execute?

A `finally` block normally executes when control leaves the associated `try/catch`, including when an exception is thrown or a return is attempted. It may not execute if the Java Virtual Machine (JVM) or process terminates abruptly.

Examples include `Runtime.halt()`, a forced process kill, power loss or a fatal runtime crash. It is also possible for the process never to reach the block because execution is stuck indefinitely. I never rely on `finally` as a substitute for durable cleanup.

---

### Q44. What are Functional Interfaces, Lambda Expressions, `Predicate`, `Consumer`, `Supplier` and `Function`?

A functional interface has exactly one abstract method and can be implemented with a lambda expression or method reference. It allows behaviour to be passed as data.

`Predicate` tests a value and returns `boolean`; `Consumer` accepts a value and returns no result; `Supplier` provides a value without input; `Function` transforms a `T` into an `R`. These interfaces support concise callbacks and Stream Application Programming Interface (API) operations.
