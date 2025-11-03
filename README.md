_# REST API & UI Automated Test Exercise

## Overview
This project contains two automated testing modules:

1. Task 1 – REST API tests for the [Reqres.in](https://reqres.in) public API.  
   Demonstrates REST Assured + TestNG + Allure integration.

2. Task 2 – UI tests for the [DemoQA Practice Form](https://demoqa.com/automation-practice-form).  
   Demonstrates Selenium WebDriver + TestNG + Allure + Page Object Model.

## Tech Stack
 
-Language:Java 21 
- Build Tool: Maven 
- Test Framework:TestNG 
- API Automation:Rest Assured 
- UI Automation:Selenium WebDriver 
- Reporting:Allure Reports 
- Utilities:Lombok, Java Faker
- Patterns:Page Object Model (POM), Step abstraction, Config factory

## Project Layout:

API (package com.reqres.api)

constants:
1/BasePathConstants – keeps endpoint paths (e.g., /api/users).
2/Dto-CreateUserRequestDTO, CreateUserResponseDTO – request/response POJOs.
3/Factory-CreateUserFactory – small builder for request payloads.
4/Helpers-CustomRequestSpecification – reusable RestAssured spec builder.
-RequestOperationsHelper – sends requests (POST).
-PropertiesUtils – loads *.properties by env.
5/Steps-CreateUserSteps – “business” steps around the Create User flow.
6/Tests-BaseTest – loads environment config + writes Allure env.
-ApiBaseTest – global config & logging.
-PostCreateUserTest – POST /api/users happy path.

UI (package com.reqres.ui):

1/Webpages (POM)
-BasePageUI – driver + common waits.
-PracticeFormPage – actions on the form.
-SubmissionModal – assertions/helpers for the result dialog.
-FormData – small class for user data.
2/Helpers
-DriverUtils – starts Chrome/Firefox (+headless flag).
-WaitOperationHelper – explicit waits.
3/tests
-BaseUITest – opens browser & URL per test, closes after.
-PracticeFormTests – happy path, negative required field, data-driven(data provider).

## Environments:

Config files (picked by -Denv)
Located in src/test/resources:

config.properties – default environment.
config-dev.properties – dev environment (-Denv=dev).
config-test.properties – test environment (-Denv=test).

## TestNG suites:

API: testng-api.xml – runs the API suite.
UI:
-testng-ui-dev.xml – UI suite targeting dev config.
-testng-ui-test.xml – UI suite targeting test config

## IntelliJ Run Configs:

In .idea/runConfigurations/ (already created):
-Api_Dev.xml → runs testng-api.xml with VM options: -ea -Denv=dev
-Api_Test.xml → runs testng-api.xml with VM options: -ea -Denv=test
-UI_Dev.xml → runs testng-ui-dev.xml(VM opts typically include -ea -Dallure.results.directory=target/allure-results)
-UI_Test.xml → runs testng-ui-test.xml

## How to Run:

From IntelliJ
Open the run dropdown (top-right).
Pick one: Api_Dev, Api_Test, UI_Dev, UI_Test.
Click Run.

## Generate and View Allure Report
To generate and open the Allure report locally:

allure serve target/allure-results

## Allure shows:
-pass/fail per test,
-steps & logs (API requests/responses),
-Environment: selected environment, base.uri, etc.

## Test Scenario 1
Endpoint: POST /api/users
Expected Response:

Status code: 201
Body contains: name, job, id, createdAt

Validation steps:
1-Send POST request with name and job.
2-Confirm response status is 201.
3-Validate that the returned name and job match the request, and ensure that id and createdAt are present.


## Test Scenario 2 

Page: /automation-practice-form
Input: First Name Ivan, Last Name Petrov, Email ivan.petrov@example.com, Gender Male, Mobile 0888123456, DOB 01 Jan 1990,
Subjects Maths, Hobbies Sports, Reading, Address 123 Test Street, State/City NCR/Delhi.

Validation steps:

-Open https://demoqa.com/automation-practice-form.
-Fill all fields and select values (DOB picker, Subjects = Maths, Hobbies = Sports & Reading, State/City).
-Click Submit.

Expected result:
-Confirmation modal appears.
-Modal table shows all submitted values exactly as entered.
-Close button is visible; clicking it dismisses the modal.

Negative (required field):
-Leave First Name empty → Submit → form not submitted, no modal.

Data-driven(data provider):
-Use Faker to create multiple users → repeat steps → verify modal values match input for each user.

## Author
Radoslav Borov
Automation QA Engineer  
2025_