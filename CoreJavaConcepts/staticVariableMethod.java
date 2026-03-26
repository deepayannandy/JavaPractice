package CoreJavaConcepts;
class Laptop{
    public int ram;
    public int storage;
    public int core;
    static String type;

    public void showConfig(){
        System.out.println(type+" : "+core+" : "+ram+" : "+storage);
    }
}


public class staticVariableMethod {
    public static void main(String[] args){
        Laptop lap1= new Laptop();
        Laptop lap2= new Laptop();

        lap1.core=4;
        lap1.ram=8;
        lap1.storage=512;
        Laptop.type="Laptop1";

        lap2.core=6;
        lap2.ram=12;
        lap2.storage=512;
        Laptop.type="Laptop2";

        lap1.showConfig();
        lap2.showConfig();
    }
}
