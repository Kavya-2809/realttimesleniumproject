package zoommd.CreateClaim_Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import zoommd.CommonLibrary.SuperPage;
import zoommd.CommonLibrary.SupertestScript;

public class ServiceTab extends SuperPage {
	public ServiceTab() {
		PageFactory.initElements(SupertestScript.driver, this);
	}

	@FindBy(xpath = "//div[text()='Service']")
	private WebElement ServiceTab;

	@FindBy(name = "diagnosis1")
	private WebElement diagnosis1Textbox;

	@FindBy(name = "diagnosis2")
	private WebElement diagnosis2Textbox;

	@FindBy(name = "diagnosis3")
	private WebElement diagnosis3Textbox;

	@FindBy(name = "diagnosis4")
	private WebElement diagnosis4Textbox;

	@FindBy(name = "diagnosis5")
	private WebElement diagnosis5Textbox;

	@FindBy(name = "diagnosis6")
	private WebElement diagnosis6Textbox;

	@FindBy(name = "diagnosis7")
	private WebElement diagnosis7Textbox;

	@FindBy(name = "diagnosis8")
	private WebElement diagnosis8Textbox;

	@FindBy(name = "diagnosis9")
	private WebElement diagnosis9Textbox;

	@FindBy(name = "diagnosis10")
	private WebElement diagnosis10Textbox;

	@FindBy(name = "diagnosis11")
	private WebElement diagnosis11Textbox;

	@FindBy(name = "diagnosis12")
	private WebElement diagnosis12Textbox;

	@FindBy(name = "facilityId")
	private WebElement facilityIdDrorpdown;

	@FindBy(name = "posId")
	private WebElement posDrorpdown;

	@FindBy(name = "refPhysicianId")
	private WebElement referringProviderDrorpdown;

	@FindBy(name = "npi")
	private WebElement referringProviderNPITextfield;

	@FindBy(name = "orderingProviderId")
	private WebElement orderingProviderDrorpdown;

	@FindBy(name = "orderingProviderNpi")
	private WebElement orderingProviderNPITestfield;

	@FindBy(name = "comments")
	private WebElement sourceTextfield;

	@FindBy(name = "paymenttype")
	private WebElement paymenttypeDropdown;

	@FindBy(name = "checkno")
	private WebElement receiptNumberTextfield;

	@FindBy(name = "checkamount")
	private WebElement paymentAmountTextfield;

	@FindBy(name = "dosFrom")
	private WebElement dosFromTextfield;

	@FindBy(name = "dosTo")
	private WebElement dosToTextfield;

	@FindBy(name = "cptCode")
	private WebElement cptCodeTextbox;

	@FindBy(name = "units")
	private WebElement unitsTextfield;

	@FindBy(name = "cptQualifier")
	private WebElement cptQualifierDropdown;

	@FindBy(name = "ndcCode")
	private WebElement ndcCodeTextfield;

	@FindBy(name = "ndcQuantity")
	private WebElement ndcQuantityTextfield;

	@FindBy(name = "ndcQualifier")
	private WebElement ndcQualifierDropdown;

	@FindBy(name = "ndcUnitPrice")
	private WebElement ndcUnitPriceTextfield;

	@FindBy(name = "lineNote")
	private WebElement lineNoteTextfield;

	@FindBy(name = "appliedCopay")
	private WebElement appliedCopayTextfield;

	@FindBy(name = "authorizationCode")
	private WebElement authorizationCodeTextfield;

	@FindBy(name = "diagnosis1Applied")
	private WebElement diagnosis1AppliedDroupdown;

	@FindBy(name = "diagnosis2Applied")
	private WebElement diagnosis2AppliedDroupdown;

	@FindBy(name = "diagnosis3Applied")
	private WebElement diagnosis3AppliedDroupdown;

	@FindBy(name = "diagnosis4Applied")
	private WebElement diagnosis4AppliedDroupdown;

