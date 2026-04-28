
import java.util.Scanner;

public class AVClub {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        while(true) {
            String userInput = scanner.nextLine();
        
            String[] pieces = userInput.split(" ");
        
            for (int i = 0; i < pieces.length; i++) {
                if (userInput.contains("av")) {
                    System.out.println("");
                }
            System.out.println(pieces[i]);
            }
            
        }
    }
}
