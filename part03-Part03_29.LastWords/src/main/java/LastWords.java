
import java.util.Scanner;

public class LastWords {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while(true) {
            String userInput = scanner.nextLine();
            
            if(userInput.equals("")) {
                break;
            }
            
            String[] words = userInput.split(" ");
            int arrayWordsLength = words.length;
            System.out.println(words[arrayWordsLength - 1]);
        }
    }
}
