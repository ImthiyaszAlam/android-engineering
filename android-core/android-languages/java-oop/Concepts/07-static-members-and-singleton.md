# Static Members and the Singleton Pattern

## Concept
A `static` member belongs to the class, not to any instance. A singleton is a class that allows only one instance, usually enforced with a private constructor and a static accessor.

## Key rules
- Static fields are shared by all instances. Static methods cannot use `this`.
- Static nested classes do not hold a reference to an enclosing instance. Inner (non-static) classes do.
- A singleton uses a private constructor so that `new` is not possible outside the class.
- Eager initialisation (`private static final Foo INSTANCE = new Foo();`) is thread-safe because class loading is synchronised by the JVM.

## Example
```java
class AppSettings {
    private static final AppSettings INSTANCE = new AppSettings();
    private String theme = "light";

    private AppSettings() { }

    public static AppSettings getInstance() {
        return INSTANCE;
    }

    public String getTheme() { return theme; }
    public void setTheme(String theme) { this.theme = theme; }
}
```

## Common pitfalls
- Using a mutable static field from several threads without synchronisation.
- Making a singleton unintentionally, which makes testing hard.
- Creating a singleton with lazy initialisation that is not thread-safe.

## Interview quick check
Why is an enum often recommended as the safest way to write a singleton in Java?
