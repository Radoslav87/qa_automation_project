package com.reqres.ui;

import com.github.javafaker.Faker;
import com.reqres.webpages.PracticeFormPage;
import com.reqres.webpages.SubmissionModal;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static com.reqres.webpages.FormData.*;

/**
 * Automated UI tests for DemoQA Practice Form.
 * Covers positive, negative and data-driven scenarios.
 */
@Epic("UI")
@Feature("Practice Form")
public class PracticeFormTests extends BaseUITest {

    private static final String EXPECTED_HOBBIES = "Sports, Reading";
    private static final int UI_TIMEOUT = 12;

    @Test(priority = 1, description = "Submit form successfully with valid data")
    public void submitFormTest() {
        // Fill and submit the form
        new PracticeFormPage(driver, UI_TIMEOUT)
                .waitReady()
                .firstName(FIRST_NAME)
                .lastName(LAST_NAME)
                .email(EMAIL)
                .genderMale()
                .mobile(MOBILE)
                .dateOfBirth(DOB_DAY, DOB_MONTH, DOB_YEAR)
                .addSubject(SUBJECT)
                .hobbySports()
                .hobbyReading()
                .address(ADDRESS)
                .state(STATE)
                .city(CITY)
                .submit();

        // Verify the confirmation modal + table content
        SubmissionModal modal = new SubmissionModal(driver, UI_TIMEOUT);
        String table = modal.tableText();

        // Modal & header
        Assert.assertTrue(modal.title().contains("Thanks"),
                "Modal title should contain 'Thanks'.");

        // Person & contact
        Assert.assertTrue(table.contains(FIRST_NAME + " " + LAST_NAME),
                "Full name is missing in the result table.");
        Assert.assertTrue(table.contains(EMAIL),
                "Email is missing in the result table.");
        Assert.assertTrue(table.contains("Male"),
                "Gender 'Male' is missing in the result table.");

        // Subjects & hobbies
        Assert.assertTrue(table.contains(SUBJECT),
                "Subject '" + SUBJECT + "' is missing in the result table.");
        Assert.assertTrue(table.contains(EXPECTED_HOBBIES),
                "Hobbies text should be: " + EXPECTED_HOBBIES);


        // Address (DemoQA formats as 'STATE CITY', e.g. 'NCR Delhi')
        Assert.assertTrue(table.contains(STATE + " " + CITY),
                "State & City should appear as '" + STATE + " " + CITY + "'.");

        modal.close();
    }

    @Test(priority = 2, description = "Submit form with missing fields")
    public void missingFirstNameTest() {
        PracticeFormPage page = new PracticeFormPage(driver, UI_TIMEOUT)
                .waitReady()
                .lastName(LAST_NAME)
                .email(EMAIL)
                .genderMale()
                .mobile(MOBILE);

        page.submit();

        Assert.assertTrue(page.isFirstNameEmpty(),
                "First Name input should still be empty (form must not submit).");
    }

    @DataProvider(name = "users", parallel = false)
    public Object[][] users() {
        Faker f = new Faker();
        return new Object[][]{
                {f.name().firstName(), f.name().lastName(), f.internet().emailAddress()},
                {f.name().firstName(), f.name().lastName(), f.internet().emailAddress()},
                {f.name().firstName(), f.name().lastName(), f.internet().emailAddress()}
        };
    }

    @Test(dataProvider = "users", priority = 3, description = "Submit form with multiple generated users")
    public void submitFormMultipleUsersTest(String firstN, String lastN, String mail) {
        new PracticeFormPage(driver, UI_TIMEOUT)
                .waitReady()
                .firstName(firstN)
                .lastName(lastN)
                .email(mail)
                .genderMale()
                .mobile(MOBILE)
                .dateOfBirth(DOB_DAY, DOB_MONTH, DOB_YEAR)
                .addSubject(SUBJECT)
                .hobbySports()
                .address(ADDRESS)
                .state(STATE)
                .city(CITY)
                .submit();

        SubmissionModal modal = new SubmissionModal(driver, UI_TIMEOUT);
        String table = modal.tableText();

        Assert.assertTrue(table.contains(firstN + " " + lastN),
                "Generated user's full name is missing.");
        Assert.assertTrue(table.contains(mail),
                "Generated user's email is missing.");

        modal.close();
    }
}