	@FindBy(name = "mod1")
	private WebElement mod1Textfield;

	@FindBy(name = "mod2")
	private WebElement mod2Textfield;

	@FindBy(name = "mod3")
	private WebElement mod3Textfield;

	@FindBy(name = "btnAddPrevLineItem")
	private WebElement btnAddPrevLineItemButton;

	@FindBy(name = "btnAddLineItem")
	private WebElement addLineItemButton;

	@FindBy(name = "Delete Line Item")
	private WebElement DeleteLineItemButton;

	@FindBy(name = "Split claim")
	private WebElement SplitclaimButton;

	@FindBy(name = "totalCharge")
	private WebElement totalChargeTextfield;

	@FindBy(name = "balanceDue")
	private WebElement balanceDueTextfield;

	@FindBy(name = "amountPaid")
	private WebElement amountPaidTextfield;

	@FindBy(name = "copay")
	private WebElement copayTextfield;

	@FindBy(name = "Verify PQRS Codes")
	private WebElement pqrsCodesicon;

	@FindBy(name = "claimsave")
	private WebElement claimsaveButton;

	@FindBy(name = "btnSave")
	private WebElement saveUpdatedclaimButton;

	@FindBy(name = "claimStatusId")
	private WebElement claimStatusDropdown;

	@FindBy(name = "lineItem")
	private WebElement withLineItemscheckbox;

	@FindBy(name = "copyPreviousClaimData")
	private WebElement copyPreviousClaimButton;

	@FindBy(name = "primaryorsecondary")
	private WebElement sendPaperClaimforDropdown;

	@FindBy(name = "SendButton2532222")
	private WebElement viewCMSButton;

	@FindBy(name = "SendButton23234332")
	private WebElement printCMSButton;

	@FindBy(name = "btnBackToList")
	private WebElement backToListButton;

	@FindBy(name = "btnPrevious")
	private WebElement previousButton;

	@FindBy(name = "btnNext")
	private WebElement nextButton;

	@FindBy(name = "btnSaveNext")
	private WebElement saveandNextButton;

	@FindBy(name = "btnUndoChanges")
	private WebElement undoButton;

	@FindBy(linkText = "View Comments |")
	private WebElement viewCommentsLink;

	@FindBy(linkText = "View Superbill | ")
	private WebElement viewSuperBillLink;

	@FindBy(linkText = " Claim History | ")
	private WebElement claimHistoryLink;

	@FindBy(linkText = "View Clearing House / Payer Status ")
	private WebElement viewClearingHouseorPayerStatusLink;

	public void clickonServiceTab() throws InterruptedException {
		ServiceTab.click();
		SupertestScript.driver.switchTo().frame(0);
			}

	public String get_clm_Diagnosis1() {
		String diagnosis1 = diagnosis1Textbox.getAttribute("value");
		return diagnosis1;
	}

	public String get_clm_Diagnosis2() {
		String diagnosis2 = diagnosis2Textbox.getAttribute("value");
		return diagnosis2;
	}

	public String get_clm_Diagnosis3() {
		String diagnosis3 = diagnosis3Textbox.getAttribute("value");
		return diagnosis3;
	}

	public String get_clm_Diagnosis4() {
		String diagnosis4 = diagnosis4Textbox.getAttribute("value");
		return diagnosis4;
	}

	public String get_clm_Diagnosis5() {
		String diagnosis5 = diagnosis5Textbox.getAttribute("value");
		return diagnosis5;
	}

	public String get_clm_Diagnosis6() {
		String diagnosis6 = diagnosis6Textbox.getAttribute("value");
		return diagnosis6;
	}

	public String get_clm_Diagnosis7() {
		String diagnosis7 = diagnosis7Textbox.getAttribute("value");
		return diagnosis7;
	}

	public String get_clm_Diagnosis8() {
		String diagnosis8 = diagnosis8Textbox.getAttribute("value");
		return diagnosis8;
	}

