package dev.zaid.jf.errors.checked;

import java.nio.file.Files;
import java.nio.file.Path;

public class CheckFile {
    static void main() {
        IO.println(Path.of("").toAbsolutePath());
        Path readings = Path.of("src/dev/zaid/jf/errors/checked/readings.csv");
        IO.println(readings.toAbsolutePath());
        IO.println(Files.exists(readings));
    }
}
