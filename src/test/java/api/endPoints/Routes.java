package api.endPoints;

public class Routes {

	public static String baseUrl = "https://petstore.swagger.io/v2";

	public static String createUser = baseUrl + "/user";
	public static String getUserName = baseUrl + "/user/{username}";
	public static String updateUser = baseUrl + "/user/{username}";
	public static String deleteUser = baseUrl + "/user/{username}";
}
