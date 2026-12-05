# Interfaces

## Concept
An interface defines a contract: methods a class must provide. A class can implement several interfaces, which is how Java gives multiple types to one object. Since Java 8, interfaces can have `default` and `static` methods with bodies. Since Java 9, they can have `private` methods.

## Key rules
- Interface fields are implicitly `public static final` constants.
- Interface methods are implicitly `public` and abstract unless marked `default`, `static` or `private`.
- A class implements interfaces with `implements` and may extend only one class.
- If two interfaces provide the same default method, the implementing class must override it. It can call one with `Interface.super.method()`.

## Example
```java
interface Clickable {
    void click();

    default String hint() {
        return "Tap to activate";
    }
}

class Button implements Clickable {
    @Override
    public void click() {
        System.out.println("Button clicked");
    }
}
```

## Common pitfalls
- Expecting an interface field to be a normal instance field. It is a constant.
- Forgetting `public` on an implementing method. The override becomes package-private and fails to compile.
- Two default methods with the same signature and no override.

## Interview quick check
How does an interface default method differ from an abstract class method when you add it to an existing API?
