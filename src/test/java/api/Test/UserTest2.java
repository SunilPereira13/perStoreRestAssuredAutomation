package api.Test;

import java.util.logging.LogManager;

import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.Payloads.UserPayload;
import api.endPoints.UserEndPoints;
import api.endPoints.UserEndPoints2;
import io.restassured.response.Response;

public class UserTest2 {
	Faker faker;
	UserPayload userPayload;
	public Logger logger;

	@BeforeClass
	public void setUpData() {

		logger = org.apache.logging.log4j.LogManager.getLogger(this.getClass());

		faker = new Faker();
		userPayload = new UserPayload();

		userPayload.setId(faker.hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().emailAddress());
		userPayload.setPassword(faker.internet().password(5, 10));
		userPayload.setPhone(faker.phoneNumber().phoneNumber());

	}

	@Test(priority = 1)
	public void testCreateUser() {
		logger.info("Starting testCreate testcase");
		Response response = UserEndPoints2.createUser(userPayload);
		response.then().statusCode(200).log().all();
		logger.info("Ending testCreate testcase");
	}

	@Test(priority = 2)
	public void testGetUserByName() {

		logger.info("Starting getUser testcase");
		Response response = UserEndPoints2.getUser(this.userPayload.getUsername());
		response.then().statusCode(200).log().all();

		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("Ending getUser testcase");
	}

	@Test(priority = 3, dependsOnMethods = "testCreateUser")
	public void testUpdateUserByName() {

		logger.info("Starting updateUser Testcase");
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().emailAddress());

		Response response = UserEndPoints2.updateUser(this.userPayload.getUsername(), userPayload);
		response.then().statusCode(200).log().all();

		logger.info("Ending updateUser Testcase");

	}

	@Test(priority = 4)
	public void testDeleteUserByuserName() {

		logger.info("Starting deleteUser Testcase");
		Response response = UserEndPoints2.deleteUserName(this.userPayload.getUsername());
		response.then().statusCode(200);
		logger.info("Ending deleteUser Testcase");
	}
}
