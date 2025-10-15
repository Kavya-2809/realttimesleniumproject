package zoommd.CreateClaim_Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import zoommd.CommonLibrary.SuperPage;
import zoommd.CommonLibrary.SupertestScript;

public class ProviderTab extends SuperPage {
	public ProviderTab() {
		PageFactory.initElements(SupertestScript.driver, this);
	}

	@FindBy(xpath = "//div[text()='Provider']")
	private WebElement ProviderTab;

	@FindBy(name = "providerLastName")
	private WebElement clm_ProviderLastnameTextbox;

	@FindBy(name = "providerFirstName")
	private WebElement clm_ProviderFirstnameTextbox;

	@FindBy(name = "providerCredentials")
	private WebElement clm_ProviderCredentialsTextbox;

	@FindBy(name = "providerMnemonic")
	private WebElement clm_ProviderMnemonicTextbox;

	@FindBy(name = "providerUpinNo")
	private WebElement clm_ProviderSSNpart1Textbox;

	@FindBy(name = "providerUpinNo1")
	private WebElement clm_ProviderSSNpart2Textbox;

	@FindBy(name = "providerUpinNo2")
	private WebElement clm_ProviderSSNpart3Textbox;

	@FindBy(name = "providerEmail")
	private WebElement clm_ProviderEmailTextbox;

	@FindBy(name = "providerHomeTelephonePart1")
	private WebElement clm_ProviderHomephonePart1Textbox;

	@FindBy(name = "providerHomeTelephonePart2")
	private WebElement clm_ProviderHomephonePart2Textbox;

	@FindBy(name = "providerHomeTelephonePart3")
	private WebElement clm_ProviderHomephonePart3Textbox;

	@FindBy(name = "providerOfficeTelephonePart1")
	private WebElement clm_ProviderOfficephonePart1Textbox;

	@FindBy(name = "providerOfficeTelephonePart2")
	private WebElement clm_ProviderOfficephonePart2Textbox;

	@FindBy(name = "providerOfficeTelephonePart3")
	private WebElement clm_ProviderOfficephonePart3Textbox;

	@FindBy(name = "providerMobilePart1")
	private WebElement clm_ProviderMobilephonePart1Textbox;

	@FindBy(name = "providerMobilePart2")
	private WebElement clm_ProviderMobilephonePart2Textbox;

	@FindBy(name = "providerMobilePart3")
	private WebElement clm_ProviderMobilephonePart3Textbox;

	@FindBy(name = "providerFaxPart1")
	private WebElement clm_ProviderFaxPart1Textbox;

	@FindBy(name = "providerFaxPart2")
	private WebElement clm_ProviderFaxPart2Textbox;

	@FindBy(name = "providerFaxPart3")
	private WebElement clm_ProviderFaxPart3Textbox;

	@FindBy(name = "providerNPI")
	private WebElement clm_ProviderNPITextbox;

	@FindBy(name = "providerTaxID")
	private WebElement clm_ProviderTaxIdTextbox;

	@FindBy(name = "providerTaxonomy")
	private WebElement clm_ProviderTaxonomycodeTextbox;

	@FindBy(name = "groupNPI")
	private WebElement clm_ProviderGroupNPITextbox;

	@FindBy(name = "groupTaxId")
	private WebElement clm_ProviderGroupTaxIdTextbox;

	@FindBy(name = "groupTaxonomy")
	private WebElement clm_ProviderGroupTaxonomycodeTextbox;

	@FindBy(name = "providerBusinessAddress")
	private WebElement clm_ProviderBusinessAddressTextbox;

	@FindBy(name = "providerBusinessCity")
	private WebElement clm_ProviderBusinessCityDropdown;

	@FindBy(name = "providerBusinessState")
	private WebElement clm_ProviderBusinessStateDropdown;

	@FindBy(name = "providerBusinessZipCode")
	private WebElement clm_ProviderBusinessZipcodeDropdown;

	@FindBy(name = "providerBillingAddress")
	private WebElement clm_ProviderBillingAddressTextbox;

	@FindBy(name = "providerBillingCity")
	private WebElement clm_ProviderBillingCityDropdown;

