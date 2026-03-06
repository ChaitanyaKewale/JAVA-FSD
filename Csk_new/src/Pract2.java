import java.util.Scanner;

public class Pract2 {

    public static class Student2 {
        private String name;
        private int marks;

        public void getData() {

            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter student name:");
            name = scanner.nextLine();
            System.out.println("Enter student marks:");

            marks = scanner.nextInt();
        }
        public void displayData() {
            System.out.println("Name: " + name);
            System.out.println("Marks: " + marks);
        }
    }
    public static void main(String[] args) {
        Student2 s = new Student2();
        System.out.println("Student object created.");
        s.getData();
        s.displayData();
    }
}
