package alvito.game.store.stream;

import org.junit.jupiter.api.Test;

import java.util.List;

public class CheckOperationTest {
    @Test
    void testAnyMatch() {
        boolean match = List.of("Alvito", "Rizky", "Yudi", "Ima", "Ozi", "Haidar").stream()
                .anyMatch(name -> name.length() > 5);

        System.out.println(match);
    }

    @Test
    void testAllMatch() {
        boolean match = List.of("Alvito", "Rizky", "Yudi", "Ima", "Ozi", "Haidar").stream()
                .allMatch(name -> name.length() > 5);

        System.out.println(match);
    }

    @Test
    void testNoneMatch() {
        boolean match = List.of("Alvito", "Rizky", "Yudi", "Ima", "Ozi", "Haidar").stream()
                .noneMatch(name -> name.length() > 5);

        System.out.println(match);
    }
}