	public String get_clm_Diagnosis9() {
		String diagnosis9 = diagnosis9Textbox.getAttribute("value");
		return diagnosis9;
	}

	public String get_clm_Diagnosis10() {
		String diagnosis10 = diagnosis10Textbox.getAttribute("value");
		return diagnosis10;
	}

	public String get_clm_Diagnosis11() {
		String diagnosis11 = diagnosis11Textbox.getAttribute("value");
		return diagnosis11;
	}

	public String get_clm_Diagnosis12() {
		String diagnosis12 = diagnosis12Textbox.getAttribute("value");
		return diagnosis12;
	}

	public String get_clm_FacilityIdDrorpdown() {
		String selectedFacility = new Select(facilityIdDrorpdown).getFirstSelectedOption().getText();
		return selectedFacility;
	}

	public String get_clm_posDrorpdown() {
		String selectedPOS = new Select(posDrorpdown).getFirstSelectedOption().getText();
		return selectedPOS;
	}

	public String get_clm_ReferringProvider() {
		String referringProvider = new Select(referringProviderDrorpdown).getFirstSelectedOption().getText();
		return referringProvider;
	}

	public String get_clm_ReferringProviderNPI() {
		String referringProviderNPI = new Select(referringProviderNPITextfield).getFirstSelectedOption().getText();
		return referringProviderNPI;
	}

	public String get_clm_OrderingProvider() {
		String orderingProvider = new Select(orderingProviderDrorpdown).getFirstSelectedOption().getText();
		return orderingProvider;
	}

	public String get_clm_OrderingProviderNPI() {
		String referringProviderNPI = new Select(orderingProviderNPITestfield).getFirstSelectedOption().getText();
		return referringProviderNPI;
	}

	public String get_clm_Source() {
		String source = sourceTextfield.getAttribute("value");
		return source;
	}

	public String get_clm_Paymenttype() {
		String paymenttype = new Select(paymenttypeDropdown).getFirstSelectedOption().getText();
		return paymenttype;
	}

	public String get_clm_ReceiptNumber() {
		String checkno = receiptNumberTextfield.getAttribute("value");
		return checkno;
	}

	public String get_clm_Checkamount() {
		String checkamount = paymentAmountTextfield.getAttribute("value");
		return checkamount;
	}

	public String get_clm_DosFrom() {
		String dosFrom = dosFromTextfield.getAttribute("value");
		return dosFrom;
	}

	public String get_clm_DosTo() {
		String dosTo = dosToTextfield.getAttribute("value");
		return dosTo;
	}

	public String get_clm_CptCode() {
		String cptCode = cptCodeTextbox.getAttribute("value");
		return cptCode;
	}

	public String get_clm_Units() {
		String units = unitsTextfield.getAttribute("value");
		return units;
	}

	public String get_clm_CptQualifierDropdown() {
		String cptQualifier = new Select(cptQualifierDropdown).getFirstSelectedOption().getText();
		return cptQualifier;
	}

	public String get_clm_NdcCode() {
		String ndcCode = ndcCodeTextfield.getAttribute("value");
		return ndcCode;
	}

	public String get_clm_NdcQuantity() {
		String ndcQuantity = ndcQuantityTextfield.getAttribute("value");
		return ndcQuantity;
	}

	public String get_clm_NdcQualifierDropdown() {
		String ndcQualifier = new Select(ndcQualifierDropdown).getFirstSelectedOption().getText();
		return ndcQualifier;
	}

	public String get_clm_NdcUnitPrice() {
		String ndcUnitPrice = ndcUnitPriceTextfield.getAttribute("value");
		return ndcUnitPrice;
	}

	public String get_clm_LineNote() {
		String lineNote = lineNoteTextfield.getAttribute("value");
		return lineNote;
	}

	public String get_clm_AppliedCopay() {
		String appliedCopay = appliedCopayTextfield.getAttribute("value");
		return appliedCopay;
	}

