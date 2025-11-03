package com.reqres.ui;

import com.reqres.ui.helpers.DriverUtils;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

/**
 * Base class for all UI tests.
 * Starts a fresh WebDriver before each test and quits it after.
 * Also writes basic environment info for Allure at the end of the suite.
 */
public class BaseUITest {
    protected WebDriver driver;

    /**
     * Sets up WebDriver before each test method.
     * Accepts optional TestNG parameters (browser, baseUrl, headless).
     */
    @BeforeMethod(alwaysRun = true)
    @Parameters({"browser", "baseUrl", "headless"})
    public void setUp(@Optional("chrome") String browser,
                      @Optional("https://demoqa.com/automation-practice-form") String baseUrl,
                      @Optional("false") String headless) {

        // Make 'headless' available to DriverUtils (defaults to false)
        System.setProperty("headless", System.getProperty("headless", headless));

        // Save selected values so the @AfterSuite can write them to Allure
        System.setProperty("base.url", baseUrl);
        System.setProperty("ui.last.browser", browser);

        // Create browser driver (Chrome or Firefox)
        driver = DriverUtils.create(browser);

        // Basic timeouts
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));

        // Open target URL
        driver.get(baseUrl);
    }

    /**
     * Cleans up WebDriver after each test method.
     * Ensures browser closes even if the test fails.
     */
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    /**
     * Writes environment details for Allure once per UI suite run.
     * Shows which environment and browser were used.
     */
    @AfterSuite(alwaysRun = true)
    public void writeAllureEnvironment() {
        try {
            String dir = System.getProperty("allure.results.directory", "target/allure-results");
            Path outDir = Path.of(dir);
            Files.createDirectories(outDir);
            Path env = outDir.resolve("environment.properties");
            try (PrintWriter w = new PrintWriter(Files.newBufferedWriter(env))) {
                w.println("environment=" + System.getProperty("env", "default"));
                w.println("base.url="   + System.getProperty("base.url", ""));
                w.println("ui.browser=" + System.getProperty("ui.last.browser", ""));
            }
        } catch (Exception ignored) {
            // keep tests green even if report file cannot be written
        }
    }
}