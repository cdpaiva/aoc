import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.Comparator;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day01p1 {

    record Item(int id) {}

    public static void main(String[] args) throws IOException {
        try (var lines = Files.lines(Path.of(args[0]))) {
            Long topThree = lines
                .map(line -> Integer.parseInt(line.trim()))
                .map(line -> new Item(line))
                .collect(Collectors.groupingBy(
                    Function.identity(),
                    Collectors.counting()
                ))
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .mapToLong(e -> e.getKey().id())
                .reduce(1L, (a, b) -> a * b);

            System.out.println(topThree);
        }
    }
}
