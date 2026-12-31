Practical Task – Lecture 3

Comparison of Inheritance, Composition and Aggregation

| Criteria | Inheritance | Composition | Aggregation |
|---|---|---|---|
| Relationship | IS-A | HAS-A (owns) | HAS-A (uses) |
| Meaning | One class inherits from another class | One object owns another object | Objects are connected but independent |
| Dependency | Class hierarchy | Strong | Weak |
| Implementation | extends | Object created inside a class | Object passed from outside |
| Example | Student and Person | Student and GradeBook | Student and University |
| Advantage | Code reuse | Strong ownership | Flexibility |

Inheritance: Student inherits methods from Person.

Composition: Each Student has its own GradeBook.

Aggregation: University can exist independently of Student.