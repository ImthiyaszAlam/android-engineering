# Abstract Classes

## Concept
An `abstract` class cannot be instantiated directly. It can declare abstract methods, which subclasses must implement, and it can also contain normal methods and fields. Use it when related classes share state or behaviour and some steps must be customised.

## Key rules
- `new` on an abstract class is a compile error.
- An abstract method has no body and ends with a semicolon.
- A non-abstract subclass must implement every inherited abstract method.
- An abstract class can have constructors, which subclasses call with `super(...)`.
- An abstract class may contain `final` methods that subclasses cannot change (template method pattern).

## Example
```java
abstract class Shape {
    private final String name;

    protected Shape(String name) {
        this.name = name;
    }

    abstract double area();

    public String info() {
        return name + " with area " + area();
    }
}

class Square extends Shape {
    private final double side;

    Square(double side) {
        super("Square");
        this.side = side;
    }

    @Override
    double area() {
        return side * side;
    }
}
```

## Common pitfalls
- Calling an abstract method from the superclass constructor. The subclass fields are not yet set.
- Using an abstract class when only a contract is needed. An interface is usually better.

## Interview quick check
When would you use a `final` method inside an abstract class?
