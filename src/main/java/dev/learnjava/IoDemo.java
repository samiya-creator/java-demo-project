package dev.learnjava;

import java.nio.file.Files;
import java.nio.file.Path;

public final class IoDemo {
    private IoDemo() {}
    public static void run() throws Exception {
        BasicsDemo.heading("12. File I/O and NIO.2");
        Path file = Files.createTempFile("java-demo-project-", ".txt");
        Files.writeString(file, "Java NIO.2\nRead and write files safely.");
        System.out.println("file=" + file.getFileName());
        System.out.println(Files.readString(file));
        Files.deleteIfExists(file);
    }
}
