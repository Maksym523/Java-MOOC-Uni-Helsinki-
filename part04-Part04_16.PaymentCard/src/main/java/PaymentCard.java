/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author mbeli
 */
public class PaymentCard {
    private double balance;
    
    public PaymentCard(double userBalance) {
        this.balance = userBalance;
    }
    
    public void eatAffordably() {
        double costToEatAffordably = 2.60;
        if (this.balance - costToEatAffordably >= 0) {
            this.balance = this.balance - costToEatAffordably;
        }
    }
    
    public void eatHeartily() {
        double costToEatHeartily = 4.60;
        if (this.balance - costToEatHeartily >= 0) {
            this.balance = this.balance - costToEatHeartily;
        }
    }
    
    public void addMoney(double money) {
        if (money >= 0 && this.balance + money <= 150) {
            this.balance += money;
        } else if (this.balance + money >= 150) {
            this.balance = 150;
        }
    }
    
    public String toString() {
        return "The card has a balance of " + this.balance + " euros";
    }
}
