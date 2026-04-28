
import java.util.Scanner;

public class SecondsInADay {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int oneDay = 86400;
        
        System.out.println("How many days would you like to convert to seconds?");
        int userInput = Integer.valueOf(scanner.nextLine());
        
        System.out.println(userInput * oneDay);
        // Write your program here

    }
}
