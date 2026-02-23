package Task1;

import java.util.ArrayList;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

public class Length {
    public static void main(String[] args) {
        List<String> sozler = new ArrayList<>(List.of("Nurlan","Nail","Famil","Turqay","Tahir"));
       IntSummaryStatistics stats= sozler.stream()
                .filter(x->x.length()>5)
                .collect(Collectors.summarizingInt(String::length));

        System.out.println("Soz sayi : " + stats.getCount());
        System.out.println("Orta uzunluq : " + stats.getAverage());




    }
}
