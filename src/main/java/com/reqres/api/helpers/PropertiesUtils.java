package com.reqres.api.helpers;

import java.io.InputStream;
import java.util.Properties;

/**
 * Utility class for loading .properties files from the classpath.
 * Used for environment-specific configurations (test, dev, prod, etc.).
 */

public final class PropertiesUtils {
    private PropertiesUtils() {}

    public static Properties loadProps(String classpathFile) {
        try (InputStream is = Thread.currentThread()
                .getContextClassLoader()
                .getResourceAsStream(classpathFile)) {

            if (is == null) {
                throw new IllegalStateException(classpathFile + " not found on test classpath");
            }
            Properties p = new Properties();
            p.load(is);
            return p;
        } catch (Exception e) {
            throw new RuntimeException("Failed to load " + classpathFile, e);
        }
    }
}