	@FindBy(name = "providerBillingState")
	private WebElement clm_ProviderBillingStateDropdown;

	@FindBy(name = "providerBillingZipCode")
	private WebElement clm_ProviderBillingZipcodeDropdown;

	@FindBy(name = "providerBillingZipCodeExt")
	private WebElement clm_ProviderBillingZipcodeExtTextbox;

	@FindBy(name = "providerPayToAddress")
	private WebElement clm_ProviderPayToAddressTextbox;

	@FindBy(name = "providerPayToCity")
	private WebElement clm_ProviderPayToCityDropdown;

	@FindBy(name = "providerPayToState")
	private WebElement clm_ProviderPayToStateDropdown;

	@FindBy(name = "providerPayToZipCode")
	private WebElement clm_ProviderPayToZipcodeDropdown;

	@FindBy(name = "providerPayToZipCodeExt")
	private WebElement clm_ProviderPayToZipcodeExtTextbox;

	@FindBy(name = "pinSetid")
	private WebElement clm_ProviderPinsetDroopdown;

	@FindBy(name = "checkbox8")
	private WebElement clm_ProviderMedicareParicipationCheckbox;

	@FindBy(name = "providerMedicareProviderNo")
	private WebElement clm_MedicareProviderTextfield;

	@FindBy(name = "providerLicense")
	private WebElement clm_providerLicense;

	@FindBy(name = "providerSpecialty")
	private WebElement clm_ProviderSpecialty;

	@FindBy(name = "providerAddress")
	private WebElement clm_ProviderAddressTextbox;

	@FindBy(name = "providerCity")
	private WebElement clm_ProviderCityTextbox;

	@FindBy(name = "providerState")
	private WebElement clm_ProviderStateTextbox;

	@FindBy(name = "providerZipCode")
	private WebElement clm_ProviderZipcodeTextbox;

	@FindBy(xpath = "//div[text()='Save Povider Details']")
	private WebElement saveProviderDetailsButton;

	public void clickonProviderTab() {
		ProviderTab.click();
		SupertestScript.driver.switchTo().frame(0);
	}

	public void selectProviderfromAutosearchbox(String providerName) {
		//SupertestScript.driver.findElement(By.id("provName")).clear();
		// SupertestScript.driver.findElement(By.name("providerLastName")).clear();
		SupertestScript.driver.findElement(By.id("provName")).sendKeys(providerName);
		Actions action2 = new Actions(SupertestScript.driver);
		action2.moveToElement(SupertestScript.driver
				.findElement(By.xpath("//*[@id=\"gridbox\"]/table/tbody/tr[2]/td/div/div/table/tbody/tr[2]/td[3]")))
				.doubleClick().perform();
	}
	
	public void set_clm_ProviderPinset(String ProviderPinset) {
		try{
			Thread.sleep(1000);
			Select pps = new Select(clm_ProviderPinsetDroopdown);
				pps.selectByVisibleText(ProviderPinset);
				}
		catch(Exception e) {
			System.out.println("Exception in setpinset" + e.getMessage() );
		}
	}


	public void editClaimProviderfromAutosearchbox(String providerName) {
		// SupertestScript.driver.findElement(By.id("provName")).clear();
		SupertestScript.driver.findElement(By.id("pName")).clear();
		SupertestScript.driver.findElement(By.id("pName")).sendKeys(providerName);
		Actions action2 = new Actions(SupertestScript.driver);
		action2.moveToElement(SupertestScript.driver.findElement(
				By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='" + providerName + "'])[1]")))
				.doubleClick().perform();
	}

	public String get_clm_ProviderLastname() {
		String ProviderLastname = clm_ProviderLastnameTextbox.getAttribute("value");
		return ProviderLastname;
	}

	public String get_clm_ProviderFirstname() {
		String ProviderFirstname = clm_ProviderFirstnameTextbox.getAttribute("value");
		return ProviderFirstname;
	}

	public String get_clm_ProviderDegree() {
		String ProviderDegree = clm_ProviderCredentialsTextbox.getAttribute("value");
		return ProviderDegree;
	}

	public String get_clm_ProviderMnemonic() {
		String ProviderMnemonic = clm_ProviderMnemonicTextbox.getAttribute("value");
		return ProviderMnemonic;
	}

