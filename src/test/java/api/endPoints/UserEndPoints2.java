package api.endPoints;

import static io.restassured.RestAssured.given;

import java.util.ResourceBundle;

import api.Payloads.UserPayload;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEndPoints2 {

	public static ResourceBundle getURL() {
		ResourceBundle bundle = ResourceBundle.getBundle("routes");
		return bundle;
	}

	public static Response createUser(UserPayload payload) {

		String postUrl = getURL().getString("CreateUser");
		Response response = given().contentType(ContentType.JSON).accept(ContentType.JSON).body(payload)

				.when().post(postUrl);
		return response;

	}

	public static Response getUser(String userName) {

		String getUrl = getURL().getString("GetUser");
		Response response = given().pathParam("username", userName)

				.when().get(getUrl);
		return response;

	}

	public static Response updateUser(String userName, UserPayload payload) {

		String updateUrl = getURL().getString("UpdateUser");
		Response response = given().contentType(ContentType.JSON).accept(ContentType.JSON).body(payload)
				.pathParam("username", userName)

				.when().put(updateUrl);
		return response;
	}

	public static Response deleteUserName(String userName) {

		String deleteUrl = getURL().getString("DeleteUser");
		Response response = given().pathParam("username", userName)

				.when().delete(deleteUrl);
		return response;
	}
}
