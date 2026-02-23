package Task4;

import java.util.ArrayList;
import java.util.List;

public class Task4 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(List.of(2,4,5,6,7,8));

        List<Integer> newlist = new ArrayList<>();
        list.stream()
                .map(listt->listt*listt)
                .forEach(newlist::add);
        System.out.println(newlist);

    }
}
