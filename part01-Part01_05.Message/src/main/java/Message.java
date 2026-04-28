
import java.util.Scanner;

public class Message {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Write a message:");
        // Write your program here
        
        String message = scanner.nextLine();
        System.out.println(message);
        System.out.println("Write a sescondd message:");
        String message2 = scanner.nextLine();
        System.out.println(message2);

    }
}
