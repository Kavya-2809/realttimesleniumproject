package zoommd.TestScripts;

import java.time.Duration;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FirstParallelUnit {
	@Test
    public void first() throws Exception{
        System.out.println("FirstParallelUnitTest first() start => " + Thread.currentThread().getName());
        Thread.sleep(500);
        System.out.println("FirstParallelUnitTest first() end => " + Thread.currentThread().getName());
        WebDriver driver;
    	String browser = "firefox";
    	if(browser.equalsIgnoreCase("firefox")) {
    	  	  System.setProperty("webdriver.gecko.driver",
    					"C:\\Users\\Kavya\\eclipse-workspace\\zoommdbillingautomationworkspace\\src\\res\\geckodriver.exe");
    			driver = new FirefoxDriver();
    			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
    			driver.manage().window().maximize();
    			driver.get("https://staging.zoommd.com/ehrgwt.jsp#drkolli.zoommd.com");
    		 	driver.findElement(By.name("userName")).sendKeys("msiadmin");
    		   	driver.findElement(By.name("password")).sendKeys("M3taP@ss1");
    	 	   	driver.findElement(By.id("ext-gen39")).click();
    		
    	}
    }

    @Test
    public void second() throws Exception{
        System.out.println("FirstParallelUnitTest second() start => " + Thread.currentThread().getName());
        Thread.sleep(500);
        System.out.println("FirstParallelUnitTest second() end => " + Thread.currentThread().getName());
        WebDriver driver;
    	String browser = "firefox";
    	if(browser.equalsIgnoreCase("firefox")) {
    	  	  System.setProperty("webdriver.gecko.driver",
    					"C:\\Users\\Kavya\\eclipse-workspace\\zoommdbillingautomationworkspace\\src\\res\\geckodriver.exe");
    			driver = new FirefoxDriver();
    			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
    			driver.manage().window().maximize();
    			driver.get("https://staging.zoommd.com/ehrgwt.jsp#drkolli.zoommd.com");
    		 	driver.findElement(By.name("userName")).sendKeys("msiadmin");
    		   	driver.findElement(By.name("password")).sendKeys("M3taP@ss1");
    	 	   	driver.findElement(By.id("ext-gen39")).click();
    }
    }
}