package alvito.game.store.stream;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Stream;

public class StreamPipelineTest {
    @Test
    void testCreateStreamPipeline() {
        // JARANG DIGUNAKAN CARA SEPERTI INI
        List<String> names = List.of("Muhammad", "Alvito", "Madisyahputra");
        Stream<String> streamNames = names.stream();
        Stream<String> streamUpper = streamNames.map(String::toUpperCase);
        Stream<String> streamMr = streamUpper.map(name -> "Mr. " + name);
        streamMr.forEach(System.out::println);
    }

    @Test
    void testCreateStreamPipelineMostly() {
        List<String> names = List.of("Muhammad", "Alvito", "Madisyahputra");
        names.stream()
                .map(String::toUpperCase)
                .map(name -> "Mr. " + name)
                .forEach(System.out::println);
    }
}
