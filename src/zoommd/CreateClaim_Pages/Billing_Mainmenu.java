package zoommd.CreateClaim_Pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import zoommd.CommonLibrary.SuperPage;
import zoommd.CommonLibrary.SupertestScript;

public class Billing_Mainmenu extends SuperPage {
	public Billing_Mainmenu() {
		PageFactory.initElements(SupertestScript.driver, this);
	}

	@FindBy(xpath = "/html/body/div[1]/div/div/div/div/div/div/div/div/div[1]/div/div/div/div[1]/div/div/table/tbody/tr/td[2]/div/table/tbody/tr/td[9]/table/tbody/tr/td[2]/em/button")
	private WebElement billingMainmenuButton;

	@FindBy(linkText = "Claims")
	private WebElement claimsLink;

	@FindBy(linkText = "Create New Claim")
	private WebElement createClaimLink;

	@FindBy(linkText = "List of Claims")
	private WebElement listofclaimsLink;

	@FindBy(xpath = "/html/body/div[1]/div/div/div/div/div/div/div/div/div[2]/div/div/div/div[1]/div[1]/ul/li[2]/a[1]")
	private WebElement createClaimTab;

	public void clickonBillingMainmenuButton() {
		try {
		if (billingMainmenuButton.isDisplayed())
			{
			billingMainmenuButton.click();
			}
		}catch (Exception e) {
			System.out.println("Exception in Billing main menu" + e.getMessage());
		}
	}

	public void clickonClaimsLink() {
		try {
			/*Actions act1 = new Actions(SupertestScript.driver);
			act1.moveToElement(web).click().perform();
			WebDriverWait wait = new WebDriverWait(SupertestScript.driver, Duration.ofMillis(1000));
		    WebElement web = wait.until(ExpectedConditions.elementToBeClickable(claimsLink));*/
			JavascriptExecutor js = (JavascriptExecutor) SupertestScript.driver;
			String mouseOverScript = "var event = new MouseEvent('mouseover', { bubbles: true, cancelable: true, view: window }); arguments[0].dispatchEvent(event);";
			js.executeScript(mouseOverScript,claimsLink);
						
		} catch (Exception e) {
			System.out.println("Exception in click on claims link " + e.getMessage());
		}
	}

	public void clickonlistofclaimslink() {
		try {
			if (listofclaimsLink.isDisplayed())
				{
				listofclaimsLink.click();
				}
			}catch (Exception e) {
				System.out.println("Exception in click on list of claims" + e.getMessage());
			}
		}
		
	public void clickoncreateClaimLink() {
		try {
			if (createClaimLink.isDisplayed())
				{
				createClaimLink.click();
				}
			}catch (Exception e) {
				System.out.println("Exception in click create new claim" + e.getMessage());
			}
		}
	
	public void closeCreateClaimTab() {
		try {
			if (createClaimTab.isDisplayed())
				{
				createClaimTab.click();
				}
			}catch (Exception e) {
				System.out.println("Exception in close create claim tab" + e.getMessage());
			}
		}
}
