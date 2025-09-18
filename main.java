import java.util.Scanner;
class encapsulation{
    private String name;
    private int age;
    private int grade;

    public void setname(String name){
         this.name= name;
    }
    public void setage(int age){
         this.age= age;
    }
    public void setgrade(int grade){
         this.grade= grade;
    }
    public String getname{
        return name
    }
     public int getage{
        return age
    }
     public int getgrade{
        return grade
    }
}

public class main{
    public static void main (String [] args){
        Scanner scanner = new Scanner(System.in);
        encapsulation student= new encapsulation();

        System.out.print("Enter Student Name: ");
        String name= scanner.nextLine();
        student.setname(name);

        System.out.print("Enter Student Name: ");
        int age= scanner.nextInt();
        student.age(age);
        
        System.out.print("Enter Student Name: ");
        int age= scanner.nextInt();
        student.setgrade(grade);

        System.out.println("Students Details")
        System.out.println("Name: " + student.getname())
         System.out.println("Age: " + student.getage())
          System.out.println("Grade: " + student.getgrade())

    }
}