	public String get_clm_ProviderEmail() {
		String ProviderEmail = clm_ProviderEmailTextbox.getAttribute("value");
		return ProviderEmail;
	}

	public String get_clm_ProviderOfficephone() {
		String ProviderOfficephone = clm_ProviderOfficephonePart1Textbox.getAttribute("value") + "-"
				+ clm_ProviderOfficephonePart2Textbox.getAttribute("value") + "-"
				+ clm_ProviderOfficephonePart3Textbox.getAttribute("value");
		return ProviderOfficephone;
	}

	public String get_clm_ProviderHomephone() {
		String ProviderHomephone = clm_ProviderHomephonePart1Textbox.getAttribute("value") + "-"
				+ clm_ProviderHomephonePart2Textbox.getAttribute("value") + "-"
				+ clm_ProviderHomephonePart3Textbox.getAttribute("value");
		return ProviderHomephone;
	}

	public String get_clm_ProviderCellphone() {
		String ProviderCellphone = clm_ProviderMobilephonePart1Textbox.getAttribute("value") + "-"
				+ clm_ProviderMobilephonePart2Textbox.getAttribute("value") + "-"
				+ clm_ProviderMobilephonePart3Textbox.getAttribute("value");
		return ProviderCellphone;
	}

	public String get_clm_ProviderFaxNumber() {
		String ProviderFax = clm_ProviderFaxPart1Textbox.getAttribute("value") + "-"
				+ clm_ProviderFaxPart2Textbox.getAttribute("value") + "-"
				+ clm_ProviderFaxPart3Textbox.getAttribute("value");
		return ProviderFax;
	}

	public String get_clm_ProviderNPI() {
		String ProviderNpi = clm_ProviderNPITextbox.getAttribute("value");
		return ProviderNpi;
	}

	public String get_clm_ProviderTaxId() {
		String ProviderTaxId = clm_ProviderTaxIdTextbox.getAttribute("value");
		return ProviderTaxId;
	}

	public String get_clm_ProviderTaxonomy() {
		String ProviderTaxonomy = clm_ProviderTaxonomycodeTextbox.getAttribute("value");
		return ProviderTaxonomy;
	}

	public String get_clm_ProviderGroupNPI() {
		String ProviderGroupNpi = clm_ProviderGroupNPITextbox.getAttribute("value");
		return ProviderGroupNpi;
	}

	public String get_clm_ProviderGroupTaxId() {
		String ProviderGroupTaxId = clm_ProviderGroupTaxIdTextbox.getAttribute("value");
		return ProviderGroupTaxId;
	}

	public String get_clm_ProviderGroupTaxonomy() {
		String ProviderGroupTaxonomy = clm_ProviderGroupTaxonomycodeTextbox.getAttribute("value");
		return ProviderGroupTaxonomy;
	}

	public String get_clm_ProviderSSN() {
		String ProviderSSN = clm_ProviderSSNpart1Textbox.getAttribute("value") + "-"
				+ clm_ProviderSSNpart2Textbox.getAttribute("value") + "-"
				+ clm_ProviderSSNpart3Textbox.getAttribute("value");
		return ProviderSSN;
	}

	public String get_clm_ProviderBusinessAddress() {
		String ProviderBusinessAddress = clm_ProviderBusinessAddressTextbox.getAttribute("value");
		return ProviderBusinessAddress;
	}

	public String get_clm_ProviderBusinessCity() {
		String ProviderBusinessCity = clm_ProviderBusinessCityDropdown.getAttribute("value");
		return ProviderBusinessCity;
	}

	public String get_clm_ProviderBusinessState() {
		String ProviderBusinessState = clm_ProviderBusinessStateDropdown.getAttribute("value");
		return ProviderBusinessState;
	}

	public String get_clm_ProviderBusinessZipcode() {
		String ProviderBusinessZipcode = clm_ProviderBusinessZipcodeDropdown.getAttribute("value");
		return ProviderBusinessZipcode;
	}

	public String get_clm_ProviderBillingAddress() {
		String ProviderBillingAddress = clm_ProviderBillingAddressTextbox.getAttribute("value");
		return ProviderBillingAddress;
	}

