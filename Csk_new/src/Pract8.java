import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;
import java.io.IOException;

public class Pract8 {
    public static void main(String[] args) {
        String fileName = "Chaitanya.txt";

        try {
            FileWriter writer = new FileWriter(fileName);
            writer.write("Hello! I am Chaitanya Kewale.");
            writer.close();
            System.out.println("Successfully wrote to the file.");

            File myFile = new File(fileName);
            Scanner reader = new Scanner(myFile);

            System.out.print("File Content: ");
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
            reader.close();

        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}