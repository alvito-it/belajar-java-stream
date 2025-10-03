package alvito.game.store.stream;

import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.List;

public class OrderingOperationTest {
    @Test
    void testSortedOperation() {
        List.of("Alvito", "Rizky", "Yudi", "Ima", "Ozi", "Haidar").stream()
                .sorted()
                .forEach(System.out::println);
    }

    @Test
    void testSortedWithComparatorOperation() {
        Comparator<String> reverseOrder = Comparator.reverseOrder();

        List.of("Alvito", "Rizky", "Yudi", "Ima", "Ozi", "Haidar").stream()
                .sorted(reverseOrder)
                .forEach(System.out::println);
    }
}
