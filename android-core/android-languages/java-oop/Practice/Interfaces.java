public class Interfaces {

    interface Clickable {
        void click();

        default String hint() {
            return "Tap to activate";
        }
    }

    interface Focusable {
        void focus();

        default String hint() {
            return "Press tab to focus";
        }
    }

    static class Button implements Clickable {
        @Override
        public void click() {
            System.out.println("Button clicked");
        }
    }

    // TASK 1 (Basic): Create class Link that implements Clickable only.
    // Implement click() to print "Link opened".

    // TASK 2 (Intermediate): Create class TextField implementing both Clickable and Focusable.
    // Implement click() and focus(). Both interfaces define hint(), so you must override hint().

    // TASK 3 (Intermediate): Inside TextField.hint(), return a combined string using
    // Clickable.super.hint() and Focusable.super.hint().

    // TASK 4 (Interview): Explain in a comment why an interface cannot hold a normal instance field
    // and how that limits what it can store.

    public static void main(String[] args) {
        new Button().click();
    }
}