	public String get_clm_AuthorizationCode() {
		String authorizationCode = authorizationCodeTextfield.getAttribute("value");
		return authorizationCode;
	}

	public String get_clm_Diagnosis1Applied() {
		String diagnosis1Applied = new Select(diagnosis1AppliedDroupdown).getFirstSelectedOption().getText();
		return diagnosis1Applied;
	}

	public String get_clm_Diagnosis2Applied() {
		String diagnosis2Applied = new Select(diagnosis2AppliedDroupdown).getFirstSelectedOption().getText();
		return diagnosis2Applied;
	}

	public String get_clm_Diagnosis3Applied() {
		String diagnosis3Applied = new Select(diagnosis3AppliedDroupdown).getFirstSelectedOption().getText();
		return diagnosis3Applied;
	}

	public String get_clm_Diagnosis4Applied() {
		String diagnosis4Applied = new Select(diagnosis4AppliedDroupdown).getFirstSelectedOption().getText();
		return diagnosis4Applied;
	}

	public String get_clm_Mod1() {
		String mod1 = mod1Textfield.getAttribute("value");
		return mod1;
	}

	public String get_clm_Mod2() {
		String mod2 = mod2Textfield.getAttribute("value");
		return mod2;
	}

	public String get_clm_Mod3() {
		String mod3 = mod3Textfield.getAttribute("value");
		return mod3;
	}

	public String get_clm_TotalCharge() {
		String totalCharge = totalChargeTextfield.getAttribute("value");
		return totalCharge;
	}

	public String get_clm_BalanceDue() {
		String balanceDue = balanceDueTextfield.getAttribute("value");
		return balanceDue;
	}

	public String get_clm_AmountPaid() {
		String amountPaid = amountPaidTextfield.getAttribute("value");
		return amountPaid;
	}

	public String get_clm_Copay() {
		String copay = copayTextfield.getAttribute("value");
		return copay;
	}

	public String get_clm_ClaimStatusDropdown() {
		String clmStatus = new Select(claimStatusDropdown).getFirstSelectedOption().getText();
		return clmStatus;
	}

	public String get_clm_WithLineItemscheckbox() {
		String withLineItems = withLineItemscheckbox.getAttribute("value");
		return withLineItems;
	}

	public String get_clm_SendPaperClaimforDropdown() {
		String sendPaperClaim = new Select(sendPaperClaimforDropdown).getFirstSelectedOption().getText();
		return sendPaperClaim;
	}

	public void set_clm_Diagnosis1(String diagnosis1) {
		diagnosis1Textbox.clear();
		diagnosis1Textbox.sendKeys(diagnosis1);
		Actions action4 = new Actions(SupertestScript.driver);
		action4.moveToElement(SupertestScript.driver.findElement(By.xpath(
				"/html/body/form/table[3]/tbody/tr[3]/td/div/table/tbody/tr[2]/td/div/div/table/tbody/tr[2]/td[1]")))
				.doubleClick().perform();
	}

	public void set_clm_Diagnosis2(String diagnosis2) {
		diagnosis2Textbox.clear();
		diagnosis2Textbox.sendKeys(diagnosis2);
		Actions action4 = new Actions(SupertestScript.driver);
		action4.moveToElement(SupertestScript.driver.findElement(
				By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='" + diagnosis2 + "'])[1]")))
				.doubleClick().perform();
	}

	public void set_clm_Diagnosis3(String diagnosis3) {
		diagnosis3Textbox.clear();
		diagnosis3Textbox.sendKeys(diagnosis3);
		Actions action4 = new Actions(SupertestScript.driver);
		action4.moveToElement(SupertestScript.driver.findElement(
				By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='" + diagnosis3 + "'])[1]")))
				.doubleClick().perform();
	}

