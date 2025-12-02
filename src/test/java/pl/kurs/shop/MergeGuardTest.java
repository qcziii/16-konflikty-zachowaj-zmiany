package pl.kurs.shop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

/**
 * Guards against the two most common ways of "solving" a conflict:
 * leaving conflict markers in a file and deleting the other side's tests.
 */
@DisplayName("Strażnik merge'a")
class MergeGuardTest {

    private static final Pattern MARKER = Pattern.compile("^(<{7}|>{7}|\\|{7})( .*)?$|^={7}$");

    @Test
    @DisplayName("Brak znaczników konfliktu (<<<<<<< ======= >>>>>>>) w plikach projektu")
    void noConflictMarkers() throws IOException {
        List<String> found = new ArrayList<>();
        List<Path> files = new ArrayList<>();
        files.add(Path.of("pom.xml"));
        try (Stream<Path> src = Files.walk(Path.of("src"))) {
            src.filter(Files::isRegularFile).forEach(files::add);
        }
        for (Path file : files) {
            List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
            for (int i = 0; i < lines.size(); i++) {
                if (MARKER.matcher(lines.get(i)).matches()) {
                    found.add(file.toString().replace('\\', '/') + ":" + (i + 1));
                }
            }
        }
        assertTrue(found.isEmpty(), "Znaczniki konfliktu w: " + found);
    }

    @Test
    @DisplayName("Testy obu programistów są w projekcie (nikt nie usunął cudzych testów)")
    void testsOfBothSidesArePresent() throws IOException {
        Properties exercise = new Properties();
        try (InputStream in = getClass().getResourceAsStream("/cwiczenie.properties")) {
            if (in == null) {
                return; // main branch: no exercise
            }
            exercise.load(new java.io.InputStreamReader(in, StandardCharsets.UTF_8));
        }
        String required = exercise.getProperty("wymagane-testy", "");
        List<String> missing = new ArrayList<>();
        for (String name : required.split(",")) {
            name = name.trim();
            if (name.isEmpty()) {
                continue;
            }
            try {
                Class.forName("pl.kurs.shop." + name);
            } catch (ClassNotFoundException e) {
                missing.add(name);
            }
        }
        if (!missing.isEmpty()) {
            fail("Brakuje klas testowych: " + missing + ". Testy drugiej strony są częścią jej pracy, nie wolno ich usuwać.");
        }
    }
}
