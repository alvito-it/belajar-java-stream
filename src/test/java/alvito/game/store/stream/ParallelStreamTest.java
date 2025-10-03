package alvito.game.store.stream;

import org.junit.jupiter.api.Test;

import java.util.stream.Stream;

public class ParallelStreamTest {
    @Test
    void testSequentialStream() {
        Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
                .forEach(value -> System.out.println("Thread " + Thread.currentThread().getName() + ": " + value));
    }

    @Test
    void testParallelStream() {
        Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
                .parallel()
                .forEach(value -> System.out.println("Thread " + Thread.currentThread().getName() + ": " + value));
    }
}
