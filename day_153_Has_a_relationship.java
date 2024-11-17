public class day_153_Has_a_relationship {

    static class Wheel {
        int size;

        Wheel(int size) {
            this.size = size;
        }
    }

    static class Car {
        Wheel wheel;

        Car() {
            wheel = new Wheel(16);
        }
    }

    public static void main(String[] args) {
        Car car = new Car();
        System.out.println(car.wheel.size);
    }
}
