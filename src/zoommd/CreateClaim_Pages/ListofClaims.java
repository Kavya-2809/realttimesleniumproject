package zoommd.CreateClaim_Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import zoommd.CommonLibrary.SuperPage;
import zoommd.CommonLibrary.SupertestScript;

public class ListofClaims extends SuperPage {
	public ListofClaims() {

		PageFactory.initElements(SupertestScript.driver, this);
	}

	@FindBy(xpath = "//div[@id='claimsgridbox']/table/tbody/tr[2]/td/div/div/table/tbody/tr[2]/td[17]")
	private WebElement firstclaimID;

	@FindBy(xpath = "//div[@id='claimsgridbox']/table/tbody/tr[2]/td/div/div/table/tbody/tr[2]/td[3]")
	private WebElement firstpatientName;

	@FindBy(name = "claimProviderId")
	private WebElement providerSearchDropdown;

	@FindBy(name = "facilityId")
	private WebElement facilitySearchDropdown;

	@FindBy(name = "insuranceType")
	private WebElement insuranceTypeSearchDropdown;

	@FindBy(name = "insuranceCompanyName")
	private WebElement insuranceCompanyNameSearchTextfield;

	@FindBy(name = "claimNo")
	private WebElement claimIdSearchTextfield;

	@FindBy(name = "claimStatusId")
	private WebElement claimStatusDropdown;

	@FindBy(name = "dateOfClaim")
	private WebElement claimDateSearchDropdown;

	@FindBy(name = "claimDOSFrom")
	private WebElement claimDOSFromSearchTextfield;

	@FindBy(name = "claimDOSTo")
	private WebElement claimDOSToSearchTextfield;

	@FindBy(name = "patientAccountNo")
	private WebElement patientAccountNoSearchTextfield;

	@FindBy(name = "claimLastName")
	private WebElement claimLastNameSearchTextfield;

	@FindBy(name = "claimFirstName")
	private WebElement claimFirstNameSearchTextfield;

	@FindBy(name = "claimDOB")
	private WebElement claimDOBSearchTextfield;

	@FindBy(name = "externalAccountNo")
	private WebElement externalAccountNoearchTextfield;

	@FindBy(name = "eligibilityStatus")
	private WebElement eligibilitySearchDropdown;

	@FindBy(name = "claimAge")
	private WebElement claimAgeSearchDropdown;

	@FindBy(name = "claimAgingBy")
	private WebElement claimAgingBySearchDropdown;

	@FindBy(xpath = "//*[@id='claimsearch_ac1']/table[2]/tbody/tr/td[1]/input")
	private WebElement searchButton;

	@FindBy(xpath = "//*[@id='claimsearch_ac1']/table[2]/tbody/tr/td[1]/input")
	private WebElement clearButton;

	public String getFirstClaimID() {
		firstclaimID.click();
		String claimid = firstclaimID.getAttribute("title");
		return claimid;
	}

	public String getFirstPatientName() {
		firstpatientName.click();
		String patName = firstpatientName.getAttribute("title");
		return patName;
	}

	public void setProviderSearchDropdown(String provider) {
		new Select(providerSearchDropdown).selectByVisibleText(provider);

	}

	public void setFacilitySearchDropdown(String facilitySearch) {
		new Select(facilitySearchDropdown).selectByVisibleText(facilitySearch);
	}

	public void setInsuranceTypeSearchDropdown(String insuranceTypeSearch) {
		new Select(insuranceTypeSearchDropdown).selectByVisibleText(insuranceTypeSearch);
	}

	public void setInsuranceCompanyNameSearchTextfield(String insuranceCompanyNameSearch) {
		insuranceCompanyNameSearchTextfield.clear();
		insuranceCompanyNameSearchTextfield.sendKeys(insuranceCompanyNameSearch);
	}

	public void setClaimIdSearchTextfield(String claimIdSearch) {
		claimIdSearchTextfield.clear();
		claimIdSearchTextfield.sendKeys(claimIdSearch);

	}

	public void setClaimStatusDropdown(String claimStatus) {
		claimStatusDropdown.clear();
		claimStatusDropdown.sendKeys(claimStatus);
	}

	public void setClaimDateSearchDropdown(String claimDateSearch) {
		claimDateSearchDropdown.clear();
		claimDateSearchDropdown.sendKeys(claimDateSearch);
	}

