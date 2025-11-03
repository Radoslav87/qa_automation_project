package com.reqres.ui.helpers;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


/**
 * Helper class for common Selenium wait operations.
 * Centralizes WebDriverWait usage and JavaScript click handling.
 */

public class WaitOperationHelper {

    // The active WebDriver instance for the current test.
    protected final WebDriver driver;

    // WebDriverWait used to synchronize interactions.
    protected final WebDriverWait wait;


    /**
     * Constructor.
     * @param driver      WebDriver instance.
     * @param timeoutSec  Timeout in seconds for explicit waits.
     */
    public WaitOperationHelper(WebDriver driver, int timeoutSec) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSec));
    }

    //Wait until an element located by the locator becomes visible.
    public WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    //Wait until an element located by the locator is clickable.
    public WebElement clickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // ---------- Waits using WebElements (@FindBy fields) ----------

    //Wait until the element becomes visible.
    public WebElement visible(WebElement el) {
        return wait.until(ExpectedConditions.visibilityOf(el));
    }

    //Wait until the element becomes visible.
    public WebElement clickable(WebElement el) {
        return wait.until(ExpectedConditions.elementToBeClickable(el));
    }

    /**
     * Performs a click safely with a wait and JS fallback.
     * Regular click is used first for realistic user interaction.
     * If the element is hidden (e.g. submit/close buttons covered by footer),
     * use JavaScript to click to ensure the action executes.
     */
    public void safeClick(WebElement el) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(el)).click();
        } catch (Exception e) {
            //if we have overlays
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
        }
    }

    /** Scroll the element into view (center) to avoid footers or ads covering it. */
    public void scrollIntoView(WebElement el) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center', inline:'center'});", el);
    }
}