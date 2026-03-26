package CoreJavaConcepts;

interface car{
    void honk();
    void start();
    void run();
}

class myCar implements car{

    @Override
    public void honk() {
       System.out.println("Peep Peep!!");
    }

    @Override
    public void start() {
        System.out.println("Vroom Vroom!!");
    }

    @Override
    public void run() {
        System.out.println("Tara ra ra!");
    }

}
public class interfaceDemo {
    public static void main(String[] args){
        myCar sonnet = new myCar();
        sonnet.start();
        sonnet.run();
        sonnet.honk();
    }
}
