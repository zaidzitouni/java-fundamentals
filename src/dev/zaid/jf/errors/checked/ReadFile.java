package dev.zaid.jf.errors.checked;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ReadFile {
    static void main() throws IOException {    // declared
        String text = Files.readString(
                Path.of("src/dev/zaid/jf/errors/checked/readings.csv")
        );
        IO.println(text);
    }
}
