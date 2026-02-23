package Task5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task5 {
    public static void main(String[] args) {
        List<String> sozler =  new ArrayList<>(List.of("Salam","Necesen"));

        Map<Character,List<String>> map =
                sozler.stream()
                        .collect(Collectors.groupingBy(n->n.charAt(0)));
        System.out.println(map);
    }
}
