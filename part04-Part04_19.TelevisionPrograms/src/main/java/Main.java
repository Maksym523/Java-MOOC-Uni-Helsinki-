import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // implement here your program that uses the TelevisionProgram class

        ArrayList<TelevisionProgram> programs = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        String nameOfProgram = "";
        int durationOfProgram = 0;
        int maxDurationOfProgram = 0;
        
        while (true) {
            
            System.out.println("Name:");
            nameOfProgram = scanner.nextLine();
            if (nameOfProgram.equals("")) {
                break;
            }
            System.out.println("Duration:");
            durationOfProgram = Integer.valueOf(scanner.nextLine());
            if (durationOfProgram == 0) {
                break;
            }
            
            programs.add(new TelevisionProgram(nameOfProgram, durationOfProgram));
        }
        
        System.out.println("Program's maximum duration?");
        maxDurationOfProgram = scanner.nextInt();
        
        for (TelevisionProgram program: programs) {
            if (maxDurationOfProgram >= program.getDuration()) {
                System.out.println(program);
            }
        }
    }
}
