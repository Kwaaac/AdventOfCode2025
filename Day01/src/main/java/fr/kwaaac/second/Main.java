package fr.kwaaac.second;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {

    public void puzzle(Path input) throws IOException {
        try (var lines = Files.lines(input)) {

            var safeBreaker = new SafeBreaker();
            lines.map(line -> {
                var rotation = line.substring(0, 1);
                var movement = Integer.parseInt(line.substring(1));
                if ("L".equals(rotation)) return -1 * movement;
                else if ("R".equals(rotation)) return movement;
                else throw new AssertionError();
            }).forEach(safeBreaker::breakLoop);

            System.out.println(safeBreaker.counter());
        }
    }

    void main() throws IOException {
        var example = Paths.get("Day01", "src", "main", "resources", "example_input.txt");
        var input = Paths.get("Day01", "src", "main", "resources", "input.txt");
        puzzle(input);
    }
}
