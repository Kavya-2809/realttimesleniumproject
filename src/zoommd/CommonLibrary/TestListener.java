package zoommd.CommonLibrary;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public abstract class TestListener implements ITestListener {
	WebDriver driver;

	/*@Override
		public void onTestFailure(ITestResult result) {
		System.out.println("***** Error " + result.getName() + " test has failed *****");
		String methodName = result.getName();
		try {
			takeScreenShot(methodName);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	public void takeScreenShot(String methodName) throws InterruptedException {
		EventFiringWebDriver efwd = new EventFiringWebDriver(SupertestScript.driver);
		// Thread.sleep(10000);
		File f1 = efwd.getScreenshotAs(OutputType.FILE);
		File f2 = new File("C:/Users/kkavya/Desktop/Selenium softwares/Screenshots/" + methodName + "  " + timestamp() + ".png");
		try {
			FileHandler.copy(f1, f2);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
*/
	public static String timestamp() {
		return new SimpleDateFormat("yyyy-MM-dd HH-mm-ss").format(new Date());
	}

	public void onFinish(ITestContext context) {
	}

	public void onTestStart(ITestResult result) {
	}

	public void onTestSuccess(ITestResult result) {
	}

	public void onTestSkipped(ITestResult result) {
	}

	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	}

	public void onStart(ITestContext context) {
	}
}
