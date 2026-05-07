
public class PaymentTerminal {
    private double money;  // amount of cash
    private int affordableMeals; // number of sold affordable meals
    private int heartyMeals;  // number of sold hearty meals
    private static final double affordableMealPrice = 2.50;
    private static final double heartyMealPrice = 4.30;


    public PaymentTerminal() {
        this.money = 1000.0;
    }

    public double eatAffordably(double payment) {
        // an affordable meal costs 2.50 euros
        // increase the amount of cash by the price of an affordable mean and return the change
        // if the payment parameter is not large enough, no meal is sold and the method should return the whole payment
        if  (affordableMealPrice > payment) {
            return payment;
        }
        affordableMeals++;
        this.money += affordableMealPrice;
        return payment - affordableMealPrice;
    }
    
    public boolean eatAffordably(PaymentCard card) {
        if  (affordableMealPrice > card.balance()) {
            return false;
        }
        affordableMeals++;
        card.takeMoney(affordableMealPrice);
        return true;
    }

    public double eatHeartily(double payment) {
        // a hearty meal costs 4.30 euros
        // increase the amount of cash by the price of a hearty mean and return the change
        // if the payment parameter is not large enough, no meal is sold and the method should return the whole payment
         if  (heartyMealPrice > payment) {
            return payment;
        }
        heartyMeals++;
        this.money += heartyMealPrice;
        return payment - heartyMealPrice;
    }
    
    public boolean eatHeartily(PaymentCard card) {
         if  (heartyMealPrice > card.balance()) {
            return false;
         }
        heartyMeals++;
        card.takeMoney(heartyMealPrice);
        return true;
    }
    
    public void addMoneyToCard(PaymentCard card, double sum) {
        if (sum >= 0) {
            card.addMoney(sum);
            this.money += sum;
        }
    }


    @Override
    public String toString() {
        return "money: " + money + ", number of sold affordable meals: " + affordableMeals + ", number of sold hearty meals: " + heartyMeals;
    }
}
