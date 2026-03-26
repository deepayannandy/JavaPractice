package CoreJavaConcepts;

import java.util.HashMap;
import java.util.Map;

public class MapDemo {
    public static void main(String[] args){
        Map<String, Integer> students= new HashMap<>();

        students.put("Deepayan", 100);
        students.put("Lipi", 99);
        students.put("Prince", 98);

        for(String key: students.keySet()){
            System.out.println(key+" got: "+students.get(key));
        }
    }
}
