package CoreJavaConcepts;
import java.util.HashSet;
import java.util.Set;

public class SetDemo {
    public static void main(String[] args){
        Set<String> nameSet= new HashSet<String>();

        nameSet.add("Deepayan Nandy");
        nameSet.add("Lipi Nandy");
        nameSet.add("Prince");
        nameSet.add("Deepayan Nandy");

        for (String name: nameSet){
            System.out.println(name);
        }
    }
}
