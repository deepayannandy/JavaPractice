package CoreJavaConcepts;

@FunctionalInterface
interface car {
    void honk(); 
}

@FunctionalInterface
interface car2 {
    void run(int speed); 
}
@FunctionalInterface
interface calc{
    int add(int a, int b); 
}

public class lambdaFunctions {
    public static void main(String[] args) {
        car myCar= () -> {System.out.println("Peep Peep!");};
        car2 myCar2= (int speed)-> System.out.println("My car is running with speed "+speed);
        calc myCalc= (int a, int b)->  a+b;
        myCar.honk();
        myCar2.run(30);
        System.out.println(
            myCalc.add(10,21 )
        );
    }
}
