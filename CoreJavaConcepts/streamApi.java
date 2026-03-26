package CoreJavaConcepts;

import java.util.ArrayList;
import java.util.List;

public class streamApi {
    public static void main(String[] args){
        List<Integer> nums = new  ArrayList<Integer>();
        for (int i=0;i<20;i++){
            nums.add((int)(Math.random()*10));
        }
        System.out.println("Generated Numbers");
        nums.forEach(n->System.out.print(n+"\t"));

        List<Integer> evenNums= nums.stream().filter(n-> n%2==0).filter(n->n!=0).toList();
         System.out.println("\neven Numbers");
        evenNums.forEach(n-> System.out.print(n+"\t"));
    }
}