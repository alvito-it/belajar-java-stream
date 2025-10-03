package alvito.game.store.stream;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CollectorsTest {
    Stream<String> getStream() {
        return Stream.of("Alvito", "Rizky", "Yudi", "Ima", "Ozi", "Haidar");
    }

    @Test
    void testCollectionConversion() {
        Set<String> stringSet = getStream().collect(Collectors.toSet());
        System.out.println("Set: " + stringSet);
        Set<String> immutableSet = getStream().collect(Collectors.toUnmodifiableSet());
        System.out.println("Immutable Set: " + immutableSet);

        List<String> stringList = getStream().collect(Collectors.toList());
        System.out.println("List: " + stringList);
        List<String> immutableList = getStream().collect(Collectors.toUnmodifiableList());
        System.out.println("Immutable List: " + immutableList);
    }

    @Test
    void testMapConversion() {
        Map<String, Integer> map = getStream().collect(Collectors.toMap(key -> key, String::length));
        System.out.println("Map: " + map);
    }
}
