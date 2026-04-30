package InheritanceEncapsulation;

class BankAccount{
    private String accountnumber;
    private double balance;

    BankAccount(String accountnumber, double balance){
        this.accountnumber= accountnumber;
        this.balance = balance;
    }

    public void setAccount(String accountnumber, double balance){
        this.accountnumber = accountnumber;
        this.balance = balance;
    }

    public void deposit(double amt){
        if(amt > 0){
            balance = balance + amt;
        }
    }
    public void withdraw(double  amt){
        if(amt <= balance)
            balance = balance - amt;
    }

    public String getAccountNumber(){
        return accountnumber;
    }
    public double getBalance(){
        return balance;
    }
}

class SavingAccount extends BankAccount {
    private double interestRate;

    public SavingAccount(String accountnumber, double balance, double rate){
        super(accountnumber, balance);
        this.interestRate =  rate;
    }
    public double calculateInterest(){
        return getBalance() * (interestRate/100);
    }

}
public class Main2 {
    public static void main(String[] args) {
        SavingAccount sa = new SavingAccount("12345678910", 10000, 5400);
        System.out.println("Account: "+sa.getAccountNumber());
        System.out.println("initital Balance: "+sa.getBalance());
        sa.deposit(200);
        sa.withdraw(100);
        sa.calculateInterest();
    }
}
