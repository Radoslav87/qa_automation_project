package com.reqres.api.helpers;

import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

/**
 * Helper class responsible for executing HTTP requests using RestAssured.
 * Keeps all request execution logic in one place.
 */

public class RequestOperationsHelper {

    // Sends a request with the given HTTP method and specification

    private Response sendRequest(RequestSpecification req, Method method) {
        return given()
                .spec(req)
                .when()
                .request(method);
    }

    // Sends a POST request using the provided RequestSpecification.
    public Response sendPostRequest(RequestSpecification req) {
        return sendRequest(req, Method.POST);
    }
}
