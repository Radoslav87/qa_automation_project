package com.reqres.api;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.config.EncoderConfig;
import io.restassured.config.JsonConfig;
import io.restassured.config.LogConfig;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.path.json.config.JsonPathConfig;
import org.testng.annotations.BeforeSuite;

/**
 * Base class for API tests.
 * Sets up RestAssured configuration, logging, and Allure reporting.
 */

public abstract class ApiBaseTest extends BaseTest {

    @BeforeSuite(alwaysRun = true)
    public void initApi() {
        // Load configuration from BaseTest (config.properties or selected env)
        super.initConfig();

        // Get base URI from config or system property
        String base = baseUri();
        if (base == null || base.isBlank()) {
            throw new IllegalStateException("Missing 'base.uri' in config or -Dbase.uri");
        }
        RestAssured.baseURI = base;

        // Basic RestAssured configuration
        RestAssured.config = RestAssured.config()
                .encoderConfig(EncoderConfig.encoderConfig()
                        .appendDefaultContentCharsetToContentTypeIfUndefined(false))
                .jsonConfig(JsonConfig.jsonConfig()
                        .numberReturnType(JsonPathConfig.NumberReturnType.BIG_DECIMAL))
                .logConfig(LogConfig.logConfig()
                        .blacklistHeader("Authorization", "x-api-key"));

        // Global filters for Allure reporting + logging
        var allure = new AllureRestAssured();
        // Full request/response logging
        if (isLogEnabled()) {
            RestAssured.replaceFiltersWith(
                    allure,
                    new RequestLoggingFilter(LogDetail.ALL),
                    new ResponseLoggingFilter(LogDetail.ALL)
            );
        } else {
            // Minimal logging – only when validation fails
            RestAssured.replaceFiltersWith(allure);
            RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
        }
    }

    // Expose apiKey() for use in steps if needed
    protected String apiKey() { return super.apiKey(); }
}
