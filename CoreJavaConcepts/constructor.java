package CoreJavaConcepts;

class Student{
    String name;
    int role;
    String dob;
    
    public Student(){
        name="Deepayan Nandy";
        role= 1;
        dob="06/03/1998";
    }
    public Student(String name, int role, String dob){
        this.name= name;
        this.role=role;
        this.dob=dob;
    }
    public void tellMeAboutYou(){
         System.out.println("I am "+name+" my role: "+role+" my DOB is "+dob);
    }

}
public class constructor {
    public static void main(String [] args){
        Student student1= new Student();
        Student student2= new Student("Lipi Kumari",2, "27/04/2000");
        student1.tellMeAboutYou();
        student2.tellMeAboutYou();
    }
}