	public void set_clm_Diagnosis4(String diagnosis4) {
		diagnosis4Textbox.clear();
		diagnosis4Textbox.sendKeys(diagnosis4);
		Actions action4 = new Actions(SupertestScript.driver);
		action4.moveToElement(SupertestScript.driver.findElement(
				By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='" + diagnosis4 + "'])[1]")))
				.doubleClick().perform();
	}

	public void set_clm_Diagnosis5(String diagnosis5) {
		diagnosis5Textbox.clear();
		diagnosis5Textbox.sendKeys(diagnosis5);
		Actions action4 = new Actions(SupertestScript.driver);
		action4.moveToElement(SupertestScript.driver.findElement(
				By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='" + diagnosis5 + "'])[1]")))
				.doubleClick().perform();
	}

	public void set_clm_Diagnosis6(String diagnosis6) {
		diagnosis6Textbox.clear();
		diagnosis6Textbox.sendKeys(diagnosis6);
		Actions action4 = new Actions(SupertestScript.driver);
		action4.moveToElement(SupertestScript.driver.findElement(
				By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='" + diagnosis6 + "'])[1]")))
				.doubleClick().perform();
	}

	public void set_clm_Diagnosis7(String diagnosis7) {
		diagnosis7Textbox.clear();
		diagnosis7Textbox.sendKeys(diagnosis7);
		Actions action4 = new Actions(SupertestScript.driver);
		action4.moveToElement(SupertestScript.driver.findElement(
				By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='" + diagnosis7 + "'])[1]")))
				.doubleClick().perform();
	}

	public void set_clm_Diagnosis8(String diagnosis8) {
		diagnosis8Textbox.clear();
		diagnosis8Textbox.sendKeys(diagnosis8);
		Actions action4 = new Actions(SupertestScript.driver);
		action4.moveToElement(SupertestScript.driver.findElement(
				By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='" + diagnosis8 + "'])[1]")))
				.doubleClick().perform();
	}

	public void set_clm_Diagnosis9(String diagnosis9) {
		diagnosis9Textbox.clear();
		diagnosis9Textbox.sendKeys(diagnosis9);
		Actions action4 = new Actions(SupertestScript.driver);
		action4.moveToElement(SupertestScript.driver.findElement(
				By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='" + diagnosis9 + "'])[1]")))
				.doubleClick().perform();
	}

	public void set_clm_Diagnosis10(String diagnosis10) {
		diagnosis10Textbox.clear();
		diagnosis10Textbox.sendKeys(diagnosis10);
		Actions action4 = new Actions(SupertestScript.driver);
		action4.moveToElement(SupertestScript.driver.findElement(
				By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='" + diagnosis10 + "'])[1]")))
				.doubleClick().perform();
	}

	public void set_clm_Diagnosis11(String diagnosis11) {
		diagnosis11Textbox.clear();
		diagnosis11Textbox.sendKeys(diagnosis11);
		Actions action4 = new Actions(SupertestScript.driver);
		action4.moveToElement(SupertestScript.driver.findElement(
				By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='" + diagnosis11 + "'])[1]")))
				.doubleClick().perform();
	}

	public void set_clm_Diagnosis12(String diagnosis12) {
		diagnosis12Textbox.clear();
		diagnosis12Textbox.sendKeys(diagnosis12);
		Actions action4 = new Actions(SupertestScript.driver);
		action4.moveToElement(SupertestScript.driver.findElement(
				By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='" + diagnosis12 + "'])[1]")))
				.doubleClick().perform();
	}

	public void set_clm_Facility(String facilityName) {
	   new Select(facilityIdDrorpdown).selectByVisibleText(facilityName);
	}

	public void set_clm_POS(String POS) {
		new Select(posDrorpdown).selectByVisibleText(POS);
	}

	public void set_clm_ReferringProvider(String referringProvider) {
		new Select(referringProviderDrorpdown).selectByVisibleText(referringProvider);
	}

	public void set_clm_ReferringProviderNPI(String referringProviderNPI) {
		referringProviderNPITextfield.clear();
		referringProviderNPITextfield.sendKeys(referringProviderNPI);
	}

