package InheritanceEncapsulation;

class Mobile{
    private String brand;
    private double price;

    public Mobile(String brand, double price){
        this.brand = brand;
        this.price = price;
    }
    public String getBrand(){
        return brand;
    }
    public double getPrice(){
        return price;
    }
}
class Smartphone extends Mobile {
    private int ram;
    private int storage;

    public Smartphone(String brand, double price, int ram, int storage){
        super(brand, price);
        this.ram = ram;
        this.storage = storage;
    }
    public void displaySpes(){
        System.out.println(getBrand()+" Smartphone - Ram: "+ram+ "GB, Storage: "+storage+
    "GB, Price: "+getPrice());
    }
}
public class Main9 {
    public static void main(String[] args) {
        Smartphone s1 = new Smartphone("Oppo", 27000, 8, 126);
        s1.displaySpes();
    }
}
