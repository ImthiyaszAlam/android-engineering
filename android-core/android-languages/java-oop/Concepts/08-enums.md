# Enums

## Concept
An enum is a special class with a fixed set of instances (constants). Enums can have fields, constructors, methods and abstract methods implemented per constant. They are type-safe and are compared with `==`.

## Key rules
- Each constant is a singleton instance created when the enum class is loaded.
- Enum constructors are implicitly private.
- `values()` returns all constants in declaration order, `valueOf(String)` finds one by name (throws `IllegalArgumentException` if missing), and `ordinal()` returns its position.
- An enum can implement interfaces, and each constant can provide its own body that overrides an abstract method.

## Example
```java
enum Planet {
    EARTH(5.97e24),
    MARS(6.42e23);

    private final double massKg;

    Planet(double massKg) {
        this.massKg = massKg;
    }

    double getMassKg() {
        return massKg;
    }
}
```

## Common pitfalls
- Storing `ordinal()` in a database. Reordering constants breaks the stored data.
- Calling `valueOf` with an unknown name and not handling the exception.
- Using `equals` on enums. `==` is correct and safe.

## Interview quick check
How do you add a different behaviour to each constant of an enum without a long `switch`?
