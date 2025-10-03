package alvito.game.store.stream;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class GroupingByTest {
    @Test
    void testGroupingBy() {
        Map<String, List<Integer>> map1 = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10).collect(Collectors.groupingBy(number -> number % 2 == 0 ? "Genap" : "Ganjil"));
        System.out.println(map1);

        Map<String, List<String>> map2 = Stream.of("Alvito", "Rizky", "Yudi", "Ima", "Ozi", "Haidar").collect(Collectors.groupingBy(name -> name.length() > 4 ? "Panjang" : "Pendek"));
        System.out.println(map2);
    }

    @Test
    void testPartitioningBy() {
        Map<Boolean, List<Integer>> map1 = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10).collect(Collectors.partitioningBy(number -> number % 2 == 0));
        System.out.println(map1);

        Map<Boolean, List<String>> map2 = Stream.of("Alvito", "Rizky", "Yudi", "Ima", "Ozi", "Haidar").collect(Collectors.partitioningBy(name -> name.length() > 4));
        System.out.println(map2);
    }
}
