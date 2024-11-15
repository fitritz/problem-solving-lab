public class day_151_Getters_setters {

    static class Employee {
        private String name;

        public void setName(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }

    public static void main(String[] args) {
        Employee employee = new Employee();
        employee.setName("Rohit");
        System.out.println(employee.getName());
    }
}
