
import java.util.Scanner;

public class NameOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int oldestAge = 0;
        String oldestPersonName = "";
        
        while(true) {
            String userInput = scanner.nextLine(); 
            if (userInput.equals("")) {
                break;
            }
            
            String[] arrayOfValues = userInput.split(",");
            int age = Integer.valueOf(arrayOfValues[1]);
            
            if (age > oldestAge) {
                oldestAge = age;
                oldestPersonName = arrayOfValues[0];
            }
        }
        System.out.println(oldestPersonName);
    }
}
