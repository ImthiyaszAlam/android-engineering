# Classes and Constructors

## Concept
A class is a blueprint for objects. A constructor initialises a new object. A class can have several constructors with different parameter lists (overloading), and one constructor can call another with `this(...)`.

## Key rules
- A constructor has the same name as the class and no return type.
- If you write no constructor, Java provides a default no-argument constructor. Writing any constructor removes that default.
- `this(...)` must be the first statement in a constructor and delegates to another constructor of the same class.
- `super(...)` must be the first statement and calls the superclass constructor. If you omit it, Java calls `super()` automatically.
- Fields marked `final` must be assigned exactly once in every constructor.

## Example
```java
class Person {
    private final String name;
    private int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    Person(String name) {
        this(name, 0);
    }
}
```

## Common pitfalls
- Adding a constructor with arguments and then calling `new Person()` with no arguments. The compiler error appears because the default constructor is gone.
- Forgetting that `this.name = name` is required when parameter and field have the same name.
- Calling an overridable method from a constructor (covered in topic 12).

## Interview quick check
What is the difference between a constructor and a method that happens to be named like the class?
