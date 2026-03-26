package CoreJavaConcepts;

public class array {
    public static void main(){
        int[] integerArray= new int[10];

        for(int i=0; i<integerArray.length;i++){
           integerArray[i] = (int) (Math.random()*100);
        } 

        for(int number : integerArray){
            System.out.println(number);
        }
    }
}
