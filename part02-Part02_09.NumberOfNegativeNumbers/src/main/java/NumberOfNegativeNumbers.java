
import java.util.Scanner;

public class NumberOfNegativeNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int value = 0, negativeNumbersCount = 0;
        
        while(true) {
            System.out.println("Give a number:");
            value = Integer.valueOf(scanner.nextLine());
            
            if (value == 0) {
                System.out.println("Number of negative numbers: " + negativeNumbersCount);
                break;
            } else if (value != 0 && value < 0) {
                negativeNumbersCount++;
                continue;
            }
        }
    }
}
