package CoreJavaConcepts;

@FunctionalInterface
interface car {
    void honk(); 
}

public class functionalInterface {
    public static void main(String[] args) {
        car myCar= new car() {
           public void honk(){
            System.out.println("Peep Peep!");
           }
        };


        myCar.honk();
    }
}
