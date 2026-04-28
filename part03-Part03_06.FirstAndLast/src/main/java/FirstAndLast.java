
import java.util.ArrayList;
import java.util.Scanner;

public class FirstAndLast {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> list = new ArrayList<>();
        while (true) {
            String input = scanner.nextLine();
            if (input.equals("")) {
                break;
            }

            list.add(input);
        }
        
        int ArrayListSize = list.size() - 1; //saving number of the last value from list
        System.out.println(list.get(0) + "\n" + list.get(ArrayListSize) ); //printing first and last values from list
    }
}
