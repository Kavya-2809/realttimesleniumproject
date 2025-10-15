package zoommd.TestScripts;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Properties;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import zoommd.CommonLibrary.SupertestScript;

public class ExcelPractice{
	public static File file;
	static FileInputStream fin;
	static HSSFWorkbook wb;
	static HSSFRow row;
	static HSSFCell cell;
	WebDriver driver;

	@BeforeClass
	public void config() throws Exception {
		try {
			String browsertype = "gc";
			if (browsertype.equalsIgnoreCase("FF")) {
				System.setProperty("webdriver.gecko.driver", "./src/res/geckodriver.exe");
				driver = new FirefoxDriver();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
				driver.manage().window().maximize();
				System.out.println("Firefox Browser Login Success");
			}
			if (browsertype.equalsIgnoreCase("GC")) {
				System.setProperty("webdriver.chrome.driver", "./src/res/chromedriver_135.0.7049.85.exe");
				driver = new ChromeDriver();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
				driver.manage().window().maximize();
				ChromeOptions options = new ChromeOptions();
				options.addArguments("--disable-popup-blocking");
				System.out.println("Chrome Browser Login Success");
			}
			if (browsertype.equalsIgnoreCase("IE")) {
				System.setProperty("webdriver.ie.driver",
						"C:\\Users\\Kavya\\eclipse-workspace\\ZoomMDAutomation\\src\\res\\msedgedriver.exe");
				driver = new InternetExplorerDriver();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
				driver.manage().window().maximize();
			}
			Properties prop = new Properties();
			FileInputStream fileInputStream = new FileInputStream("./src/res/config.properties");
			prop.load(fileInputStream);
			fileInputStream.close();
			driver.get(prop.getProperty("url"));
			driver.findElement(By.name("userName")).sendKeys(prop.getProperty("userName"));
			driver.findElement(By.name("password")).sendKeys(prop.getProperty("password"));
			Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("ext-gen39"))));
			driver.findElement(By.id("ext-gen39")).click();
		} catch (Exception e) {
			System.out.println(driver.getTitle());
			System.out.println(driver.getPageSource());
			throw e;
		}
	}

	@Test
	public void Practicetest() {
		try {
			WebElement createPatientMenuIcon = driver.findElement(By.cssSelector("img[src='zmdrs/images/16X16/AddPatient.png']"));
			Wait<WebDriver> wait1 = new WebDriverWait(driver, Duration.ofSeconds(20));
			wait1.until(ExpectedConditions.visibilityOf(createPatientMenuIcon));
			createPatientMenuIcon.click();
			
			WebElement lastName = driver.findElement(By.name("lastName"));
			lastName.sendKeys(xmlFileReader.readData(0, "lastname"));

			// Enter patient firstname
			
			WebElement firstName = driver.findElement(By.name("firstName"));
			firstName.sendKeys(xmlFileReader.readData(0, "firstname"));

			

		}catch(Exception e){
			System.out.println(e);
			
		}

}
}







