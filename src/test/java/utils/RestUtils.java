package utils;

import base.BaseTest;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.*;

public class RestUtils extends BaseTest {

    private RequestSpecification getRequest() {
        return RestAssured.given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json");
    }

    public Response post(String endpoint, String body) {
        return getRequest()
                .body(body)
                .post(endpoint);
    }

    public Response get(String endpoint, long id) {
        return getRequest()
                .pathParam("id", id)
                .get(endpoint);
    }

    public static Response put(String endpoint, String body) {

        return RestAssured
                .given()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .body(body)
                .put(endpoint);
    }

    public Response patch(String endpoint, long id, String body) {
        return getRequest()
                .pathParam("id", id)
                .body(body)
                .patch(endpoint);
    }

    public Response delete(String endpoint, long id) {
        return getRequest()
                .pathParam("id", id)
                .delete(endpoint);
    }
}