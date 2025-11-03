package com.reqres.webpages;

import com.reqres.ui.helpers.WaitOperationHelper;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

/**
 * Base class for all UI Page Objects.
 * - Extends WaitOperationHelper to reuse waiting & click utilities.
 * - Initializes WebElements via PageFactory.
 * - Optionally cleans up page layout (removes ads/footers that block interactions).
 */

public abstract class BasePageUI extends WaitOperationHelper {

    //Active WebDriver instance for the current page.
    protected final WebDriver driver;


    protected BasePageUI(WebDriver driver, int timeoutSec) {
        super(driver, timeoutSec);
        this.driver = driver;
        PageFactory.initElements(driver, this);
        removeAds();
    }

     /**Removes fixed banners and footers injected by demo sites
     *(like DemoQA) that may overlap with buttons or form fields.
    */
    protected void removeAds() {
        try {
            ((JavascriptExecutor) driver).executeScript("document.getElementById('fixedban')?.remove();");
            ((JavascriptExecutor) driver).executeScript("document.querySelector('footer')?.remove();");
        } catch (Exception ignored) {}
    }
}
