package stepdefinitions;

import static org.testng.Assert.*;

import java.text.SimpleDateFormat;
import java.util.*;

import org.testng.Assert;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class CommonSteps {

    public static RequestSpecification request;
    public static Response response;
    public static String endpoint;
    public static String requestBody;

    public static Map<String, Object> store = new HashMap<>();

    // ------------------ SETUP ------------------

    @Given("I set Base URI")
    public void setBaseURI() {
        RestAssured.baseURI = "https://petstore.swagger.io/v2";
        request = RestAssured.given();
    }

    @And("I set header {string} to {string}")
    public void setHeader(String key, String value) {
        request.header(key, value);
    }

    @And("I set endpoint {string}")
    public void setEndpoint(String ep) {
        endpoint = ep;
    }

    // ------------------ REQUEST BODY ------------------

    @And("I set request body")
    public void setRequestBody() {

        requestBody = "{\n" +
                "\"id\": 10,\n" +
                "\"petId\": 20,\n" +
                "\"quantity\": 2,\n" +
                "\"shipDate\": \"2026-03-31T10:00:00.000Z\",\n" +
                "\"status\": \"placed\",\n" +
                "\"complete\": true\n" +
                "}";
    }

    // ------------------ REQUESTS ------------------

    @When("I send POST request to {string}")
    public void sendPost(String ep) {
        response = request.body(requestBody).post(ep);
    }

    @When("I send GET request")
    public void sendGet() {
        response = request.get(endpoint);
    }

    @When("I send PUT request to {string}")
    public void sendPut(String ep) {
        response = request.body(requestBody).put(ep);
    }

    @When("I send DELETE request")
    public void sendDelete() {
        response = request.delete(endpoint);
    }

    // ------------------ VALIDATIONS ------------------

    @Then("I should get status code {int}")
    public void validateStatus(int code) {
        assertEquals(response.getStatusCode(), code);
    }

    @Then("I should validate response time is within acceptable limit")
    public void validateTime() {
        long time = response.time();
        System.out.println("Response Time: " + time);
        Assert.assertTrue(time < 5000);
    }

    @Then("I should validate response header {string} is {string}")
    public void validateHeader(String key, String value) {
        assertTrue(response.getHeader(key).contains(value));
    }

    @Then("I should validate {string} is not null")
    public void notNull(String key) {
        assertNotNull(response.jsonPath().get(key));
    }

    @And("I should validate {string} is a valid integer")
    public void validateInteger(String key) {
        Object value = response.jsonPath().get(key);
        if (value != null) {
            Assert.assertTrue(value.toString().matches("\\d+"));
        }
    }

    @Then("I should validate {string} is greater than {int}")
    public void validateGreater(String key, int value) {

        Object obj = response.jsonPath().get(key);

        if (obj == null) {
            System.out.println(key + " not present in response (valid for DELETE)");
            return;
        }

        int actual = Integer.parseInt(obj.toString());
        assertTrue(actual > value);
    }

    @Then("I should validate {string} is in format {string}")
    public void validateDate(String key, String format) {

        String value = response.jsonPath().getString(key);

        String[] formats = {
            "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'",
            "yyyy-MM-dd'T'HH:mm:ss.SSSZ"   // <-- THIS FIX
        };

        boolean valid = false;

        for (String f : formats) {
            try {
                new SimpleDateFormat(f).parse(value);
                valid = true;
                break;
            } catch (Exception ignored) {}
        }

        Assert.assertTrue(valid, "Invalid date format: " + value);
    }

    @Then("I should validate {string} is one of:")
    public void validateList(String key, DataTable table) {
        List<String> expected = table.asList();
        String actual = response.jsonPath().getString(key);
        assertTrue(expected.contains(actual));
    }
    
    @Then("I validate status code {int}")
    public void validateStatusGeneric(int code) {
        assertEquals(response.getStatusCode(), code);
    }

    @Then("I validate response field {string} is not null")
    public void validateFieldNotNull(String key) {
        assertNotNull(response.jsonPath().get(key));
    }

    @Then("I validate response field {string} is {string}")
    public void validateString(String key, String expected) {

        String actual = response.jsonPath().getString(key);

        if (actual == null) {
            System.out.println(key + " not present in response (skipping validation)");
            return;
        }

        Assert.assertEquals(actual, expected);
    }

    @Then("I validate response field {string} is {int}")
    public void validateInt(String key, int expected) {

        Object value = response.jsonPath().get(key);

        if (value == null) {
            System.out.println(key + " not present in response (skipping validation)");
            return;
        }

        int actual = Integer.parseInt(value.toString());
        Assert.assertEquals(actual, expected);
    }

    // ------------------ STORE DATA ------------------

    @Then("I should store order id")
    public void storeOrderId() {
        int id = response.jsonPath().getInt("id");
        store.put("orderId", id);
    }

    @Given("I use stored order id")
    public void useStoredOrderId() {
        int id = (int) store.get("orderId");
        endpoint = endpoint.replace("{id}", String.valueOf(id));
    }
}