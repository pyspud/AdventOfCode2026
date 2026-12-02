package io.github.pyspud.adventof.code2026;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public interface Utils {

    @SuppressWarnings("java:S112")
    static Stream<String> inputLines(String resource) {
        try {
            var inputFile = Path.of(Utils.class.getResource(resource).toURI());
            if (!Files.exists(inputFile)) {
                throw new RuntimeException(resource+" Not found");
            }

            return Files.lines(inputFile);
        } catch (IOException | URISyntaxException e) {
            return Stream.empty();
        }
    }
}
