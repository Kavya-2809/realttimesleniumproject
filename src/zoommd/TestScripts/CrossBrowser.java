package zoommd.TestScripts;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class CrossBrowser 
{

	public WebDriver driver;

  @Parameters("browser")

  @BeforeClass

  // Passing Browser parameter from TestNG xml

  public void beforeTest(String browser) {

  // If the browser is Firefox, then do this

  if(browser.equalsIgnoreCase("firefox")) {
	  System.setProperty("webdriver.gecko.driver",
				"C:\\Users\\Kavya\\eclipse-workspace\\zoommdbillingautomationworkspace\\src\\res\\geckodriver.exe");
		driver = new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		System.out.println("Firefox Browser Login Success");
  }else if (browser.equalsIgnoreCase("chrome")) { 
	  System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\Kavya\\eclipse-workspace\\zoommdbillingautomationworkspace\\src\\res\\chromedriver.exe");
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-popup-blocking");
		System.out.println("Chrome Browser Login Success");
  } 

  // Enter the website address in the browser

  driver.get("https://staging.zoommd.com/ehrgwt.jsp#drkolli.zoommd.com");
	// driver.get("https://ehrdemo.zoommd.com/ehrgwt.jsp#ehrdemo.zoommd.com");
	driver.findElement(By.name("userName")).sendKeys("msiadmin");
	driver.findElement(By.name("password")).sendKeys("M3taP@ss");
	//driver.findElement(By.name("password")).sendKeys("testall2");
	driver.findElement(By.id("ext-gen39")).click();

  }

  @Test public void login() throws InterruptedException {

	System.out.println("Start testing...");

	}  

  @AfterClass public void afterTest() {

		//driver.quit();

	}

}
