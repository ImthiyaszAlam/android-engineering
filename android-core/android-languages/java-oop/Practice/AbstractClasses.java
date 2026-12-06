public class AbstractClasses {

    static abstract class Shape {
        private final String name;

        protected Shape(String name) {
            this.name = name;
        }

        abstract double area();

        // TASK 1 (Basic): Add a method perimeter() declared as abstract in Shape.
        // Then fix the compile errors in Square below by implementing it.

        public String info() {
            return name + " with area " + area();
        }
    }

    static class Square extends Shape {
        private final double side;

        Square(double side) {
            super("Square");
            this.side = side;
        }

        @Override
        double area() {
            return side * side;
        }
    }

    // TASK 2 (Intermediate): Create a class Circle extends Shape with name "Circle".
    // It takes a radius and computes area as Math.PI * radius * radius.

    static class Circle extends Shape {

        private double side;

        protected Circle(double side) {
           this.side = side;
        }

        @Override
        double area() {
            Math.PI * side * side;
        }
    
        
    }

    // TASK 3 (Intermediate): Add a final method describeAll(Shape[] shapes) inside Shape
    // that returns a String with info() of every shape, separated by new lines.

    // TASK 4 (Interview): Explain in a comment why calling area() from the Shape constructor
    // is risky when a subclass uses its own field inside area().

    public static void main(String[] args) {
        Shape s = new Square(3.0);
        System.out.println(s.info());
    }
}
