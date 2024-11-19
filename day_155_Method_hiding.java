public class day_155_Method_hiding {

    static class Parent {
        static void show() {
            System.out.println("Parent static method");
        }
    }

    static class Child extends Parent {
        static void show() {
            System.out.println("Child static method");
        }
    }

    public static void main(String[] args) {
        Parent.show();
        Child.show();
    }
}
