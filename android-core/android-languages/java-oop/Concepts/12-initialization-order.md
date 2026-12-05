# Initialisation Order

## Concept
Java initialises a class in a defined order: static fields and static blocks run once when the class is first loaded. For each object, the superclass constructor runs first, then instance field initialisers and instance initialiser blocks in textual order, then the rest of the constructor body.

## Key rules
- Static initialisers run once per class, in textual order.
- Instance initialisers run before the constructor body, and after `super(...)` returns.
- The superclass is fully initialised before the subclass starts.
- Calling an overridable method from a superclass constructor can see subclass fields that are still at their default values (`null`, `0`, `false`).

## Example
```java
class Parent {
    Parent() {
        System.out.println("Parent constructor");
        describe();
    }

    void describe() {
        System.out.println("Parent describe");
    }
}

class Child extends Parent {
    private String name = "child-name";

    Child() {
        System.out.println("Child constructor");
    }

    @Override
    void describe() {
        System.out.println("Child describe: " + name);
    }
}
```
`new Child()` prints `Parent constructor`, then `Child describe: null`, then `Child constructor`.

## Common pitfalls
- Relying on field initialisers that run after the superclass constructor.
- Forgetting that a `final` field must be assigned in every constructor.
- Creating circular static initialisation between classes.

## Interview quick check
What is printed by `new Child()` in the example above, and why?
