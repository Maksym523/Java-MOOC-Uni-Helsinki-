import java.io.IOException;
import java.nio.file.Paths;
import java.util.Scanner;

public class PrintingASpecifiedFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Which file should have its contents printed?");
        String nameOfFile = scanner.nextLine();
        printSpecificFile(nameOfFile);

    }
        
    public static void printSpecificFile(String fileName) {
        try (Scanner filescanner = new Scanner(Paths.get(fileName))) {
            while(filescanner.hasNextLine()) {
                String row = filescanner.nextLine();
                System.out.println(row);
            }
        }   catch (IOException ex) {
                System.out.println("Error " + ex);
        }
    }
}