	public void set_clm_OrderingProvider(String orderingProvider) {
		new Select(orderingProviderDrorpdown).selectByVisibleText(orderingProvider);
	}

	public void set_clm_OrderingProviderNPI(String orderingProviderNPI) {
		orderingProviderNPITestfield.clear();
		orderingProviderNPITestfield.sendKeys(orderingProviderNPI);
	}

	public void set_clm_Source(String source) {
		sourceTextfield.clear();
		sourceTextfield.sendKeys(source);
	}

	public void set_clm_Paymenttype(String paymenttype) {
		Select spt = new Select(paymenttypeDropdown);
		spt.selectByVisibleText(paymenttype);
	}

	public void set_clm_ReceiptNumber(String checkno) {
		receiptNumberTextfield.clear();
		receiptNumberTextfield.sendKeys(checkno);
	}

	public void set_clm_paymentAmount(String checkamount) {
		paymentAmountTextfield.clear();
		paymentAmountTextfield.sendKeys(checkamount);
	}

	public void set_clm_DosFrom(String dosFrom) {

		dosFromTextfield.clear();
		dosFromTextfield.sendKeys(dosFrom);
	}

	public void set_clm_DosTo(String dosTo) {
		dosToTextfield.clear();
		dosToTextfield.sendKeys(dosTo);
	}

	public void set_clm_CptCode(String cptcode) {
		cptCodeTextbox.clear();
		cptCodeTextbox.sendKeys(cptcode);
		Actions action4 = new Actions(SupertestScript.driver);
		action4.moveToElement(SupertestScript.driver.findElement(By.xpath(
				"/html/body/form/table[8]/tbody/tr[1]/td[6]/div/table/tbody/tr[2]/td/div/div/table/tbody/tr[2]/td[1]")))
				.doubleClick().perform();
		// action4.moveToElement(SupertestScript.driver.findElement(By.xpath("/html/body/form/table/tbody/tr/td/table[1]/tbody/tr/td/table[4]/tbody/tr[3]/td/div/table/tbody/tr[2]/td/div/div/table/tbody/tr[2]/td[1]"))).doubleClick().perform();
		// action4.moveToElement(SupertestScript.driver.findElement(By.xpath("/html/body/form/table[9]/tbody/tr[1]/td[6]/div/table/tbody/tr[2]/td/div/div/table/tbody/tr[2]/td[1]"))).doubleClick().perform();

	}

	public void set_clm_Units(String units) {
		unitsTextfield.clear();
		unitsTextfield.sendKeys(units);
	}

	public void set_clm_CptQualifier(String cptQualifier) {
		new Select(cptQualifierDropdown).selectByVisibleText(cptQualifier);
	}

	public void set_clm_NdcCode(String ndcCode) {
		ndcCodeTextfield.clear();
		ndcCodeTextfield.sendKeys(ndcCode);
	}

	public void set_clm_NdcQuantity(String ndcQuantity) {
		ndcQuantityTextfield.clear();
		ndcQuantityTextfield.sendKeys(ndcQuantity);
	}

	public void set_clm_NdcQualifier(String ndcQualifier) {
		Select snq = new Select(ndcQualifierDropdown);
		snq.selectByVisibleText(ndcQualifier);
	}

	public void set_clm_NdcUnitPrice(String ndcUnitPrice) {
		ndcUnitPriceTextfield.clear();
		ndcUnitPriceTextfield.sendKeys(ndcUnitPrice);
	}

	public void set_clm_LineNote(String lineNote) {
		lineNoteTextfield.clear();
		lineNoteTextfield.sendKeys(lineNote);
	}

	public void set_clm_AppliedCopay(String appliedCopay) {
		appliedCopayTextfield.clear();
		appliedCopayTextfield.sendKeys(appliedCopay);
	}

