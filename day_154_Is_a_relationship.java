public class day_154_Is_a_relationship {

    static class Vehicle {
        void move() {
            System.out.println("Vehicle moves");
        }
    }

    static class Bus extends Vehicle {
        void capacity() {
            System.out.println("Bus capacity is 50");
        }
    }

    public static void main(String[] args) {
        Bus bus = new Bus();
        bus.move();
        bus.capacity();
    }
}
