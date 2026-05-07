
public class Book {

    private String name;
    private int publicationYear;
    Book comparedBook;

    public Book(String name, int publicationYear) {
        this.name = name;
        this.publicationYear = publicationYear;
    }

    public String getName() {
        return name;
    }

    public int getPublicationYear() {
        return publicationYear;
    }
    
    public boolean equals(Object book) {
        if (this == book) {
            return true;
        }
        
        if (!(book instanceof Book)) {
            return false;
        }
        
        Book comparedBook = (Book) book;
        
        if (this.name.equals(comparedBook.getName()) &&
                this.publicationYear == comparedBook.getPublicationYear()) {
            return true;
        }  
        
        return false;
    }
    
    //@Override
    //public String toString() {
        //return "Bookname:  " + this.name + ", publication year: " + this.publicationYear;
    //}
}
