package api.Test;

import java.lang.System.Logger;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import api.Payloads.UserPayload;
import api.Utilities.DataProviders;
import api.endPoints.UserEndPoints;
import io.restassured.response.Response;

public class DataDrivenUserTest {

	@Test(priority = 1, dataProvider = "data", dataProviderClass = DataProviders.class)
	public void testCreateUser(String userID, String uName, String fName, String lName, String pwd, String email,
			String phone) {

		UserPayload userPayload = new UserPayload();
		userPayload.setId(Integer.parseInt(userID));
		userPayload.setUsername(uName);
		userPayload.setFirstName(fName);
		userPayload.setLastName(lName);
		userPayload.setPassword(pwd);
		userPayload.setEmail(email);

		Response response = UserEndPoints.createUser(userPayload);
		response.then().statusCode(200).log().all();
	}

	@Test(priority = 2, dataProvider = "userNames", dataProviderClass = DataProviders.class)
	public void testDeleteUser(String userName) {
		Response response = UserEndPoints.deleteUserName(userName);
		response.then().statusCode(200);
	}
}
