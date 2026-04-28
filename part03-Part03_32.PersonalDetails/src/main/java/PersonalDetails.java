
import java.util.ArrayList;
import java.util.Scanner;

public class PersonalDetails {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String longestName = "";
        int lengthOfName = 0;
        int dateOfBirthSum = 0;
        int age = 0;
        int peopleCount = 0;
        while(true) {
            String userInfo = scanner.nextLine();
            
            if (userInfo.equals("")) {
                break;
            }
            
            String [] info = userInfo.split(",");
            int nameLength = info[0].length();
            age = Integer.valueOf(info[1]);
            
            if (lengthOfName < nameLength) {
                lengthOfName = nameLength;
                longestName = info[0];
            }
            dateOfBirthSum += age;
            peopleCount++;
        }
        
        System.out.println("Longest name: " + longestName);
        System.out.println("Average of the birth years: " + 1.0 * dateOfBirthSum / peopleCount);
        
    }
}
