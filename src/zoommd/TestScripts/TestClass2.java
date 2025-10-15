package zoommd.TestScripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import zoommd.Demographics_Pages.Demographics_Mainmenu;

@Test
@Parameters()
public class TestClass2 {
	public WebDriver driver;
	String browser = "chrome";
    public void method1() {
    	if(browser.equalsIgnoreCase("chrome")) {
    		 System.setProperty("webdriver.chrome.driver",
    					"C:\\Users\\Kavya\\eclipse-workspace\\zoommdautomationworkspace\\src\\res\\chromedriver.exe");
    		 driver = new ChromeDriver();
    			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    			driver.manage().window().maximize();
    			ChromeOptions options = new ChromeOptions();
    			options.addArguments("--disable-popup-blocking");
    			System.out.println("Chrome Browser Login Success");
    	}
    driver.get("https://staging.zoommd.com/ehrgwt.jsp#drkolli.zoommd.com");
   	// driver.get("https://ehrdemo.zoommd.com/ehrgwt.jsp#ehrdemo.zoommd.com");
   	driver.findElement(By.name("userName")).sendKeys("msiadmin");
   	driver.findElement(By.name("password")).sendKeys("M3taP@ss1");
   	//driver.findElement(By.name("password")).sendKeys("testall2");
   	driver.findElement(By.id("ext-gen39")).click();
   

   }
    public void gcmethod2() {
    	System.out.println("GC Method Success");
     }
}

