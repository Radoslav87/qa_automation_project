package com.reqres.api.helpers;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

/**
 * Helper class for building RestAssured RequestSpecifications in a clean, reusable way.
 * Centralizes common setup for all API requests.
 */

public class CustomRequestSpecification {

    private final RequestSpecBuilder builder = new RequestSpecBuilder();

    //Sets the base URI (https://reqres.in).
    public void addBaseUri(String baseUri) {
        builder.setBaseUri(baseUri);
    }

    //Sets the base path (e.g. /api/users).
    public void addBasePath(String basePath) {
        builder.setBasePath(basePath);
    }

    //Defines request content type (JSON, XML, etc.)
    public void setContentType(ContentType contentType) {
        builder.setContentType(contentType);
    }

    //Defines accepted response content type.
    public void setAccept(ContentType contentType) {
        builder.setAccept(contentType);
    }

    //Adds a custom header to the request.
    public void addHeader(String key, String value) {
        builder.addHeader(key, value);
    }

    //Attaches a request body object (e.g. DTO).
    public void addBodyToRequest(Object body) {
        builder.setBody(body);
    }

    //Quick setup for ReqRes API – JSON + x-api-key header.
    public void applyReqresDefaults(String apiKey) {
        setContentType(ContentType.JSON);
        setAccept(ContentType.JSON);
        addHeader("x-api-key", apiKey);
    }

    //Returns the built RequestSpecification for use in requests.
    public RequestSpecification getSpec() {
        return builder.build();
    }
}