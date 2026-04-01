package utils;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class TokenManager {
	
	private static String accesstoken;
	private static  String refreshtoken;
	private static  long expirytime;
	
	public static synchronized String getToken() {
		if(accesstoken==null) {
			login();
		}
		else if(!isexpired()){
			refreshToken();
			
		}
		
		return accesstoken;
	}

	private static void login() {
		String username = "";
		String password = "";

		Response response = 
				given().
				auth().preemptive().basic(username, password)
				.body("")
				.header("Content-Type", "application/json")
				.when().post("/login")
				.then()
				.statusCode(200)
				.extract().response();
		
		 accesstoken = response.jsonPath().getString("access_token");
		 refreshtoken = response.jsonPath().getString("refresh_token");
		int expirsin = response.jsonPath().getInt("expires_in");
		
		expirytime = System.currentTimeMillis() + (expirsin * 1000L);
		
	}
	
	private static void refreshToken() {
		
		Response response = 
				given()
				.body("{\"refresh_token\":\"" + refreshtoken + "\"}")
				.header("Content-Type", "application/json")
				.when().post("/login")
				.then()
				.statusCode(200)
				.extract().response();
		
		 accesstoken = response.jsonPath().getString("access_token");
		 int expirsin = response.jsonPath().getInt("expires_in");
		
		expirytime = System.currentTimeMillis() + (expirsin * 1000L);
		
	}
	
	private static boolean isexpired() {
		return System.currentTimeMillis()>=expirytime;
		
	}

}
