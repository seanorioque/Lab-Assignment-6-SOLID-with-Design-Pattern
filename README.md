# NEU Library System — SOLID + Factory Pattern

## Problem 

<p>The NEU Library offers a variety of resources, including books, theses, capstones, internet access, journals, and newspapers.
   Currently, the Student object has methods like borrowBook(), borrowJournal() with a parameter of title, which directly depend 
   on specific resource types.To adhere to the Dependency Inversion Principle (DIP) and ensure flexibility for future changes 
   (such as introducing audio books or e-journals), we need to refactor the program while maintaining SOLID principles. The goal
   is to create a robust system that can seamlessly accommodate new resource types in the future.
</p>

## Solution
Refactor using **SOLID principles** and the **Factory Design Pattern**.

---

## Design Pattern Used: Factory Pattern
`LibraryResourceFactory.create(type, title)` centralizes object creation.  
`Student` never calls `new Book()` or `new Journal()` — it only knows `LibraryResource`.

---

## SOLID Application

| Principle | How |
|-----------|-----|
| **SRP** | `Student` only borrows/returns. Each resource class only manages its own state. |
| **OCP** | Add `AudioBook` by creating a new class + one `case` in the factory. `Student` is never modified. |
| **LSP** | `Book`, `Journal`, `AudioBook` are all substitutable wherever `LibraryResource` is expected. |
| **ISP** | `LibraryResource` only has methods every resource actually needs. |
| **DIP** | `Student` depends on `LibraryResource` (interface), not on `Book` or `Journal` (concrete classes). |


## UML Class Diagram
![alt text](Solid-With-Design-Pattern.jpeg)

## Output

```
=== Borrow Resources ===
Anna is borrowing -> [Book] "Clean Code" borrowed successfully.
Anna is borrowing -> [Journal] "IEEE Transactions" borrowed successfully.
Anna is borrowing -> [AudioBook] "Atomic Habits" borrowed successfully.

=== Duplicate Borrow ===
Anna is borrowing -> [Book] "Clean Code" is already borrowed.

=== Return Resources ===
Anna is returning -> [Book] "Clean Code" returned. Thank you!
Anna is returning -> [Journal] "IEEE Transactions" returned. Thank you!

=== Borrow Again After Return ===
Anna is borrowing -> [Book] "Clean Code" borrowed successfully.
```