	public String get_clm_ProviderBillingCity() {
		String ProviderBillingCity = clm_ProviderBillingCityDropdown.getAttribute("value");
		return ProviderBillingCity;
	}

	public String get_clm_ProviderBillingState() {
		String ProviderBillingState = clm_ProviderBillingStateDropdown.getAttribute("value");
		return ProviderBillingState;
	}

	public String get_clm_ProviderBillingZipcode() {
		String ProviderBillingZipcode = clm_ProviderBillingZipcodeDropdown.getAttribute("value");
		return ProviderBillingZipcode;
	}

	public String get_clm_ProviderBillingZipcodeExt() {
		String ProviderBillingZipcodeExt = clm_ProviderBillingZipcodeExtTextbox.getAttribute("value");
		return ProviderBillingZipcodeExt;
	}

	public String get_clm_ProviderPayToAddress() {
		String ProviderPayToAddress = clm_ProviderPayToAddressTextbox.getAttribute("value");
		return ProviderPayToAddress;
	}

	public String get_clm_ProviderPayToCity() {
		String ProviderPayToCity = clm_ProviderPayToCityDropdown.getAttribute("value");
		return ProviderPayToCity;
	}

	public String get_clm_ProviderPayToState() {
		String ProviderPayToState = clm_ProviderPayToStateDropdown.getAttribute("value");
		return ProviderPayToState;
	}

	public String get_clm_ProviderPayToZipcode() {
		String ProviderPayToZipcode = clm_ProviderPayToZipcodeDropdown.getAttribute("value");
		return ProviderPayToZipcode;
	}

	public String get_clm_ProviderPayToZipcodeExt() {
		String providerPayToZipcodeExt = clm_ProviderPayToZipcodeExtTextbox.getAttribute("value");
		return providerPayToZipcodeExt;
	}

	public String get_clm_ProviderAddress() {
		String providerAddressTextbox = clm_ProviderAddressTextbox.getAttribute("value");
		return providerAddressTextbox;
	}

	public String get_clm_ProviderCity() {
		String providerCity = clm_ProviderCityTextbox.getAttribute("value");
		return providerCity;
	}

	public String get_clm_ProviderState() {
		String providerStateTextbox = clm_ProviderStateTextbox.getAttribute("value");
		return providerStateTextbox;
	}

	public String get_clm_ProviderZipcode() {
		String providerZipcodeTextbox = clm_ProviderZipcodeTextbox.getAttribute("value");
		return providerZipcodeTextbox;
	}

	public String get_clm_ProviderPinset() {
		String ProviderPinset = new Select(clm_ProviderPinsetDroopdown).getFirstSelectedOption().getText();
		return ProviderPinset;
	}

	public String get_clm_ProviderMedicareParticipationCheckbox() {
		String medicareParticipationCheckbox = clm_ProviderMedicareParicipationCheckbox.getAttribute("value");
		return medicareParticipationCheckbox;
	}

	public String get_clm_MedicareProviderTextfield() {
		String MedicareProviderTextfield = clm_MedicareProviderTextfield.getAttribute("value");
		return MedicareProviderTextfield;
	}

	public String get_clm_ProviderLicense() {
		String providerLicense = clm_providerLicense.getAttribute("value");
		return providerLicense;
	}

	public String get_clm_ProviderSpecialty() {
		String ProviderSpecialty = clm_ProviderSpecialty.getAttribute("value");
		return ProviderSpecialty;
	}

	public void set_clm_ProviderLastnameTextbox(String clm_ProviderLastname) {
		clm_ProviderLastnameTextbox.sendKeys(clm_ProviderLastname);
	}

	public void set_clm_ProviderFirstnameTextbox(String clm_ProviderFirstname) {
		clm_ProviderFirstnameTextbox.sendKeys(clm_ProviderFirstname);
	}

	public void set_clm_ProviderCredentialsTextbox(String clm_ProviderCredentials) {
		clm_ProviderCredentialsTextbox.sendKeys(clm_ProviderCredentials);
	}

	public void set_clm_ProviderMnemonicTextbox(String clm_ProviderMnemonic) {
		clm_ProviderMnemonicTextbox.sendKeys(clm_ProviderMnemonic);
	}

