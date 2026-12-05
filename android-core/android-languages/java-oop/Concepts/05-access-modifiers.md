# Access Modifiers

## Concept
Access modifiers control which code can use a class, field or method. Java has four levels: `private`, package-private (no keyword), `protected` and `public`.

## Key rules
- `private`: visible only inside the same top-level class.
- package-private (default): visible inside the same package.
- `protected`: visible inside the same package and to subclasses in other packages.
- `public`: visible everywhere.
- An overriding method cannot reduce visibility. Overriding a `public` method with a package-private one is a compile error.
- A top-level class can only be `public` or package-private.

## Example
```java
public class BankAccount {
    private int balance;

    public void deposit(int amount) {
        if (isValid(amount)) {
            balance += amount;
        }
    }

    private boolean isValid(int amount) {
        return amount > 0;
    }
}
```

## Common pitfalls
- Making fields `public` for convenience. This breaks encapsulation and makes invariants hard to protect.
- Expecting `protected` to restrict access to the subclass only. Package members can also access it.
- Changing a method's visibility in an override.

## Interview quick check
Why is package-private access useful for classes that are internal to a library?
