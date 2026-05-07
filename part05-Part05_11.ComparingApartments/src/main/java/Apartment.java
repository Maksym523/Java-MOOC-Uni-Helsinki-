
public class Apartment {

    private int rooms;
    private int squares;
    private int pricePerSquare;

    public Apartment(int rooms, int squares, int pricePerSquare) {
        this.rooms = rooms;
        this.squares = squares;
        this.pricePerSquare = pricePerSquare;
    }
    
    public int getSquares() {
        return this.squares;
    }
    
    public boolean largerThan(Apartment compared) {
        return (this.squares > compared.getSquares());
    }
    
   public int getPrice() {
       return this.squares * this.pricePerSquare;
   }
    
    public int priceDifference(Apartment compared) {
        int priceDifference = 0;
        priceDifference = this.getPrice() - compared.getPrice();
        
        if (priceDifference > 0) {
            return priceDifference;
        } else if (priceDifference < 0) {
            return priceDifference * -1;
        } else {
            return priceDifference;
        }
    }
    
    public boolean moreExpensiveThan(Apartment compared) {
        if (this.getPrice() > compared.getPrice()) {
            return true;
        } else {
            return false;
        }
    }
}
