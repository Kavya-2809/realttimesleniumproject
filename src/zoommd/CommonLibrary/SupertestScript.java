package zoommd.CommonLibrary;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;


public class SupertestScript {
	public static WebDriver driver;

//@Parameters("browser")
	@BeforeClass
	public void preConfig() throws Exception {
		try {
			String browsertype = "gc";
			if (browsertype.equalsIgnoreCase("FF")) {
				System.setProperty("webdriver.gecko.driver", "./src/res/geckodriver.exe");
				driver = new FirefoxDriver();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				driver.manage().window().maximize();
				System.out.println("Firefox Browser Login Success");
			}
			if (browsertype.equalsIgnoreCase("GC")) {
				System.setProperty("webdriver.chrome.driver", "./src/res/chromedriver.exe");
				driver = new ChromeDriver();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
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
				Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(15));
				wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("ext-gen39"))));
				driver.findElement(By.id("ext-gen39")).click();
		} catch (Exception e) {
			System.out.println(driver.getTitle());
			System.out.println(driver.getPageSource());
			throw e;
		}
	}

	@AfterClass()
	public void postConfig() {
		driver.quit();
	}
}
