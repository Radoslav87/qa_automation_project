package com.reqres.ui.helpers;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * Central place to create WebDriver instances.
 * Supports Chrome/Firefox + headless mode via -Dheadless=true.
 */
public final class DriverUtils {

    private DriverUtils() {}

    /** Create a WebDriver instance based on the browser name. */
    public static WebDriver create(String browser) {
        String name = browser == null ? "chrome" : browser.trim().toLowerCase();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        switch (name) {
            case "firefox":
                return createFirefox(headless);
            case "chrome":
            default:
                return createChrome(headless);
        }
    }

    /** Configure and return ChromeDriver. */
    private static WebDriver createChrome(boolean headless) {
        WebDriverManager.chromedriver()
                .setup();

        ChromeOptions opts = new ChromeOptions();
        // Stable defaults
        opts.setAcceptInsecureCerts(true);
        opts.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        // Force English UI and mute notifications
        opts.addArguments("--lang=en-US", "--disable-notifications");

        // Headless toggle (optional)
        if (headless) {
            // Headless mode for recent Chrome versions
            opts.addArguments("--headless=new", "--window-size=1920,1080");
        } else {
            opts.addArguments("--start-maximized");
        }
        return new ChromeDriver(opts);
    }

    /** Configure and return FirefoxDriver. */
    private static WebDriver createFirefox(boolean headless) {
        WebDriverManager.firefoxdriver()
                .setup();

        FirefoxOptions opts = new FirefoxOptions();
        // Headless toggle (optional)
        if (headless) {
            opts.addArguments("-headless");
        }

        // Stable defaults
        opts.setAcceptInsecureCerts(true);

        // Force English UI (useful for text assertions).
        // Buttons or messages could appear in Bulgarian instead of English.
        opts.addPreference("intl.accept_languages", "en-US,en");
        // Disable web notifications to prevent permission popups that block clicks or inputs
        opts.addPreference("dom.webnotifications.enabled", false);

        return new FirefoxDriver(opts);
    }
}
