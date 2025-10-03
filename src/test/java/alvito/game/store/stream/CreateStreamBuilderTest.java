package alvito.game.store.stream;

import org.junit.jupiter.api.Test;

import java.util.stream.Stream;

public class CreateStreamBuilderTest {
    @Test
    void testCreateStreamBuilder() {
        Stream.Builder<String> builder = Stream.builder();
        builder.accept("Muhammad");
        builder.add("Alvito").add("Madisyahputra");

        Stream<String> stringStream = builder.build();
        stringStream.forEach(System.out::println);
    }

    @Test
    void testCreateStreamBuilderSimplify() {
        Stream<Object> stringStream = Stream.builder().add("Muhammad").add("Alvito").add("Madisyahputra").build();
        stringStream.forEach(System.out::println);
    }
}
