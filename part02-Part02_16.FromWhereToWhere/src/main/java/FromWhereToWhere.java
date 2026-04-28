
import java.util.Scanner;

public class FromWhereToWhere {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        System.out.println("Where to?");
        int userInputEnd = Integer.valueOf(scanner.nextLine());
        System.out.println("Where from?");
        
        for (int userInputStart = Integer.valueOf(scanner.nextLine()); userInputStart <= userInputEnd; userInputStart++) {
            System.out.println(userInputStart);
        }
    }
}
