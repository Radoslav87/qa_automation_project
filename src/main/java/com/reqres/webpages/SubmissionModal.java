package com.reqres.webpages;

import com.reqres.ui.helpers.WaitOperationHelper;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object representing the confirmation modal
 * that appears after submitting the registration form.
 */

public class SubmissionModal {

    // Helper for waits and click handling
    private final WaitOperationHelper waits;


    //Locators for modal elements

    @FindBy(id = "example-modal-sizes-title-lg")
    private WebElement title;
    @FindBy(css = ".table-responsive table")
    private WebElement table;
    @FindBy(id = "closeLargeModal")
    private WebElement closeBtn;

    /**
     * Constructor.
     * Initializes modal elements and sets up explicit waits.
     */
    public SubmissionModal(WebDriver driver, int timeoutSec){
        this.waits = new WaitOperationHelper(driver, timeoutSec);
        PageFactory.initElements(driver, this);
    }


     //Returns the modal title text (e.g. "Thanks for submitting the form")
    public String title() {
        return waits.visible(title).getText();
    }

    // Returns the whole table text (all rows/cells)
    public String tableText() {
        return waits.visible(table).getText();
    }

    //Closes the modal
    public void close() {
        waits.safeClick(closeBtn);
    }
}
