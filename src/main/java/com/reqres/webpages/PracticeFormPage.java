package com.reqres.webpages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object for DemoQA "Practice Form".
 * Keeps actions simple and robust across Chrome/Firefox.
 * Inherits waits and helpers from BasePageUI.
 */
public class PracticeFormPage extends BasePageUI {

    public PracticeFormPage(WebDriver driver, int timeoutSec) {
        super(driver, timeoutSec);
    }

    // ---------- Elements ----------

    @FindBy(id = "firstName")
    private WebElement firstName;

    @FindBy(id = "lastName")
    private WebElement lastName;

    @FindBy(id = "userEmail")
    private WebElement email;

    @FindBy(css = "label[for='gender-radio-1']")
    private WebElement genderMale;

    @FindBy(id = "userNumber")
    private WebElement mobile;

    @FindBy(id = "dateOfBirthInput")
    private WebElement dobInput;

    @FindBy(id = "subjectsContainer")
    private WebElement subjectsContainer;

    @FindBy(id = "subjectsInput")
    private WebElement subjectsInput;

    @FindBy(css = "label[for='hobbies-checkbox-1']")
    private WebElement hobbySports;

    @FindBy(css = "label[for='hobbies-checkbox-2']")
    private WebElement hobbyReading;

    @FindBy(id = "currentAddress")
    private WebElement address;

    @FindBy(id = "state")
    private WebElement stateContainer;

    @FindBy(id = "city")
    private WebElement cityContainer;

    @FindBy(id = "submit")
    private WebElement submitBtn;

    // ---------- Actions ----------

    /** Fill first name. */
    public PracticeFormPage firstName(String value) {
        visible(firstName).clear();
        firstName.sendKeys(value);
        return this;
    }

    /** Fill last name. */
    public PracticeFormPage lastName(String value) {
        visible(lastName).clear();
        lastName.sendKeys(value);
        return this;
    }

    /** Fill email. */
    public PracticeFormPage email(String value) {
        visible(email).clear();
        email.sendKeys(value);
        return this;
    }

    /** Select gender Male (label click because the input is hidden). */
    public PracticeFormPage genderMale() {
        safeClick(genderMale);
        return this;
    }

    /** Fill mobile number. */
    public PracticeFormPage mobile(String value) {
        visible(mobile).clear();
        mobile.sendKeys(value);
        return this;
    }

    /**
     * Set date of birth by typing "DD MMM YYYY" (e.g., "01 Jan 1990").
     * Removes 'readonly' if present to allow typing.
     */
    public PracticeFormPage dateOfBirth(String day, String mon, String year) {
        scrollIntoView(dobInput);
        safeClick(dobInput);
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].removeAttribute('readonly');", dobInput);
        } catch (Exception ignored) {
            // best-effort: on some runs the input is already editable
        }
        dobInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        dobInput.sendKeys(String.format("%s %s %s", day, mon, year));
        dobInput.sendKeys(Keys.ENTER);
        return this;
    }

    /** Adds a subject by clicking the actual option from the dropdown (more reliable in Firefox). */
    public PracticeFormPage addSubject(String subject) {
        // Focus the subjects input
        scrollIntoView(subjectsContainer);
        WebElement input = visible(subjectsInput);
        input.click();
        input.clear(); // in case something is prefilled
        input.sendKeys(subject);

        // Wait for the react-select option and click it
        // react-select renders options with ids like: react-select-2-option-0/1/2...
        By option = By.xpath("//div[contains(@id,'react-select-2-option') and contains(normalize-space(), '" + subject + "')]");
        WebElement opt = visible(option);
        safeClick(opt);

        // Confirm the chip (tag) is rendered OR the text appears in container
        // Using chip is the most deterministic way here
        By chip = By.xpath("//div[@id='subjectsContainer']//div[contains(@class,'multi-value__label') and normalize-space()='" + subject + "']");
        visible(chip);
        return this;
    }

    /** Check hobby Sports. */
    public PracticeFormPage hobbySports() {
        safeClick(hobbySports);
        return this;
    }

    /** Check hobby Reading. */
    public PracticeFormPage hobbyReading() {
        safeClick(hobbyReading);
        return this;
    }

    /** Fill current address. */
    public PracticeFormPage address(String value) {
        visible(address).clear();
        address.sendKeys(value);
        return this;
    }

    /**
     * Select state from the react-select dropdown by clicking the real option.
     */
    public PracticeFormPage state(String stateText) {
        scrollIntoView(stateContainer);
        safeClick(stateContainer);
        WebElement opt = visible(By.xpath(
                "//div[contains(@id,'react-select-3-option') and normalize-space()='" + stateText + "']"));
        safeClick(opt);
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions
                .textToBePresentInElement(stateContainer, stateText));
        return this;
    }

    /**
     * Select city from the react-select dropdown (requires state selected).
     */
    public PracticeFormPage city(String cityText) {
        scrollIntoView(cityContainer);
        safeClick(cityContainer);
        WebElement opt = visible(By.xpath(
                "//div[contains(@id,'react-select-4-option') and normalize-space()='" + cityText + "']"));
        safeClick(opt);
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions
                .textToBePresentInElement(cityContainer, cityText));
        return this;
    }

    /**
     * Click Submit. Uses safeClick and removes sticky ads just before the click.
     */
    public void submit() {
        removeAds();                 // best-effort layout cleanup
        scrollIntoView(submitBtn);   // avoid footer overlap
        safeClick(submitBtn);
    }

    /** Return true if the First Name field is empty (used in negative tests). */
    public boolean isFirstNameEmpty() {
        return firstName.getAttribute("value").isEmpty();
    }

    /** Wait until the form is ready (First Name visible). */
    public PracticeFormPage waitReady() {
        visible(By.id("firstName"));
        return this;
    }
}