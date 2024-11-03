public class day_140_Constructor {

    static class Car {
        String model;

        Car(String model) {
            this.model = model;
        }
    }

    public static void main(String[] args) {
        Car car = new Car("Civic");
        System.out.println(car.model);
    }
}
