package alvito.game.store.stream;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

public class RetrievingOperationTest {
    @Test
    void testLimitOperation() {
        List.of("Alvito", "Rizky", "Yudi", "Ima", "Ozi", "Haidar").stream()
                .limit(3)
                .forEach(System.out::println);
    }

    @Test
    void testSkipOperation() {
        List.of("Alvito", "Rizky", "Yudi", "Ima", "Ozi", "Haidar").stream()
                .skip(3)
                .forEach(System.out::println);
    }

    @Test
    void testTakeWhileOperation() {
        List.of("Alvito", "Rizky", "Yudi", "Ima", "Ozi", "Haidar").stream()
                .takeWhile(name -> name.length() > 4)
                .forEach(System.out::println);
    }

    @Test
    void testDropWhileOperation() {
        List.of("Alvito", "Rizky", "Yudi", "Ima", "Ozi", "Haidar").stream()
                .dropWhile(name -> name.length() > 4)
                .forEach(System.out::println);
    }

    @Test
    void testFindAnyOperation() {
        Optional<String> names = List.of("Alvito", "Rizky", "Yudi", "Ima", "Ozi", "Haidar").stream().findAny();
        names.ifPresent(System.out::println);
    }

    @Test
    void testFindFirstOperation() {
        Optional<String> names = List.of("Alvito", "Rizky", "Yudi", "Ima", "Ozi", "Haidar").stream().findFirst();
        names.ifPresent(System.out::println);
    }
}
