
import java.util.Scanner;

public class Conversation {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        System.out.println("Greetings! How are you doing?");
        String firstUserMessage = scanner.nextLine();
        //System.out.println(firstUserMessage);
        
        System.out.println("Oh, how interesting. Tell me more!");
        String secondUserMessage = scanner.nextLine();
        //System.out.println(secondUserMessage);
        
        System.out.println("Thanks for sharing!");

    }
}