	public void set_clm_ProviderSSNTextbox(String clm_ProviderSSNpart) {
		clm_ProviderSSNpart1Textbox.sendKeys(clm_ProviderSSNpart.substring(0, 2));
		clm_ProviderSSNpart2Textbox.sendKeys(clm_ProviderSSNpart.substring(3, 5));
		clm_ProviderSSNpart3Textbox.sendKeys(clm_ProviderSSNpart.substring(6, 9));

	}

	public void set_clm_ProviderEmailTextbox(String clm_ProviderEmai) {
		clm_ProviderEmailTextbox.sendKeys(clm_ProviderEmai);
	}

	public void set_clm_ProviderHomephoneTextbox(String clm_ProviderHomephone) {
		clm_ProviderHomephonePart1Textbox.sendKeys(clm_ProviderHomephone.substring(0, 2));
		clm_ProviderHomephonePart2Textbox.sendKeys(clm_ProviderHomephone.substring(3, 5));
		clm_ProviderHomephonePart3Textbox.sendKeys(clm_ProviderHomephone.substring(6, 9));
	}

	public void set_clm_ProviderOfficephoneTextbox(String clm_ProviderOfficephone) {
		clm_ProviderOfficephonePart1Textbox.sendKeys(clm_ProviderOfficephone.substring(0, 2));
		clm_ProviderOfficephonePart2Textbox.sendKeys(clm_ProviderOfficephone.substring(3, 5));
		clm_ProviderOfficephonePart3Textbox.sendKeys(clm_ProviderOfficephone.substring(6, 9));
		clm_ProviderOfficephonePart1Textbox.sendKeys(clm_ProviderOfficephone);
	}

	public void set_clm_ProviderMobilephoneTextbox(String clm_ProviderMobilephone) {
		clm_ProviderMobilephonePart1Textbox.sendKeys(clm_ProviderMobilephone.substring(0, 2));
		clm_ProviderMobilephonePart2Textbox.sendKeys(clm_ProviderMobilephone.substring(3, 5));
		clm_ProviderMobilephonePart3Textbox.sendKeys(clm_ProviderMobilephone.substring(6, 9));
	}

	public void set_clm_ProviderFaxTextbox(String clm_ProviderFax) {
		clm_ProviderFaxPart1Textbox.sendKeys(clm_ProviderFax.substring(0, 2));
		clm_ProviderFaxPart2Textbox.sendKeys(clm_ProviderFax.substring(3, 5));
		clm_ProviderFaxPart3Textbox.sendKeys(clm_ProviderFax.substring(6, 9));
	}

	public void set_clm_ProviderNPITextbox(String clm_ProviderNPI) {
		clm_ProviderNPITextbox.sendKeys(clm_ProviderNPI);
	}

	public void set_clm_ProviderTaxIdTextbox(String clm_ProviderTaxId) {
		clm_ProviderTaxIdTextbox.sendKeys(clm_ProviderTaxId);
	}

	public void set_clm_ProviderTaxonomycodeTextbox(String clm_ProviderTaxonomycode) {
		clm_ProviderTaxonomycodeTextbox.sendKeys(clm_ProviderTaxonomycode);
	}

	public void set_clm_ProviderGroupNPITextbox(String clm_ProviderGroupNPI) {
		clm_ProviderGroupNPITextbox.sendKeys(clm_ProviderGroupNPI);
	}

	public void set_clm_ProviderGroupTaxIdTextbox(String clm_ProviderGroupTaxId) {
		clm_ProviderGroupTaxIdTextbox.sendKeys(clm_ProviderGroupTaxId);
	}

	public void set_clm_ProviderGroupTaxonomycodeTextbox(String clm_ProviderGroupTaxonomycode) {
		clm_ProviderGroupTaxonomycodeTextbox.sendKeys(clm_ProviderGroupTaxonomycode);
	}

	public void set_clm_ProviderBusinessAddressTextbox(String clm_ProviderBusinessAddress) {
		clm_ProviderBusinessAddressTextbox.sendKeys(clm_ProviderBusinessAddress);
	}

