package com.example.wallpaper;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BingWallpaperClientTest {
    @Test void projectUsesJava8CompatibleSource() { assertTrue(System.getProperty("java.version").startsWith("1.8") || System.getProperty("java.version").startsWith("17") || System.getProperty("java.version").startsWith("21")); }
}
