package InheritanceEncapsulation;

class Payment{
    private double amount;
    private String transactionId;


    public Payment(double amount, String id){
        this.amount = amount;
        this.transactionId = id;
    }
    public double getAmount(){
        return amount;
    }
    public void processPayment(){
        System.out.println("Processing generic payment of: "+amount);
    }
}

class CreditCardPayment extends Payment{
    private String cardNumber;

    public CreditCardPayment(double amount, String id, String card){
        super(amount,id);
        this.cardNumber = card;
    }

    public void processPayment(){
        System.out.println("Processing Credit Card payment of "+getAmount()+" using card: "+ cardNumber);
    }
}
class UPIPayment extends Payment{
    private String upiId;

    public UPIPayment(double amount, String id, String upiId){
        super(amount, upiId);
        this.upiId = upiId;
    }

    public void processPayment(){
        System.out.println("Processing UPI payment of: "+getAmount()+" via ID: "+upiId);
    }
}
public class Main12 {
    public static void main(String[] args) {
        UPIPayment u1 = new UPIPayment(10000, "101", "1001");
        u1.processPayment();
        CreditCardPayment c1 = new CreditCardPayment(20000, "202", "2002");
        c1.processPayment();
        // Payment p1 = new Payment(3000, "303");
        // System.out.println( p1.getAmount());
    }
}
