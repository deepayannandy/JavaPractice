package CoreJavaConcepts;

class MethodPool{
     public  void showMessage(){
            System.out.println("Hello I am a method");
        }
     public  void showMyName(String name ){
            System.out.println("Hello "+name +" how are you?");
        }
}
public class methods {
    public static void main(String[] args){
        MethodPool methodpool= new MethodPool();
        methodpool.showMessage();
        methodpool.showMyName("Lipi");
    }
}
