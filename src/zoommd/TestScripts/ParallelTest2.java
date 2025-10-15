package zoommd.TestScripts;

import java.time.Duration;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ParallelTest2 {

	  
		  public WebDriver driver;
			String browser = "chrome";
			@Test
		      public void test2a() {
		    	if(browser.equalsIgnoreCase("chrome")) {
		    		 System.setProperty("webdriver.chrome.driver",
		    					"C:\\Users\\Kavya\\eclipse-workspace\\zoommdbillingautomationworkspace\\src\\res\\chromedriver.exe");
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

}