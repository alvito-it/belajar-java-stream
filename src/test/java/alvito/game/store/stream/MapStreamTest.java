package alvito.game.store.stream;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Stream;

public class MapStreamTest {
    @Test
    void testMapStream() {
        List<String> students = List.of("Alvito", "Rizky", "Yudi", "Ima");
        Stream<String> streamStudents = students.stream();
        Stream<String> streamMapper = streamStudents.map(String::toUpperCase);
        streamMapper.forEach(System.out::println);
        students.forEach(System.out::println);
    }
}
