package InheritanceEncapsulation;

class Product{
    private String name;
    private double price;

    public Product(String name, double price){
        this.name = name;
        this.price = price;
    }
    public double getPrice(){
        return price;
    }
}

class DiscountProduct extends Product{
    private double discountPercentage;

    public DiscountProduct(String name, double price, double discountPercentage){
        super(name, price);
        this.discountPercentage = discountPercentage;
    }

    public void calculateFinalPrice(){
        double finalPrice = getPrice() * (1-(discountPercentage/100));
        System.out.println("Final price after discount: "+ finalPrice);
    }
}
public class Main6 {
    public static void main(String[] args) {
        DiscountProduct dp = new DiscountProduct("Shirt", 150, 20);
        dp.calculateFinalPrice();
    }
}
