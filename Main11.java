package InheritanceEncapsulation;

class Patient{
    private String name;
    private int age;
    private String diseases;

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
}

class InPatient extends Patient{
    private int rommNumber;
    private double dailyCharge;
    private int daysStayed;

    public InPatient(String name, double dailyCharge, int daysStayed){
        setName(name);
        this.dailyCharge = dailyCharge;
        this.daysStayed = daysStayed;
    }
    public void calculateBill(){
        System.out.println("InPatient "+getName()+" bill: "+(dailyCharge * daysStayed));
    }
}
class OutPatient extends Patient{
    private double consultationFee;

    public OutPatient(String name, double fee){
        setName(name);
        this.consultationFee = fee;
    }
    public void calculateBill(){
        System.out.println("OutPatient "+getName()+" Bill: "+ consultationFee);
    }
}
public class Main11 {
    public static void main(String[] args) {
        OutPatient o1 = new OutPatient("Snigdha", 200);
        o1.calculateBill();

        InPatient i1 = new InPatient("Puja", 20, 15);
        i1.calculateBill();
    }
}
