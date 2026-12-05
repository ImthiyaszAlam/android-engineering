# Inheritance and Override

## Concept
A subclass extends a superclass with the `extends` keyword and inherits its non-private members. A subclass can replace an inherited method with `@Override`. Java allows only one superclass per class.

## Key rules
- Every method is overridable by default, except `final`, `static` and `private` ones.
- `@Override` asks the compiler to check that you really override something.
- `super.method()` calls the superclass version.
- The overriding method cannot be less accessible than the one it overrides.
- Fields are not overridden. They are hidden, and the static type decides which field is used.

## Example
```java
class Vehicle {
    protected final int wheels;

    Vehicle(int wheels) {
        this.wheels = wheels;
    }

    public String describe() {
        return "Vehicle with " + wheels + " wheels";
    }
}

class Car extends Vehicle {
    Car() {
        super(4);
    }

    @Override
    public String describe() {
        return "Car: " + super.describe();
    }
}
```

## Common pitfalls
- Forgetting `@Override` and accidentally creating an overload with a different parameter list.
- Writing `final` on a method that you later need to override in a subclass.
- Expecting a field in the subclass to replace the superclass field. It only hides it.

## Interview quick check
What happens if a subclass method has the same name as the superclass method but a different parameter list?
