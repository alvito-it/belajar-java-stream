package alvito.game.store.stream;

import org.junit.jupiter.api.Test;

import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class PrimitiveStreamTest {
    @Test
    void testIntPrimitiveStream() {
        IntStream range = IntStream.range(1, 20);
        range.forEach(System.out::println);

        IntStream emptyStream = IntStream.empty();
        emptyStream.forEach(System.out::println);
    }

    @Test
    void testLongPrimitiveStream() {
        LongStream longStream = LongStream.of(1, 2, 3, 4, 5);
        longStream.forEach(System.out::println);
    }

    @Test
    void testDoublePrimitiveStream() {
        DoubleStream.Builder builder = DoubleStream.builder();
        builder.add(0.1).add(0.2);

        DoubleStream doubleStream = builder.build();
        doubleStream.forEach(System.out::println);
    }

    @Test
    void testPrimitiveStreamOperations() {
        IntStream.range(1, 10).average().ifPresent(System.out::println);
        IntStream.range(1, 10).mapToObj(String::valueOf).forEach(result -> System.out.println("Number " + result + " is an " + result.getClass()));
    }
}
