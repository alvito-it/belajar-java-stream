package alvito.game.store.stream;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

public class CreateStreamTest {
    @Test
    void testCreateEmptyOrSingleStream() {
        Stream<String> emptyStream = Stream.empty();
        emptyStream.forEach(data -> {
            System.out.println(data);
        });

        Stream<String> singleStream = Stream.of("Alvito");
        singleStream.forEach(data -> {
            System.out.println(data);
        });

        String data = null;
        Stream<String> emptyOrNotStream = Stream.ofNullable(data);
        emptyOrNotStream.forEach(item -> {
            System.out.println(item);
        });
    }

    @Test
    void testCreateArrayStream() {
        Stream<String> stringStream = Stream.of("Muhammad", "Alvito", "Madisyahputra");
        stringStream.forEach(data -> {
            System.out.println(data);
        });

        Stream<Integer> integerStream = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
        integerStream.forEach(data -> {
            System.out.println(data);
        });

        String[] arrayString = new String[] {
                "Muhammad", "Alvito", "Madisyahputra"
        };
        Stream<String> arrayStream = Arrays.stream(arrayString);
        arrayStream.forEach(data -> {
            System.out.println(data);
        });
    }

    @Test
    void testCreateCollectionStream() {
        Collection<String> collection = List.of("Muhammad", "Alvito", "Madisyahputra");
        Stream<String> collectionStream = collection.stream();
        collectionStream.forEach(System.out::println);

        Stream<String> collectionStream2 = collection.stream();
        collectionStream2.forEach(System.out::println);
    }

    @Test
    void testCreateInfiniteStream() {
        Stream<String> stringStream = Stream.generate(() -> "Alvito");
        // stringStream.forEach(System.out::println);

        Stream<Integer> integerStream = Stream.iterate(1, value -> value + 1);
        // integerStream.forEach(System.out::println);
    }
}
