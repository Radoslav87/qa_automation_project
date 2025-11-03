package com.reqres.api.steps;

import com.reqres.api.dto.CreateUserRequestDTO;
import com.reqres.api.dto.CreateUserResponseDTO;
import com.reqres.api.factory.CreateUserFactory;
import com.reqres.api.helpers.CustomRequestSpecification;
import com.reqres.api.helpers.RequestOperationsHelper;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;

import static com.reqres.api.constants.BasePathConstants.POST_USERS;

public class CreateUserSteps {

    /**
     * Step class that defines reusable API actions related to user creation.
     * Encapsulates request setup, execution, and response validation.
     */

    private final RequestOperationsHelper requestOperationsHelper;
    private final CustomRequestSpecification requestSpecification;
    private final CreateUserFactory factory;

   // Initializes request helpers and sets the base configuration.

    public CreateUserSteps(String baseUri, String apiKey) {
        requestOperationsHelper = new RequestOperationsHelper();
        requestSpecification = new CustomRequestSpecification();
        factory= new CreateUserFactory();

        // Base setup for ReqRes API
        requestSpecification.addBaseUri(baseUri);
        requestSpecification.addBasePath(POST_USERS);
        requestSpecification.setContentType(ContentType.JSON);
        requestSpecification.setAccept(ContentType.JSON);
        requestSpecification.addHeader("x-api-key", apiKey);
    }

    //Executes POST /api/users and returns a deserialized response DTO.

    @Step("Create user successfully with name='{name}' and job='{job}'")
    public CreateUserResponseDTO createUser(String name, String job) {
        Response response = createUserResponse(name, job, HttpStatus.SC_CREATED);
        return response.as(CreateUserResponseDTO.class);
    }

    //Builds payload, sends the request, and validates the response status.

    private Response createUserResponse(String name, String job, int expectedStatusCode) {
        // 1) Build request body via the factory
        CreateUserRequestDTO body = factory.createUserRequest(name, job);

        // 2) Attach body to the request
        requestSpecification.addBodyToRequest(body);

        // 3) Send POST request using the helper
        Response response = requestOperationsHelper.sendPostRequest(requestSpecification.getSpec());

        // 4) Validate response status
        response.then().statusCode(expectedStatusCode);

        return response;
    }
}