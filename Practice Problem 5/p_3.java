public class Book{
    private String title;
    private String author;

    public Book(String title) {
        this.title = title;
    }

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public static void main(String[] args) {
        Book book1 = new Book("Clean Code");
        Book book2 = new Book("Effective Java", "Joshua Bloch");

        book1.displayInfo();
        book2.displayInfo();
    }
}