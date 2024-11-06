public class day_143_Polymorphism {

    static class Shape {
        void draw() {
            System.out.println("Drawing shape");
        }
    }

    static class Circle extends Shape {
        @Override
        void draw() {
            System.out.println("Drawing circle");
        }
    }

    public static void main(String[] args) {
        Shape shape = new Circle();
        shape.draw();
    }
}
