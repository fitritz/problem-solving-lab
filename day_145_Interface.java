public class day_145_Interface {

    interface Printable {
        void print();
    }

    static class Report implements Printable {
        @Override
        public void print() {
            System.out.println("Printing report");
        }
    }

    public static void main(String[] args) {
        Printable printable = new Report();
        printable.print();
    }
}