	public void set_clm_AuthorizationCode(String authorizationCode) {
		authorizationCodeTextfield.clear();
		authorizationCodeTextfield.sendKeys(authorizationCode);
	}

	public void set_clm_Diagnosis1Applied(String diagnosis1Applied) {
		new Select(diagnosis1AppliedDroupdown).selectByVisibleText(diagnosis1Applied);
	}

	public void set_clm_Diagnosis2Applied(String diagnosis2Applied) {
		new Select(diagnosis2AppliedDroupdown).selectByVisibleText(diagnosis2Applied);
	}

	public void set_clm_Diagnosis3Applied(String diagnosis3Applied) {
		new Select(diagnosis3AppliedDroupdown).selectByVisibleText(diagnosis3Applied);
	}

	public void set_clm_Diagnosis4Applied(String diagnosis4Applied) {
		new Select(diagnosis4AppliedDroupdown).selectByVisibleText(diagnosis4Applied);
	}

	public void set_clm_Mod1(String mod1) {
		mod1Textfield.clear();
		mod1Textfield.sendKeys(mod1);
	}

	public void set_clm_Mod2(String mod2) {
		mod2Textfield.clear();
		mod2Textfield.sendKeys(mod2);
	}

	public void set_clm_Mod3(String mod3) {
		mod3Textfield.clear();
		mod3Textfield.sendKeys(mod3);
	}

	public void set_clm_TotalCharge(String totalCharge) {
		totalChargeTextfield.sendKeys(totalCharge);
	}

	public void set_clm_BalanceDue(String balanceDue) {
		balanceDueTextfield.sendKeys(balanceDue);
	}

	public void set_clm_AmountPaid(String amountPaid) {
		amountPaidTextfield.sendKeys(amountPaid);
	}

	public void set_clm_Copay(String copay) {
		copayTextfield.sendKeys(copay);
	}

	public void set_clm_ClaimStatusDropdown(String claimStatus) {
		new Select(claimStatusDropdown).selectByVisibleText(claimStatus);
	}

	public void set_clm_PaperClaimforDropdown(String sendPaperClaim) {
		new Select(sendPaperClaimforDropdown).selectByVisibleText(sendPaperClaim);
	}

	public void clickonWithLineItemscheckbox() {
		withLineItemscheckbox.click();
	}

	public void clickonCopyPreviousClaimButton() {
		copyPreviousClaimButton.click();
	}

	public void clickonAddPrevLineItemButton() {
		btnAddPrevLineItemButton.click();
	}

	public void clickonAddLineItemButton() {
		addLineItemButton.click();
	}

	public void clickonDeleteLineItemButton() {
		DeleteLineItemButton.click();
	}

	public void clickonSplitclaimButton() {
		SplitclaimButton.click();
	}

	public void clickonViewCMSButton() {
		viewCMSButton.click();
	}

	public void clickonPrintCMSButton() {
		printCMSButton.click();
	}

	public void clickonBackToListButton() {
		backToListButton.click();
	}

	public void clickonPreviousButton() {
		previousButton.click();
	}

	public void clickonNextButton() {
		nextButton.click();
	}

	public void clickonSaveandNextButton() {
		saveandNextButton.click();
	}

	public void clickonUndoButton() {
		undoButton.click();
	}

	public void clickonViewCommentsLink() {
		viewCommentsLink.click();
	}

	public void clickonViewSuperBillLink() {
		viewSuperBillLink.click();
	}

	public void clickonClaimHistoryLink() {
		claimHistoryLink.click();
	}

	public void clickonViewClearingHouseorPayerStatusLink() {
		viewClearingHouseorPayerStatusLink.click();
	}

	public void clickonPQRScodesIcon() {
		pqrsCodesicon.click();
	}

	public void clickonUpdatedclaimSaveButton() {
		saveUpdatedclaimButton.click();
	}

	public void clickonClaimsaveButton() {
		claimsaveButton.click();
	}

}
