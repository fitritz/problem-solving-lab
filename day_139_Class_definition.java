public class day_139_Class_definition {

    static class Student {
        String name;
        int age;

        Student(String name, int age) {
            this.name = name;
            this.age = age;
        }

        void display() {
            System.out.println(name + " " + age);
        }
    }

    public static void main(String[] args) {
        Student student = new Student("Aarav", 18);
        student.display();
    }
}
