Student Roll Number: 202512499

## Q1 (a) - Class vs. Object
- **Class:** A blueprint or template that defines the fields (attributes) and methods (behaviors) for objects of that type. It does not occupy object memory on its own.
- **Object:** A concrete instance of a class created in memory with actual values.
- **Bank Account Example:** `BankAccount` is the class template defining `accountNumber`, `ownerName`, and `balance`. A specific customer account with its own number, owner, and balance is an object of that class.
## Q2 (a) - Constructors and `this` Keyword
- **Constructor:** A special method with the exact same name as the class and no return type, invoked automatically when an object is created with `new` to initialize its fields.
- **`this` Keyword:** Refers to the current object instance, used mainly to distinguish instance fields from constructor or method parameters that share the same name.
