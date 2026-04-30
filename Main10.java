package InheritanceEncapsulation;

class Account{
    private double balance;

    public double getBalance(){
        return balance;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }
    public void deposite(double amount){
        if(amount > 0){
            balance = balance + amount;
            System.out.println("Deposite Amount: "+amount);
        }
    }
}
class CurrentAccount extends Account{
    private double overdraftLimit = 2000.0;

    public void secureWithdraw(double amount){
        if(amount <= (getBalance()+ overdraftLimit)){
            setBalance(getBalance()-amount);
            System.out.println("Withdraw: "+amount);
        } else{
            System.out.println("Transaction declined: overdraft Limit exceeded.");
        }
    }
}
public class Main10 {
    public static void main(String[] args) {
        CurrentAccount c1 = new CurrentAccount();
        c1.setBalance(10000);
        c1.deposite(200);
        c1.secureWithdraw(10);
        System.out.println(c1.getBalance());
    }
}
