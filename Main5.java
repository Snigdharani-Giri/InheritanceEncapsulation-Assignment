package InheritanceEncapsulation;

class Book{
    private String title;
    private String author;

    public String getTitle(){
        return title;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public String getAuthor(){
        return author;
    }

    public void setAuthor(String author){
        this.author = author;
    }
}

class Ebook extends Book{
    private double fileSize;

    public double getFileSize(){
        return fileSize;
    }

    public void setFileSize(double fileSize){
        this.fileSize = fileSize;
    }
}
public class Main5 {
   public static void main(String[] args) {
    Ebook e1 = new Ebook();
    e1.setTitle("Cha Mana Atha Guntha");
    e1.setAuthor("Fakir Mohan Senapti");
    e1.setFileSize(2.5);
    System.out.println("Title: "+e1.getTitle());
    System.out.println("Author name: "+e1.getAuthor());
    System.out.println("File Size: "+e1.getFileSize());
   } 
}
