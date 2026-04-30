package InheritanceEncapsulation;

class Person{
    private String name;
    private int age;

    public void setName(String name){
        this.name = name;
    }

    public void setAge(int age){
        this.age = age;
    }

    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
}

class Student extends Person{
    private double marks;

    public void setMarks(double marks){
        this.marks = marks;
    }
    public double getMarks(){
        return marks;
    }

    public void displayDetails(){
        System.out.println("Name: "+getName()+" Age: "+getAge()+" Marks: "+marks);
    }
}
public class Main1 {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setName("Snigdha");
        s1.setAge(22);
        s1.setMarks(77.89);
        s1.displayDetails();
    }
}
