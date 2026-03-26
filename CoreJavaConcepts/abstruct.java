package CoreJavaConcepts;
abstract class Car{
     public abstract void start();
     public void playMusic(){
        System.out.println("Chal Chaiya Chaiya!");
    }
}
class Sonnet extends Car{
    public void start(){
        System.out.println("Wroom Wroom!");
    }
}
public class abstruct {
    public static void main(String[] args) {
        Sonnet mycar= new Sonnet();
        mycar.start();
        mycar.playMusic();
    }
}
