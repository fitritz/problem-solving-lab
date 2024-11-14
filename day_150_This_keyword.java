public class day_150_This_keyword {

    static class Student {
        String name;

        Student(String name) {
            this.name = name;
        }

        void show() {
            System.out.println(this.name);
        }
    }

    public static void main(String[] args) {
        Student student = new Student("Neha");
        student.show();
    }
}
