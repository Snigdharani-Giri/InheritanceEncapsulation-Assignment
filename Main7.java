package InheritanceEncapsulation;

class Person1{
    private String name;
    private int id;

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
}

class Student extends Person1{
    private String grade;

    public void setGrade(String grade){
        this.grade = grade;
    }
    public void display(){
        System.out.println("Student name: "+getName()+" ,Grade: "+grade);
    }

}
class Teacher extends Person1{
    private String subject;

    public void setSubject(String subject){
        this.subject = subject;
    }
    public void display(){
        System.out.println("Teacher name: "+getName()+" , Subject: "+subject);
    }
}
public class Main7 {
    public static void main(String[] args) {
        Teacher t1 = new Teacher();
        t1.setId(101);
        t1.setName("Anubhav");
        t1.setSubject("Java");
        t1.display();

        Student s1 = new Student();
        s1.setId(29);
        s1.setName("Snigdha");
        s1.setGrade("B");
        s1.display();
    }
}
