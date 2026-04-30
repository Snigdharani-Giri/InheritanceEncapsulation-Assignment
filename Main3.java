package InheritanceEncapsulation;

class Employee{
    private String empname;
    private double salary;

    public Employee(String empname, double salary){
        this.empname = empname;
        this.salary = salary;
    }

    public double getSalary(){
        return salary;
    }
}
class Manager extends Employee{
    private double bonus;
    public Manager(String name, double salary, double bonus){
        super(name, salary);
        this.bonus = bonus;
    }
    public double getTotalSalary(){
        return getSalary() + bonus;
    }
}

class Developer extends Employee{
    private double overtimePay;
    public Developer(String name, double salary, double overtimePay){
        super(name, salary);
        this.overtimePay = overtimePay;
    }

    public double getTotalSalary(){
        return getSalary() + overtimePay;
    }
}

public class Main3 {
   public static void main(String[] args) {
    Manager m1 = new Manager("Amit", 400000, 20000);
    System.out.println("Manager Total Salary: "+m1.getSalary());m1.getSalary();
    Developer d1 = new Developer("Snigdha", 30000, 10000);
    System.out.println("Developer Total Salary: "+d1.getTotalSalary());
   } 
}
