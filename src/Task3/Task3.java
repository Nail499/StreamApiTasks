package Task3;

import java.util.ArrayList;
import java.util.List;

public class Task3 {


    public static void main(String[] args) {
        List<String> sozler = new ArrayList<String>(List.of("nail","ibadov","vuqar"));
        sozler.stream()
                .map(soz->soz.toUpperCase())
                .forEach(System.out::println);
    }
}
