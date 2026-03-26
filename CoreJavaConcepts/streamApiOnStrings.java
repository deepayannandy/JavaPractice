package CoreJavaConcepts;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class streamApiOnStrings {
    public static void main(String[] args){
        List<String> nameList= Arrays.asList("Deepayan Nandy","Lipi Kumari","Prince Kausal");
        Optional<String> sortestString= nameList.stream().min(Comparator.comparingInt(String::length));
        sortestString.ifPresent(name-> System.out.println(name));

    }
}
