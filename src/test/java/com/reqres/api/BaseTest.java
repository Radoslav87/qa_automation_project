package com.reqres.api;

import com.reqres.api.helpers.PropertiesUtils;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public abstract class BaseTest {

    // In-memory configuration used across tests
    private static final Properties CONFIG = new Properties();

    // Remember which env was selected (default|test|dev) for reporting
    private static String ENV_NAME = "default";

    @BeforeSuite(alwaysRun = true)
    public void initConfig() {
        // Select config file by -Denv=default|test|dev (default if missing)
        ENV_NAME = System.getProperty("env", "default");
        final String file = switch (ENV_NAME) {
            case "test" -> "config-test.properties";
            case "dev"  -> "config-dev.properties";
            default     -> "config.properties";
        };

        // Load properties from classpath (src/test/resources)
        Properties loaded = PropertiesUtils.loadProps(file);
        CONFIG.clear();
        CONFIG.putAll(loaded);
    }

    // Read config with optional JVM override (-Dkey=value)
    protected String cfg(String key) {
        String sys = System.getProperty(key);
        return (sys != null && !sys.isBlank()) ? sys : CONFIG.getProperty(key);
    }

    // Read config with default value
    protected String cfg(String key, String def) {
        String sys = System.getProperty(key);
        if (sys != null && !sys.isBlank()) return sys;
        String val = CONFIG.getProperty(key);
        return (val != null && !val.isBlank()) ? val : def;
    }

    // Shortcuts used by API tests
    protected String baseUri()        { return cfg("base.uri"); }
    protected String apiKey()         { return cfg("api.key"); }
    protected boolean isLogEnabled()  { return Boolean.parseBoolean(cfg("isLogEnabled", "true")); }

    // Write environment info into Allure results
    @AfterSuite(alwaysRun = true)
    public void writeAllureEnvironment() {
        try {
            String dir = System.getProperty("allure.results.directory", "target/allure-results");
            Path outDir = Path.of(dir);
            Files.createDirectories(outDir);
            Path env = outDir.resolve("environment.properties");
            try (PrintWriter w = new PrintWriter(Files.newBufferedWriter(env))) {
                w.println("environment=" + ENV_NAME);
                w.println("base.uri=" + baseUri());
            }
        } catch (Exception ignored) { /* keep tests green even if report write fails */ }
    }
}