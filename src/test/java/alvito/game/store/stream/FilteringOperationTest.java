package alvito.game.store.stream;

import org.junit.jupiter.api.Test;

import java.util.List;

public class FilteringOperationTest {
    @Test
    void testFilterOperation() {
        List.of("Alvito", "Rizky", "Yudi", "Ima", "Ozi", "Haidar").stream()
                .filter(name -> name.length() > 4)
                .forEach(System.out::println);

        List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10).stream()
                .filter(num -> num % 2 == 1)
                .forEach(System.out::println);
    }

    @Test
    void testDistinctOperation() {
        List.of("Alvito", "Rizky", "Yudi", "Ima", "Ozi", "Haidar", "Alvito", "Ima").stream()
                .distinct()
                .forEach(System.out::println);
    }
}
