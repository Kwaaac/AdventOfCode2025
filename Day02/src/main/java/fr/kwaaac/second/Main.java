package fr.kwaaac.second;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

public class Main {

    public void puzzle(Path input) throws IOException {
        try (var lines = Files.lines(input)) {
            var ranges = lines.flatMap(line -> Arrays.stream(line.split(",")))
                    .map(Range::from)
                    .mapToLong(Range::countInvalidIDs)
                    .sum();

            System.out.println("ranges = " + ranges);
        }
    }

    void main() throws IOException {
        var example = Paths.get("Day02", "src", "main", "resources", "example_input.txt");
        var input = Paths.get("Day02", "src", "main", "resources", "input.txt");
        puzzle(input);
    }
}
