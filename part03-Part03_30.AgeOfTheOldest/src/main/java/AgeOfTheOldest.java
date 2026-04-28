
import java.util.Scanner;

public class AgeOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int biggestNumber = 0;
        
        while(true) {
            String userInput = scanner.nextLine();    
            if(userInput.equals("")) {
                break;
            }
            
            String[] values = userInput.split(",");
            int age = Integer.valueOf(values[1]);
            if (age > biggestNumber) {
                biggestNumber = age;
            }        
        }
        System.out.println("Age of the oldest: " + biggestNumber);
    }
}
