
public class Greatest {

    public static int greatest(int number1, int number2, int number3) {
        //write some code here
        int maxNumber = number1;
        
        if (number2 > maxNumber) {
            maxNumber = number2;
        }
        
        if (number3 > maxNumber) {
            maxNumber = number3;
        }
        
        return maxNumber;
    }

    public static void main(String[] args) {
        int result = greatest(2, 7, 3);
        System.out.println("Greatest: " + result);
    }
}
