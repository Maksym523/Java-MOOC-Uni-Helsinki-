
import java.util.Scanner;
import java.util.ArrayList;

public class NumberOfStrings {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> stringList = new ArrayList();
        
        while (true) {
            String userString = scanner.nextLine();  
            if (userString.equals("end")) {
                break;
            }
            stringList.add(userString);
        }
        System.out.println(stringList.size());
            
    }
}