	public void set_clm_ProviderBusinessCityDropdown(String clm_ProviderBusinessCity) {
		clm_ProviderBusinessCityDropdown.sendKeys(clm_ProviderBusinessCity);
	}

	public void set_clm_ProviderBusinessStateDropdown(String clm_ProviderBusinessState) {
		clm_ProviderBusinessStateDropdown.sendKeys(clm_ProviderBusinessState);
	}

	public void set_clm_ProviderBusinessZipcodeDropdown(String clm_ProviderBusinessZipcode) {
		clm_ProviderBusinessZipcodeDropdown.sendKeys(clm_ProviderBusinessZipcode);
	}

	public void set_clm_ProviderBillingAddressTextbox(String clm_ProviderBillingAddress) {
		clm_ProviderBillingAddressTextbox.sendKeys(clm_ProviderBillingAddress);
	}

	public void set_clm_ProviderBillingCityDropdown(String clm_ProviderBillingCity) {
		clm_ProviderBillingCityDropdown.sendKeys(clm_ProviderBillingCity);
	}

	public void set_clm_ProviderBillingStateDropdown(String clm_ProviderBillingState) {
		clm_ProviderBillingStateDropdown.sendKeys(clm_ProviderBillingState);
	}

	public void set_clm_ProviderBillingZipcodeDropdown(String clm_ProviderBillingZipcode) {
		clm_ProviderBillingZipcodeDropdown.sendKeys(clm_ProviderBillingZipcode);
	}

	public void set_clm_ProviderBillingZipcodeExtTextbox(String clm_ProviderBillingZipcodeExt) {
		clm_ProviderBillingZipcodeExtTextbox.sendKeys(clm_ProviderBillingZipcodeExt);
	}

	public void set_clm_ProviderPayToAddressTextbox(String clm_ProviderPayToAddress) {
		clm_ProviderPayToAddressTextbox.sendKeys(clm_ProviderPayToAddress);
	}

	public void set_clm_ProviderPayToCityDropdown(String clm_ProviderPayToCity) {
		clm_ProviderPayToCityDropdown.sendKeys(clm_ProviderPayToCity);
	}

	public void set_clm_ProviderPayToStateDropdown(String clm_ProviderPayToState) {
		clm_ProviderPayToStateDropdown.sendKeys(clm_ProviderPayToState);
	}

	public void set_clm_ProviderPayToZipcodeDropdown(String clm_ProviderPayToZipcode) {
		clm_ProviderPayToZipcodeDropdown.sendKeys(clm_ProviderPayToZipcode);
	}

	public void set_clm_ProviderPayToZipcodeExtTextbox(String clm_ProviderPayToZipcodeExt) {
		clm_ProviderPayToZipcodeExtTextbox.sendKeys(clm_ProviderPayToZipcodeExt);
	}

	public void set_clm_ProviderAddress(String providerAddressTextbox) {
		clm_ProviderAddressTextbox.sendKeys(providerAddressTextbox);
	}

	public void set_clm_ProviderCity(String providerCityDropdown) {
		clm_ProviderCityTextbox.sendKeys(providerCityDropdown);
	}

	public void set_clm_ProviderState(String providerStateDropdown) {
		clm_ProviderStateTextbox.sendKeys(providerStateDropdown);
	}

	public void set_clm_ProviderZipcode(String providerZipcodeDropdown) {
		clm_ProviderZipcodeTextbox.sendKeys(providerZipcodeDropdown);
	}

	public void set_clm_ProviderMedicareParticipationCheckbox() {
		clm_ProviderMedicareParicipationCheckbox.click();
	}

	public void set_clm_MedicareProviderTextfield(String medicareProvider) {
		clm_MedicareProviderTextfield.sendKeys(medicareProvider);
	}

	public void clickonSaveProviderDetailsButton(String ProviderPinset) {
		saveProviderDetailsButton.click();
	}

	public void set_clm_ProviderLicense(String providerLicense) {
		clm_providerLicense.sendKeys(providerLicense);
	}

	public void set_clm_ProviderSpecialty(String ProviderSpecialty) {
		clm_ProviderSpecialty.sendKeys("ProviderSpecialty");
		;
	}

}
