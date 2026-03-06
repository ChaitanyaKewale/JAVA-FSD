class Book {
    int bookId = 101;
    String title = "Wings of fire";
    String author = "Dr. Kalam";
}
class Issued extends Book {
    String issueDate = "2026-03-01";
    String returnDate = "2026-03-15";

    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Issued: " + issueDate);
        System.out.println("Return: " + returnDate);
    }
}
public class Pract5 {
    public static void main(String[] args) {
        Issued ib = new Issued();
        ib.display();
    }
}