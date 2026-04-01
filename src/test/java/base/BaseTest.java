package base;

import io.restassured.specification.RequestSpecification;

public class BaseTest {
	public static RequestSpecification request;
	
	protected static String baseURI;
    protected static String requestBody;
    protected static io.restassured.response.Response response;
    protected static String id;

    public static final String BASE_URL = "https://petstore.swagger.io/v2";
}