import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        
        ArrayList<Book> books = new ArrayList();
        String title = "";
        int pages = 0;
        int publicationYear = 0;
        String information = "";
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("Title:");
            title = scanner.nextLine();
            if (title.equals("")) {
                break;
            }
            System.out.println("Pages:");
            pages = Integer.valueOf(scanner.nextLine());
            System.out.println("Publication year:");
            publicationYear = Integer.valueOf(scanner.nextLine());
            
            books.add(new Book(title, pages, publicationYear));
        }
        
        System.out.println("What information will be printed?");
        information = scanner.nextLine();
        
        for (Book bookInfo: books) {
            if (information.equals("everything")) {
            System.out.println(bookInfo);
            } else if (information.equals("name")){
                System.out.println(bookInfo.getTitle());
            }
        }
        
        // implement here the program that allows the user to enter 
        // book information and to examine them

    }
}
