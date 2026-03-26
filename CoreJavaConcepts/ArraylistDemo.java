package CoreJavaConcepts;
import java.util.ArrayList;
import java.util.List;

public class ArraylistDemo{
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<Integer>();
        int i=0;
        while(i <10){
            nums.add((int)(Math.random()*10));
            i++;
        }

        for(int num : nums){
            System.out.println(num);
        };
    }
}