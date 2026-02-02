package base;

import config.TestConfig;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

/**
 * Base Test Class
 * Provides common setup and utilities for all test classes
 */
public class BaseTest {

    protected RequestSpecification requestSpec;

    @BeforeClass
    public void baseSetup() {
        RestAssured.baseURI = TestConfig.BASE_URL;
        RestAssured.useRelaxedHTTPSValidation();

        RequestSpecBuilder builder = new RequestSpecBuilder();
        builder.setContentType(ContentType.JSON);
        builder.setAccept(ContentType.JSON);

        if (!TestConfig.API_KEY.isEmpty()) {
            builder.addHeader("X-API-Key", TestConfig.API_KEY);
        }
        if (!TestConfig.AUTH_TOKEN.isEmpty()) {
            builder.addHeader("Authorization", "Bearer " + TestConfig.AUTH_TOKEN);
        }

        requestSpec = builder.build();
    }

    @AfterClass
    public void baseTearDown() {
        RestAssured.reset();
    }
}
