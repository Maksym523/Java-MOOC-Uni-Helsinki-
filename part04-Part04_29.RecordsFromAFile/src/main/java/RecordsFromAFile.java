import java.io.IOException;
import java.nio.file.Paths;
import java.util.Scanner;

public class RecordsFromAFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String name = "";
        int age = 0;
        System.out.println("Name of the file:");
        String fileName = scanner.nextLine();
        
        try (Scanner fileCheck = new Scanner(Paths.get(fileName))) {
            while(fileCheck.hasNextLine()) {
                String row = fileCheck.nextLine();
                String[] parts = row.split(",");
                name = parts[0];
                age = Integer.valueOf(parts[1]);
                
                if  (age > 1 || age < 1) {
                    System.out.println(name + ", age: " + age + " years ");
                } else if (age == 1) {
                    System.out.println(name + ", age: " + age + " year");
                }
            }
        }   catch (IOException ex) {
            System.out.println("Error: " + ex);
        }
    }
}
