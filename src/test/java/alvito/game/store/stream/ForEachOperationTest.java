package alvito.game.store.stream;

import org.junit.jupiter.api.Test;

import java.util.List;

public class ForEachOperationTest {
    @Test
    void testForEachOperation() {
        List.of("Alvito", "Rizky", "Yudi", "Ima", "Ozi", "Haidar").stream()
                .map(name -> {
                    System.out.println("Before change name to upper: " + name);
                    String upper = name.toUpperCase();
                    System.out.println("After change name to upper: " + upper);
                    return upper;
                })
                .forEach(name -> System.out.println("Final name: " + name));
    }

    @Test
    void testPeekOperation() {
        List.of("Alvito", "Rizky", "Yudi", "Ima", "Ozi", "Haidar").stream()
                .peek(name -> System.out.println("Before change name to upper: " + name))
                .map(String::toUpperCase)
                .peek(upper -> System.out.println("After change name to upper: " + upper))
                .forEach(name -> System.out.println("Final name: " + name));
    }
}
