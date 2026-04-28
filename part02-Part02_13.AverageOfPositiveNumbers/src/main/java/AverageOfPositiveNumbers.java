
import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int input = 0, sumOfPositiveNumbers = 0, countOfPositiveNumbers = 0;
        double averageOfPositiveNumbers = 0.0;
        
        while (true) {
            input = Integer.valueOf(scanner.nextLine());
            if (input !=0 && input > 0) {
                sumOfPositiveNumbers = sumOfPositiveNumbers + input;
                countOfPositiveNumbers++;
                continue;
            } else if (input == 0 && sumOfPositiveNumbers == 0) {
                System.out.println("Cannot calculate the average");
                break;
            } else if (input == 0) {
                averageOfPositiveNumbers = sumOfPositiveNumbers * 1.0 / countOfPositiveNumbers;
                System.out.println(averageOfPositiveNumbers);
                break;
            }
        }
    }
}
