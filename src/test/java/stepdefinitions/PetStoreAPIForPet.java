package stepdefinitions;

import static org.testng.Assert.*;

import io.cucumber.java.en.*;

public class PetStoreAPIForPet {

    @And("I set request body for creating pet")
    public void createPetBody() {

        CommonSteps.requestBody = "{\n" +
                "\"id\": 101,\n" +
                "\"name\": \"doggie\",\n" +
                "\"category\": { \"id\": 0, \"name\": \"string\" },\n" +
                "\"photoUrls\": [\"string\"],\n" +
                "\"tags\": [{\"id\": 0, \"name\": \"string\"}],\n" +
                "\"status\": \"available\"\n" +
                "}";
    }

    @And("I store pet id")
    public void storePetId() {
        String id = CommonSteps.response.jsonPath().getString("id");
        CommonSteps.store.put("petId", id);
    }

    @And("I use stored pet id")
    public void usePetId() {
        String id = (String) CommonSteps.store.get("petId");
        CommonSteps.endpoint = CommonSteps.endpoint.replace("{id}", id);
    }

    @And("I validate stored pet id in response")
    public void validateStoredPetId() {
        String id = CommonSteps.response.jsonPath().getString("id");
        assertEquals(id, CommonSteps.store.get("petId"));
    }

    @And("I set request body for updating pet")
    public void updatePetBody() {

        CommonSteps.requestBody = "{\n" +
                "\"id\": 101,\n" +
                "\"name\": \"tommy\",\n" +
                "\"status\": \"available\"\n" +
                "}";
    }

    @Then("I validate deleted pet id")
    public void validateDeletedPet() {

        int status = CommonSteps.response.getStatusCode();

        // PetStore API behavior
        assertTrue(status == 200 || status == 404);
    }
}