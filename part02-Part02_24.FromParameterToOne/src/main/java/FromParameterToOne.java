

public class FromParameterToOne {

    public static void main(String[] args) {
        printFromNumberToOne(5);
    }
    
    public static void printFromNumberToOne(int initialNumber) {
        
        for (int i = initialNumber; i > 0; i--) {
            System.out.println(i);
        }
    }
}
