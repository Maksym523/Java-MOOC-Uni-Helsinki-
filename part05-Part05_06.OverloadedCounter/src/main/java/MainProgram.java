
public class MainProgram {

    public static void main(String[] args) {
        // Test your counter here
        Counter value = new Counter(10);
        Counter emptyValue = new Counter();
        
        System.out.println(value);
        System.out.println(emptyValue);
        
        value.increase(10);
        System.out.println(value);
        
        emptyValue.increase();
        System.out.println(emptyValue);
        
        System.out.println("");
        
        emptyValue.value();
        System.out.println(emptyValue);
        
        emptyValue.decrease();
        System.out.println(emptyValue);
        
        System.out.println("");
        
        value.decrease(10);
        System.out.println(value);
    }
}
