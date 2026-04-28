
import java.util.Scanner;

public class CheckingTheAge {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("How old are you?");
        int yearsOld = Integer.valueOf(scan.nextLine());
        
        if (yearsOld < 0 || yearsOld > 120) {
            System.out.println("Impossible!");
        } else {
            System.out.println("OK");
        }

    }
}
