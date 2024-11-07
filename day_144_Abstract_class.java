public class day_144_Abstract_class {

    abstract static class Vehicle {
        abstract void start();
    }

    static class Bike extends Vehicle {
        @Override
        void start() {
            System.out.println("Bike starts");
        }
    }

    public static void main(String[] args) {
        Vehicle vehicle = new Bike();
        vehicle.start();
    }
}
