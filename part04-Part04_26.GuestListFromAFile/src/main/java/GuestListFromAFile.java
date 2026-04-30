import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class GuestListFromAFile {

    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Name of the file:");
        String file = scanner.nextLine();
        // implement reading the file here.
        
        try (Scanner filescanner = new Scanner(Paths.get(file))) {
                while(filescanner.hasNextLine()) {
                    String row = filescanner.nextLine();
                    list.add(row);
                }
        } catch (IOException ex) {
            System.out.println("Error " + ex);
        }       
       
        System.out.println("Enter names, an empty line quits.");
        while (true) {
            String name = scanner.nextLine();
            if (name.isEmpty()) {
                break;
            }

            if (list.contains(name)) {
                System.out.println("The name is on the list.");
            } else {
                System.out.println("The name is not on the list.");
            }
        }
            System.out.println("Thank you!");
    }
}
