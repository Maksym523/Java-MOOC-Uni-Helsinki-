
public class YourFirstBankTransfer {

    public static void main(String[] args) {
        // Do not touch the code in Account.java
        Account Matthew = new Account("Matthews account", 1000);
        Account Maxim = new Account("My account", 0);
        
        Matthew.withdrawal(100.0);
        Maxim.deposit(100.0);
        
        System.out.println(Matthew);
        System.out.println(Maxim);
        // write your program here
    }
}
