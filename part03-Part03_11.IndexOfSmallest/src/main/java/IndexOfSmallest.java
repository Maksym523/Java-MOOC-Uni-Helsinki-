
import java.util.ArrayList;
import java.util.Scanner;

public class IndexOfSmallest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        
        while (true) {
            int value = scanner.nextInt();
            if (value == 9999) {
                break;
            }
            numbers.add(value);
        }
        
        int smallestNumber = numbers.get(0);
        
        for (int i = 0; i < numbers.size(); i++) {
            if(smallestNumber > numbers.get(i)) {
                smallestNumber = numbers.get(i);
            }
        }
        System.out.println("Smallest number: " + smallestNumber);
        
        for (int i = 0; i  < numbers.size(); i++) {
            if (numbers.get(i) == smallestNumber) {
                System.out.println("Found at Index" + i);
            }
        }
        // implement here a program that reads user input
        // until the user enters 9999
        
        // after that, the program prints the smallest number
        // and its index -- the smallest number
        // might appear multiple times

        
    }
}
