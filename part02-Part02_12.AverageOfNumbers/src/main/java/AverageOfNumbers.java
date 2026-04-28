
import java.util.Scanner;

public class AverageOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int value = 0, count = 0, sum = 0;
        double averageOfNumbers = 0.0;
        
        while (true) {
            System.out.println("Give a number:");
            value = Integer.valueOf(scanner.nextLine());
            
            if (value == 0){
                System.out.println("Average of the numbers: " + averageOfNumbers);
                break;
            } else if (value != 0) {
                count++;
                sum = sum + value;
                averageOfNumbers = sum * 1.0 / count;
                continue;
            }
        }
    }
}
