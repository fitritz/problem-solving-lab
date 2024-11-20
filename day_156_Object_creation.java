public class day_156_Object_creation {

    static class Book {
        String title;

        Book(String title) {
            this.title = title;
        }
    }

    public static void main(String[] args) {
        Book book = new Book("Java Basics");
        System.out.println(book.title);
    }
}
