package Task2;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task2 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4, 5));

        Map<String, List<Integer>> map = list.stream()
                .collect(Collectors.groupingBy(
                        n -> n % 2 == 0 ? "Cut" : "Tek"
                ));
        System.out.println(map);
    }
}
