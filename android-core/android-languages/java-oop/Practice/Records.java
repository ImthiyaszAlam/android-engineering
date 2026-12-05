import java.util.List;

public class Records {

    record Book(String title, int pages) {
        Book {
            if (pages <= 0) {
                throw new IllegalArgumentException("pages must be positive");
            }
        }
    }

    record Member(int id, String name) {
        // TASK 1 (Basic): Add a method displayName() returning "#id name" for the member.
    }

    // TASK 2 (Intermediate): Create two Book objects with the same title and pages.
    // Print whether they are equals() and whether they are ==.

    // TASK 3 (Intermediate): Create a record Shelf(String label, List<Book> books) and
    // add a method totalPages() that sums pages. Predict what happens if the list passed in
    // is later modified by the caller, and explain it in a comment.

    // TASK 4 (Interview): Explain in a comment why a record with a mutable component
    // is only shallowly immutable, and how you could defensively copy it in a compact constructor.

    public static void main(String[] args) {
        Book b = new Book("Java", 500);
        System.out.println(b.title() + " " + b.pages());
        System.out.println(b);
    }
}
