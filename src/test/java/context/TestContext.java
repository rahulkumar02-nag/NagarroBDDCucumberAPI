package context;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TestContext {

	private Response response;
	private RequestSpecification request;
	private String endpoint;
	private String requestBody;
	private long petId;

	// getters & setters

	public Response getResponse() {
		return response;
	}

	public void setResponse(Response response) {
		this.response = response;
	}

	public RequestSpecification getRequest() {
		return request;
	}

	public void setRequest(RequestSpecification request) {
		this.request = request;
	}

	public String getEndpoint() {
		return endpoint;
	}

	public void setEndpoint(String endpoint) {
		this.endpoint = endpoint;
	}

	public String getRequestBody() {
		return requestBody;
	}

	public void setRequestBody(String requestBody) {
		this.requestBody = requestBody;
	}
	
	public long getPetId() {
	    return petId;
	}

	public void setPetId(long petId) {
	    this.petId = petId;
	}
}