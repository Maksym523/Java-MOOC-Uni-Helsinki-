import java.util.Scanner;

public class Squared {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int input = 0, count = 0;
        
        while(true) {
            System.out.println("Give a number");
            input = scanner.nextInt();
            
            if (input == 0) {
                break;
            } else if (input > 0) {
                break;
            }
            System.out.println("Number of numbers: " + count);
        } //end of the loop
    }
}
