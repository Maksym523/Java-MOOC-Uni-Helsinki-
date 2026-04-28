
import java.util.Scanner;

public class SumOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int input = 0, sumOfNumbers = 0;
        
        while (true) {
            System.out.println("Give a number:");
            input = Integer.valueOf(scanner.nextLine());
            
            if (input != 0) {
                sumOfNumbers = sumOfNumbers + input;
                continue;
                
            } else if (input == 0) {
                System.out.println("Sum of the numbers: " + sumOfNumbers);
                break;
            }
        }
    }
}
