package com.reqres.api;

import com.reqres.api.dto.CreateUserResponseDTO;
import com.reqres.api.steps.CreateUserSteps;
import io.qameta.allure.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

@Epic("Reqres API")
@Feature("Users")
public class PostCreateUserTest extends ApiBaseTest {

    private CreateUserSteps steps;

    @BeforeClass(alwaysRun = true)
    public void setup() {
        // Use base URI and API key provided by ApiBaseTest (loaded from config)
        steps = new CreateUserSteps(baseUri(), apiKey());
    }

    @Test(description = "Successful creation of a user")
    @Story("Create User")
    @Severity(SeverityLevel.CRITICAL)
    public void createUserTest() {

        String name = "Test User";
        String job  = "Automation Tester";

        // Act (status code 201 is asserted inside the step)
        CreateUserResponseDTO response = steps.createUser(name,job);

        // Assert (softly)
        SoftAssert softAssert = new SoftAssert();

        // Repeated fields present and correct
        softAssert.assertEquals(response.getName(), name, "name should match request");
        softAssert.assertEquals(response.getJob(), job, "job should match request");

        // id present and looks reasonable
        softAssert.assertNotNull(response.getId(), "id should not be null");
        softAssert.assertFalse(response.getId().isBlank(), "id should not be blank");

        // createdAt present
        softAssert.assertNotNull(response.getCreatedAt(), "createdAt should not be null");

        softAssert.assertAll();
    }
}
