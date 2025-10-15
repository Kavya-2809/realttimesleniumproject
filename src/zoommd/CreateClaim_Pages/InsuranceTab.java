package zoommd.CreateClaim_Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import zoommd.CommonLibrary.SuperPage;
import zoommd.CommonLibrary.SupertestScript;

public class InsuranceTab extends SuperPage {

	public InsuranceTab() {
		PageFactory.initElements(SupertestScript.driver, this);
	}

	@FindBy(xpath = "//div[text()='Insurance']")
	private WebElement insuranceTab;

	@FindBy(className = "dhx_combo_select")
	private WebElement transmitAs;

	@FindBy(className = "dhx_combo_select")
	private WebElement transmitTo;

	public void clickonInsuranceTab() {
		insuranceTab.click();
		SupertestScript.driver.switchTo().frame(0);
	}

	public String getTransmitAs() {
		String tramsmissionType = transmitAs.getAttribute(getTransmitAs());
		return tramsmissionType;
	}

	public String getTransmitTo() {
		String trmtTo = transmitTo.getAttribute("value");
		return trmtTo;
	}

	public void setTransmitAs(String tramsmissionType) {
		Actions action = new Actions(SupertestScript.driver);
		action.moveToElement(SupertestScript.driver.findElement(
				By.xpath("//div[@id='insuranceGridBox']/table/tbody/tr[2]/td/div/div/table/tbody/tr[2]/td[15]")))
				.doubleClick().perform();
		// SupertestScript.driver.findElement(By.xpath("(.//*[normalize-space(text())
		// and normalize-space(.)='"+tramsmissionType+"'])")).click();
		// SupertestScript.driver.findElement(By.xpath("(.//*[normalize-space(text())
		// and normalize-space(.)='Health Plan'])[2]/following::option[3]")).click();
		// new Select(transmitAs).selectByVisibleText(tramsmissionType);
		new Select(SupertestScript.driver.findElement(By
				.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Health Plan'])[2]/following::select[1]")))
				.selectByVisibleText("Primary");

	}

	public void setTransmitTo(String trnsTo) {
		Actions action = new Actions(SupertestScript.driver);
		action.moveToElement(SupertestScript.driver.findElement(
				By.xpath("//div[@id='insuranceGridBox']/table/tbody/tr[2]/td/div/div/table/tbody/tr[2]/td[16]")))
				.doubleClick().perform();
		// SupertestScript.driver.findElement(By.xpath("(.//*[normalize-space(text())
		// and normalize-space(.)='"+trnsTo+"'])")).click();
		new Select(SupertestScript.driver.findElement(By
				.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Health Plan'])[2]/following::select[1]")))
				.selectByVisibleText("MedicalGroup");
		// new Select(transmitTo).selectByVisibleText(trnsTo);
	}
}