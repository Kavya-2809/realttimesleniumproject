package zoommd.Demographics_Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import zoommd.CommonLibrary.SuperPage;
import zoommd.CommonLibrary.SupertestScript;

public class Demographics_Mainmenu extends SuperPage{
	
	public Demographics_Mainmenu() {
		
		PageFactory.initElements(SupertestScript.driver, this);
	}
	
	@FindBy(name = "patientAccountNo")
	private WebElement patientAccountNumberSearchbox;
	
	@FindBy(xpath = "//button[text()='Search'] ")
	private WebElement patientSearchButton;
	
	@FindBy(xpath = "/html/body/div[1]/div/div/div/div/div/div/div/div/div[1]/div/div/div/div[1]/div/div/table/tbody/tr/td[2]/div/table/tbody/tr/td[3]/table/tbody/tr/td[2]/em/button")
	private WebElement demographicsMainmenuButton;
		
	@FindBy(xpath = "/html/body/div[1]/div/div/div/div/div/div/div/div/div[1]/div/div/div/div[1]/div/div/table/tbody/tr/td[3]/div/div/div/div/div/div/table/tbody/tr/td[5]/div/div/div/img")
	private WebElement createNewPatientLink;
	
	@FindBy(linkText = "Patients")
	private WebElement patientsLink;

	public void clickonDemographicsMainmenuButton() {
		demographicsMainmenuButton.click();
	}

	public void clickonpatientsLink() {
		patientsLink.click();
	}
	
	public void clickonCreateNewPatientLink() {
	Wait<WebDriver> wait = new WebDriverWait(SupertestScript.driver, Duration.ofSeconds(30));
	    wait.until(ExpectedConditions.visibilityOf(createNewPatientLink));
		createNewPatientLink.click();
	}
}