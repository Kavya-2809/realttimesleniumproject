package zoommd.TestScripts;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

@Test
public class TestClass1 {
	public WebDriver driver;
	String browser = "firefox";
    public void method1() throws IOException {
    	if(browser.equalsIgnoreCase("firefox")) {
  	  System.setProperty("webdriver.gecko.driver",
				"C:\\Users\\Kavya\\eclipse-workspace\\zoommdautomationworkspace\\src\\res\\geckodriver.exe");
		driver = new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		driver.manage().window().maximize();
    }	System.out.println("Firefox Browser Login Success");
        Properties prop = new Properties();
        FileInputStream fileInputStream = new FileInputStream("C:\\Users\\Kavya\\eclipse-workspace\\ZoomMDAutomation\\src\\res\\config.properties");
        prop.load(fileInputStream);
        fileInputStream.close();
        driver.get(prop.getProperty("url"));
   	driver.findElement(By.name("userName")).sendKeys(prop.getProperty("userName"));
   	driver.findElement(By.name("password")).sendKeys(prop.getProperty("password"));
   	driver.findElement(By.id("ext-gen39")).click();
   }
    public void ffmethod2() {
    	System.out.println("FF Method Success");
     }

}