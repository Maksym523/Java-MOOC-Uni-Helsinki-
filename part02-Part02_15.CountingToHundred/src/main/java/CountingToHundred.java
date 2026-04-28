
import java.util.Scanner;

public class CountingToHundred {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int startingValue = Integer.valueOf(scanner.nextLine());
        int endingValue = 100;
        
        for (int i = startingValue; i <= endingValue; i++) {
            System.out.println(i);
        }
    }
}
