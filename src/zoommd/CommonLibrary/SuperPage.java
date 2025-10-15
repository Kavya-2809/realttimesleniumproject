package zoommd.CommonLibrary;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SuperPage {
	
	public SuperPage() {
		PageFactory.initElements(SupertestScript.driver, this);
	}

	@FindBy(name = "userName")
	private WebElement userNameTextField;

	@FindBy(name = "password")
	private WebElement passwordTextField;

	@FindBy(id = "ext-gen39")
	private WebElement submitButton;

	public void enterUserName(String un) {
		userNameTextField.sendKeys(un);
	}

	public void enterPassword(String pwd) {
		passwordTextField.sendKeys(pwd);
	}

	public void clickonSubmit() {
		submitButton.click();
	}
	
	public boolean isAlertPresent() 
	{ 
	    try 
	    { 
	        SupertestScript.driver.switchTo().alert(); 
	        return true; 
	    }   // try 
	    catch (NoAlertPresentException Ex) 
	    { 
	        return false; 
	    }   // catch 
	}   // isAlertPresent()

	public void acceptAlert() {
		Alert alert1 = SupertestScript.driver.switchTo().alert();
		alert1.accept();
	}

	public void dismissAlert() {
		Alert alert1 = SupertestScript.driver.switchTo().alert();
		alert1.dismiss();
	}

	public String getAlertText() {
		Alert alert1 = SupertestScript.driver.switchTo().alert();
		String text = alert1.getText();
		return text;
	}

	public void takeScreenShot(String methodName) throws IOException {
		TakesScreenshot scrShot = ((TakesScreenshot) SupertestScript.driver);
		File SrcFile = scrShot.getScreenshotAs(OutputType.FILE);
		File f2 = new File("C:\\Users\\Kavya\\Downloads" + methodName + timestamp() + ".png");
		FileHandler.copy(SrcFile, f2);
	}

	private static String timestamp() {
		return new SimpleDateFormat("YYYY-MM-DD HH-MM-SS").format(new Date());
	}
	
	public void switchFrame()
	{
		List<WebElement> createClaimFrame = SupertestScript.driver.findElements(By.tagName("iframe"));
		for (WebElement ccframe : createClaimFrame) {
			SupertestScript.driver.switchTo().frame(ccframe);
			break;
		}
	}
	public void switchToParentFrame()
	{
		SupertestScript.driver.switchTo().parentFrame();
	}

	public Statement dbConnection() {
		Connection connection = null;
		Statement stmt = null;

		try {
			DriverManager.registerDriver(new org.gjt.mm.mysql.Driver());
			connection = DriverManager.getConnection("jdbc:mysql://192.168.10.155:3306/zoommd", "devteam", "dev123");
			stmt = connection.createStatement();

		} catch (Exception e) {
			System.out.println("Unable to get database connection :" + e.getMessage());
		}

		return stmt;


	}
}
