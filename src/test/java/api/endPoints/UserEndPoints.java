package api.endPoints;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import api.Payloads.UserPayload;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEndPoints {

	public static Response createUser(UserPayload payload) {
		Response response = given().contentType(ContentType.JSON).accept(ContentType.JSON).body(payload)

				.when().post(Routes.createUser);
		return response;

	}

	public static Response getUser(String userName) {

		Response response = given().pathParam("username", userName)

				.when().get(Routes.getUserName);
		return response;

	}

	public static Response updateUser(String userName, UserPayload payload) {

		Response response = given().contentType(ContentType.JSON).accept(ContentType.JSON).body(payload)
				.pathParam("username", userName)

				.when().put(Routes.updateUser);
		return response;
	}

	public static Response deleteUserName(String userName) {
		Response response = given().pathParam("username", userName)

				.when().delete(Routes.deleteUser);
		return response;
	}
}
