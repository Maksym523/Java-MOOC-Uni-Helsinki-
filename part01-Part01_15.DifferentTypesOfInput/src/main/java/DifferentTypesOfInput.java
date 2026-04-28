
import java.util.Scanner;

public class DifferentTypesOfInput {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        System.out.println("Give a string:");
        String userText = scanner.nextLine();
        
        
        System.out.println("Give an integer:");
        int number = Integer.valueOf(scanner.nextLine());
        
        
        System.out.println("Give a double:");
        double preciseNumber = Double.valueOf(scanner.nextLine());
        
        System.out.println("Give a boolean:");
        boolean value = Boolean.valueOf(scanner.nextLine());
        
        System.out.println("You gave the string " + userText );
        System.out.println("You gave the integer " + number);
        System.out.println("You gave the double " + preciseNumber);
        System.out.println("You gave the boolean " + value);
    }
}
