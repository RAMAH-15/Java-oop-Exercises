Student Roll Number: 202512499

## Q1 (a) - Class vs. Object
- **Class:** A blueprint or template that defines the fields (attributes) and methods (behaviors) for objects of that type. It does not occupy object memory on its own.
- **Object:** A concrete instance of a class created in memory with actual values.
- **Bank Account Example:** `BankAccount` is the class template defining `accountNumber`, `ownerName`, and `balance`. A specific customer account with its own number, owner, and balance is an object of that class.
## Q2 (a) - Constructors and `this` Keyword
- **Constructor:** A special method with the exact same name as the class and no return type, invoked automatically when an object is created with `new` to initialize its fields.
- **`this` Keyword:** Refers to the current object instance, used mainly to distinguish instance fields from constructor or method parameters that share the same name.


## Q3 (a) - Encapsulation and Access Modifiers
- **Encapsulation:** Bundling data (fields) and methods that operate on that data inside a single class while restricting direct external access to protect object state.
- **Getters and Setters:** Public methods (`get...` and `set...`) used to read or update `private` fields safely, allowing validation before changing values.
- **Access Modifiers:** `private` restricts access to inside the same class, `public` allows access from anywhere, and default (no modifier) allows access within the same package.


## Q4 (a) - Inheritance and `super` Keyword
- **Inheritance:** A mechanism where a subclass (child class) acquires fields and methods from a superclass (parent class) using the `extends` keyword to promote code reuse and hierarchical modeling.
- **`super` Keyword:** Used inside a subclass to call the parent class constructor (`super(...)`) or access parent class fields and methods that are overridden or hidden.

## Q5 (a) - Polymorphism, Method Overriding, and Method Overloading
- **Polymorphism:** The ability of one interface or parent type to take many forms, allowing a parent reference to point to different child objects and execute their specific behavior at runtime.
- **Method Overriding:** Defining a method in a subclass with the exact same name, return type, and parameters as a method in its superclass to provide a specialized implementation (runtime polymorphism).
- **Method Overloading:** Defining multiple methods in the same class with the same name but different parameter lists (number, types, or order of parameters) (compile-time polymorphism).
