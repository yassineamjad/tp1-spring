package com.tp;

import com.tp.presentation.Presentation2;
import org.junit.Test;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.Assert.assertEquals;

public class AppTest {
    @Test
    public void loadsBothConfiguredImplementations() throws Exception {
        assertEquals(200.0, Presentation2.calculate(Path.of("config.txt")), 0.001);
        Path other = Files.createTempFile("dao", ".txt");
        try {
            Files.writeString(other, "com.tp.ext.daoimpl2\ncom.tp.metier.MetierImpl\n");
            assertEquals(400.0, Presentation2.calculate(other), 0.001);
        } finally {
            Files.deleteIfExists(other);
        }
    }
}
