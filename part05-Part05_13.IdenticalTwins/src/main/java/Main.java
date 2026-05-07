
public class Main {

    public static void main(String[] args) {
        
        SimpleDate date = new SimpleDate(24, 3, 2017);
        SimpleDate date2 = new SimpleDate(23, 7, 2017);

        Person leo = new Person("Leo", date, 62, 9);
        Person lily = new Person("Lily", date2, 65, 8);
        Person timmy = new Person("Leo", date, 62, 9);

        if (leo.equals(lily)) {
            System.out.println("Is this quite correct?");
        }


        if (leo.equals(timmy)) {
            System.out.println("Is this quite correct?");
        } //works well
        
        System.out.println(leo);
    }
}
