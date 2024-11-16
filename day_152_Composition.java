public class day_152_Composition {

    static class Engine {
        void start() {
            System.out.println("Engine started");
        }
    }

    static class Car {
        private final Engine engine;

        Car() {
            this.engine = new Engine();
        }

        void drive() {
            engine.start();
            System.out.println("Car is moving");
        }
    }

    public static void main(String[] args) {
        Car car = new Car();
        car.drive();
    }
}