	public void setClaimDOSFromSearchTextfield(String claimDOSFromSearch) {
		claimDOSFromSearchTextfield.clear();
		claimDOSFromSearchTextfield.sendKeys(claimDOSFromSearch);
	}

	public void setClaimDOSToSearchTextfield(String claimDOSToSearch) {
		claimDOSToSearchTextfield.clear();
		claimDOSToSearchTextfield.sendKeys(claimDOSToSearch);
	}

	public void setPatientAccountNoSearchTextfield(String patientAccountNoSearch) {
		patientAccountNoSearchTextfield.clear();
		patientAccountNoSearchTextfield.sendKeys(patientAccountNoSearch);
	}

	public void setClaimLastNameSearchTextfield(String claimLastNameSearch) {
		claimLastNameSearchTextfield.clear();
		claimLastNameSearchTextfield.sendKeys(claimLastNameSearch);
	}

	public void setClaimFirstNameSearchTextfield(String claimFirstNameSearch) {
		claimFirstNameSearchTextfield.clear();
		claimFirstNameSearchTextfield.sendKeys(claimFirstNameSearch);
	}

	public void setClaimDOBSearchTextfield(String claimDOBSearch) {
		claimDOBSearchTextfield.clear();
		claimDOBSearchTextfield.sendKeys(claimDOBSearch);

	}

	public void setExternalAccountNoearchTextfield(String externalAccountNoearch) {
		externalAccountNoearchTextfield.clear();
		externalAccountNoearchTextfield.sendKeys(externalAccountNoearch);
	}

	public void setEligibilitySearchDropdown(String eligibilitySearch) {
		new Select(eligibilitySearchDropdown).selectByVisibleText(eligibilitySearch);
	}

	public void setClaimAgeSearchDropdown(String claimAgeSearch) {
		new Select(claimAgeSearchDropdown).selectByVisibleText(claimAgeSearch);
	}

	public void setClaimAgingBySearchDropdown(String claimAgingBySearch) {
		new Select(claimAgingBySearchDropdown).selectByVisibleText(claimAgingBySearch);
	}

	public void doubleclickonSelectedclaim() {
		firstpatientName.click();
		Actions a = new Actions(SupertestScript.driver);
		a.moveToElement(firstpatientName).doubleClick().perform();
	}

	public void clickonSearchClaimButton() {
		searchButton.click();
	}

	public void setClearClaimButton() {
		clearButton.click();
	}

	public WebElement getProviderSearchDropdown() {
		return providerSearchDropdown;
	}

	public WebElement getFacilitySearchDropdown() {
		return facilitySearchDropdown;
	}

	public WebElement getInsuranceTypeSearchDropdown() {
		return insuranceTypeSearchDropdown;
	}

	public WebElement getInsuranceCompanyNameSearchTextfield() {
		return insuranceCompanyNameSearchTextfield;
	}

	public WebElement getClaimIdSearchTextfield() {
		return claimIdSearchTextfield;
	}

	public WebElement getClaimStatusDropdown() {
		return claimStatusDropdown;
	}

	public WebElement getClaimDateSearchDropdown() {
		return claimDateSearchDropdown;
	}

	public WebElement getClaimDOSFromSearchTextfield() {
		return claimDOSFromSearchTextfield;
	}

	public WebElement getClaimDOSToSearchTextfield() {
		return claimDOSToSearchTextfield;
	}

	public WebElement getPatientAccountNoSearchTextfield() {
		return patientAccountNoSearchTextfield;
	}

	public WebElement getClaimLastNameSearchTextfield() {
		return claimLastNameSearchTextfield;
	}

	public WebElement getClaimFirstNameSearchTextfield() {
		return claimFirstNameSearchTextfield;
	}

	public WebElement getClaimDOBSearchTextfield() {
		return claimDOBSearchTextfield;
	}

	public WebElement getExternalAccountNoearchTextfield() {
		return externalAccountNoearchTextfield;
	}

	public WebElement getEligibilitySearchDropdown() {
		return eligibilitySearchDropdown;
	}

	public WebElement getClaimAgeSearchDropdown() {
		return claimAgeSearchDropdown;
	}

	public WebElement getClaimAgingBySearchDropdown() {
		return claimAgingBySearchDropdown;
	}

	public WebElement getSearchButton() {
		return searchButton;
	}

	public WebElement getClearButton() {
		return clearButton;
	}

}
