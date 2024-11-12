public class day_149_Super_keyword {

    static class Parent {
        String message = "Parent class";
    }

    static class Child extends Parent {
        String message = "Child class";

        void show() {
            System.out.println(super.message);
            System.out.println(this.message);
        }
    }

    public static void main(String[] args) {
        Child child = new Child();
        child.show();
    }
}
