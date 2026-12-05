# Polymorphism

## Concept
Polymorphism means one reference type can point to objects of many subtypes. When an overridden method is called, Java selects the implementation from the runtime type of the object (dynamic dispatch). Overloaded methods, however, are selected at compile time from the static types of the arguments.

## Key rules
- Overriding is resolved at runtime, based on the actual object.
- Overloading is resolved at compile time, based on the declared types of the arguments.
- Fields and `static` methods are not dispatched dynamically. They depend on the declared type.
- `instanceof` checks the runtime type.

## Example
```java
class Animal {
    String sound() { return "..."; }
}

class Dog extends Animal {
    @Override
    String sound() { return "Woof"; }
}

Animal a = new Dog();
System.out.println(a.sound());   // prints Woof
```

## Common pitfalls
- Confusing overloading with overriding. An overload with a different parameter type does not replace the superclass method.
- Expecting a `static` method to be overridden. It is hidden.
- Passing `null` to an overloaded method and getting a surprising choice.

## Interview quick check
What is printed when `Object o = "hi"` is passed to a method overloaded for `Object` and `String`?
