package hooks;

import base.BaseTest;
import context.TestContext;
import io.cucumber.java.Before;
import io.restassured.RestAssured;

public class Hooks extends BaseTest {

    public static TestContext context;

    @Before
    public void setup() {

        context = new TestContext();

        RestAssured.baseURI = BASE_URL;

        request = RestAssured.given()
                .header("Content-Type", "application/json");

        context.setRequest(request);

        System.out.println("----- Test Started -----");
    }
}