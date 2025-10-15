package zoommd.TestScripts;

import java.time.Duration;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ParallelTest1 {
	 public WebDriver driver;
	String browser = "firefox";
	@Test
	 public void test1a() 
		{
    	if(browser.equalsIgnoreCase("firefox")) {
  	  System.setProperty("webdriver.gecko.driver",
				"C:\\Users\\Kavya\\eclipse-workspace\\zoommdbillingautomationworkspace\\src\\res\\geckodriver.exe");
		driver = new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		driver.manage().window().maximize();
    }	System.out.println("Firefox Browser Login Success");
    driver.get("https://staging.zoommd.com/ehrgwt.jsp#drkolli.zoommd.com");
   	// driver.get("https://ehrdemo.zoommd.com/ehrgwt.jsp#ehrdemo.zoommd.com");
   	driver.findElement(By.name("userName")).sendKeys("msiadmin");
   	driver.findElement(By.name("password")).sendKeys("M3taP@ss1");
   	//driver.findElement(By.name("password")).sendKeys("testall2");
   	driver.findElement(By.id("ext-gen39")).click();
     }
}