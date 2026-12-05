# Records

## Concept
A record is a concise class for immutable data. Java generates the constructor, accessor methods (named after the components, such as `title()`), `equals`, `hashCode` and `toString`. Available from Java 16.

## Key rules
- Components are `private final` fields.
- Records cannot extend other classes, but they can implement interfaces.
- You can add methods, static fields and additional constructors.
- A compact constructor validates or normalises arguments without repeating the parameter list.
- Records are implicitly final.

## Example
```java
record Book(String title, int pages) {
    Book {
        if (pages <= 0) {
            throw new IllegalArgumentException("pages must be positive");
        }
    }
}

Book b = new Book("Java", 500);
System.out.println(b.title());   // Java
```

## Common pitfalls
- Expecting setters. Records are immutable, so use a new instance.
- Putting a mutable object such as a `List` in a record and modifying it later. The record is only shallowly immutable.
- Adding an instance field that is not a component. Records do not allow instance fields beyond components.

## Interview quick check
How does a compact constructor differ from a canonical constructor?
