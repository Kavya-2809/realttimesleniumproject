package zoommd.practice;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import zoommd.CommonLibrary.SupertestScript;

public class Testcase {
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
	public void Practicetest() throws Exception {
		
		WebElement createPatientMenuIcon = driver.findElement(By.cssSelector("img[src='zmdrs/images/16X16/AddPatient.png']"));
		Wait<WebDriver> wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait1.until(ExpectedConditions.visibilityOf(createPatientMenuIcon));
		createPatientMenuIcon.click();

		
		practicexml reader = new practicexml("C:\\Users\\Kavya\\eclipse-workspace\\ZoomMDAutomation\\src\\zoommd\\practice\\NewFile.xml");

		   String ln = reader.getTestData("testcase", "lastname");
	       String fn = reader.getTestData("testcase", "firstname");
	       String dob = reader.getTestData("testcase", "dobField");

		    String lastnameLocator = reader.getLocator("testcase", "firstnameField");
		    String firstnameLocator  = reader.getLocator("testcase", "lastnameField");
		    String dobLocator = reader.getLocator("testcase", "datedob");

		    String lastnametype = reader.getLocatorType("testcase", "firstnameField");
		    String firstnametype = reader.getLocatorType("testcase", "lastnameField");
		    String dobtype = reader.getLocatorType("testcase", "dobField");

		    // Locator abstraction
		    driver.findElement(getBy(lastnametype, lastnameLocator)).sendKeys(ln);
		    driver.findElement(getBy(firstnametype, firstnameLocator)).sendKeys(fn);
		    driver.findElement(getBy(dobtype, dobLocator)).sendKeys(dob);

		    driver.quit();
		}

		// Locator type abstraction method
		private By getBy(String type, String value) {
		    return switch (type.toLowerCase()) {
		        case "id" -> By.id(value);
		        case "name" -> By.name(value);
		        case "xpath" -> By.xpath(value);
		        case "css" -> By.cssSelector(value);
		        default -> throw new IllegalArgumentException("Invalid locator type: " + type);
		    };
		}
}	
		
