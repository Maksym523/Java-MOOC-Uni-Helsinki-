
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Print edgeLength value:");
        int input = Integer.valueOf(scanner.nextLine());
        
        Cube cube = new Cube(input);
        System.out.println(cube.volume());
        System.out.println(cube);
        
        System.out.println("");
        
        Cube salt = new Cube(2);
        System.out.println(salt.volume());
        System.out.println(salt);
        
        System.out.println("");
        
        Cube test = new Cube(4);
        System.out.println(test);
        // Experiment with your program here
    }
}
