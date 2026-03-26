package CoreJavaConcepts;
class Server{
    private int ram=8;
    private int storage=512;
    private int core= 4;
    private String name= "EC2";

    public void showConfig(){
        System.out.println(name+" : "+core+" : "+ram+" : "+storage);
    }
}
public class encapsulation{
    public static void main(){
        Server instance1= new Server();
        instance1.showConfig();
    }
}