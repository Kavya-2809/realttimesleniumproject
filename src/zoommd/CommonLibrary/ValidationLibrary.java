package zoommd.CommonLibrary;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.Assert;

public class ValidationLibrary extends SupertestScript {
	public static String verifyTiltle(String expTitle, String actTitle) {
		try {
			Assert.assertEquals(expTitle, actTitle);
			return "pass";
		} catch (Exception rv) {
			return "fail";
		}
	}

public static void verifydata(String expectedData, String actualData, int row, int column)
			throws FileNotFoundException, IOException {
		try {
			if (expectedData != null && expectedData != "") {
				if (expectedData.equalsIgnoreCase(actualData) == true) {
					// Assert.assertEquals(expectedData, actualData);
					ExcelLibrary.writeData(row, column, "Pass");
				} else if (expectedData.equalsIgnoreCase(actualData) == false) {
					ExcelLibrary.writeData(row, column, "Fail");
					ExcelLibrary.writeData(row, 1 + column,
							"[ Exp : " + expectedData + " but Act : " + actualData + " ]");
				}
			}
		} catch (AssertionError rv) {
			ExcelLibrary.writeData(row, column, "Fail");
			ExcelLibrary.writeData(row, 1 + column, rv.getMessage());
		} catch (Exception e) {
			System.out.println("Exception in verifydata " + e.getMessage());
		}
	}

public static String verifyErrorMsg(String expErrorMsg, String actErrorMsg) {
		try {
			Assert.assertEquals(expErrorMsg, actErrorMsg);
			return "pass";
		} catch (Exception rv) {
			return "fail";
		}
	}
}
