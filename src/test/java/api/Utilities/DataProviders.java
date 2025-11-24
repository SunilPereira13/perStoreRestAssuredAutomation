package api.Utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name = "data")
	public String[][] getAllData() throws IOException {

		String path = System.getProperty("user.dir") + "//testdata//UserData.xlsx";
		ExcelUtilities utility = new ExcelUtilities(path);
		int rowCount = utility.getRowCount("AllUserData");
		int cellCount = utility.getCellCount("AllUserData", 1);

		String apiData[][] = new String[rowCount][cellCount];

		for (int i = 1; i <= rowCount; i++) {
			for (int j = 0; j < cellCount; j++) {
				apiData[i - 1][j] = utility.getCellData("AllUserData", i, j);
			}
		}
		return apiData;

	}

	@DataProvider(name = "userNames")
	public String[] getUserName() throws IOException {

		String path = System.getProperty("user.dir") + "//testdata//UserData.xlsx";

		ExcelUtilities utility = new ExcelUtilities(path);
		int rowCount = utility.getRowCount("AllUserData");
		String[] userName = new String[rowCount];

		for (int i = 1; i <= rowCount; i++) {
			userName[i - 1] = utility.getCellData("AllUserData", i, 1);
		}
		return userName;
	}
}
