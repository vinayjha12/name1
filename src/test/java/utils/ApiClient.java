package utils;

import config.TestConfig;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;

/**
 * API Client Utility
 * Provides helper methods for API calls
 */
public class ApiClient {

    private final RequestSpecification requestSpec;

    public ApiClient() {
        RestAssured.baseURI = TestConfig.BASE_URL;
        this.requestSpec = given()
            .contentType("application/json")
            .accept("application/json");

        if (!TestConfig.API_KEY.isEmpty()) {
            this.requestSpec.header("X-API-Key", TestConfig.API_KEY);
        }
        if (!TestConfig.AUTH_TOKEN.isEmpty()) {
            this.requestSpec.header("Authorization", "Bearer " + TestConfig.AUTH_TOKEN);
        }
    }

    public Response get(String endpoint) {
        return requestSpec.when().get(endpoint);
    }

    public Response post(String endpoint, Object body) {
        return requestSpec.body(body).when().post(endpoint);
    }

    public Response put(String endpoint, Object body) {
        return requestSpec.body(body).when().put(endpoint);
    }

    public Response delete(String endpoint) {
        return requestSpec.when().delete(endpoint);
    }

    public Response patch(String endpoint, Object body) {
        return requestSpec.body(body).when().patch(endpoint);
    }
}
