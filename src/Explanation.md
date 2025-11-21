*Single Responsibility Principle (SRP)*
-
->A class should have one reason to change. Keep each class focused on a single responsibility.

**Why it matters**
-
->If a class does multiple things (validation + persistence + business logic + I/O), changes in any of those concerns force edits to the same class — bugs, merge conflicts, and poor testability.



*Open/Closed Principle (OCP)*
-
-> Classes should be open for extension but closed for modification.

*Interface Segregation Principle (ISP)*
-
-> Don’t force classes to implement methods they don’t need.

*Dependency Inversion Principle (DIP)*
-
-> High-level modules should depend on abstractions, not concrete classes.

*LSP (Liskov Substitution Principle)
-
-> Objects of a superclass should be replaceable with objects of its subclass without breaking the application.”

-> If class B extends A, you should be able to pass B wherever A is expected, and your program should behave correctly — no bugs, no surprises.