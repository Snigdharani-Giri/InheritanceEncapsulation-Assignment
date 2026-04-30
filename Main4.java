package InheritanceEncapsulation;

class Vehicle{
    private String brand;
    private int speed;

    public String getBrand(){
        return brand;
    }
    public void setBrand(String brand){
        this.brand = brand;
    }

    public int getSpeed(){
        return speed;
    }

    public void setSpeed(int speed){
        this.speed = speed;
    }
}

class Car extends Vehicle{
    private String fuelType;

    public String getFuelType(){
        return fuelType;
    }
    public void setFuelType(String fuelType){
        this.fuelType = fuelType;
    }
}
public class Main4 {
    public static void main(String[] args) {
        Car c1 = new Car();
        c1.setBrand("Maruti");
        System.out.println(c1.getBrand());
        c1.setFuelType("Petrol");
        System.out.println(c1.getFuelType());
        c1.setSpeed(200);
        System.out.println(c1.getSpeed());
    }
}
