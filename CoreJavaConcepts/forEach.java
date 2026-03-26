package CoreJavaConcepts;

public class forEach{
    public static void main(String[] args){
        String[] names= {"Deepayan","Lipi","Prince"};

        for(String name : names){
            System.out.println("Hello! "+name);
        }
    }
}