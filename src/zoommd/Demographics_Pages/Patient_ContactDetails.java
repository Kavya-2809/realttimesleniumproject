package zoommd.Demographics_Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import zoommd.CommonLibrary.SupertestScript;

public class Patient_ContactDetails {
	public Patient_ContactDetails() {
		PageFactory.initElements(SupertestScript.driver, this);
	}

	@FindBy(xpath = "(.//*[normalize-space(text()) and normalize-space(.)='Last Name:'])[2]/following::input[1]")
	private WebElement patientContact_LastnameTextbox;

	@FindBy(xpath = "(.//*[normalize-space(text()) and normalize-space(.)='First Name:'])[2]/following::input[1]")
	private WebElement patientContact_FirstnameTextbox;

	@FindBy(xpath = "(.//*[normalize-space(text()) and normalize-space(.)='Gender:'])[1]/following::input[2]")
	private WebElement patientContact_Genderdropdown;

	@FindBy(name = "contactDOB")
	private WebElement patientContact_DobTextbox;

	@FindBy(xpath = "(.//*[normalize-space(text()) and normalize-space(.)='SSN:'])[2]/following::input[1]")
	private WebElement patientContact_SSNTextbox;

	@FindBy(xpath = "(.//*[normalize-space(text()) and normalize-space(.)='Address 1:'])[2]/following::input[1]")
	private WebElement patientContact_Address1Textbox;

	@FindBy(xpath = "(.//*[normalize-space(text()) and normalize-space(.)='Address 2:'])[2]/following::input[1]")
	private WebElement patientContact_Address2Textbox;

	@FindBy(xpath = "(.//*[normalize-space(text()) and normalize-space(.)='City:'])[2]/following::input[1]")
	private WebElement patientContact_CityDropdown;

	@FindBy(xpath = "(.//*[normalize-space(text()) and normalize-space(.)='State:'])[2]/following::input[1]")
	private WebElement patientContact_StateDropdown;

	@FindBy(xpath = "(.//*[normalize-space(text()) and normalize-space(.)='Zip Code:'])[2]/following::input[1]")
	private WebElement patientContact_ZipcodeDropdown;

	@FindBy(xpath = "(.//*[normalize-space(text()) and normalize-space(.)='Home Phone:'])[2]/following::input[1]")
	private WebElement patientContact_HomephoneTextbox;

	@FindBy(xpath = "(.//*[normalize-space(text()) and normalize-space(.)='Work Phone:'])[2]/following::input[1]")
	private WebElement patientContact_WorkphoneTextbox;

	@FindBy(xpath = "(.//*[normalize-space(text()) and normalize-space(.)='Cell Phone:'])[2]/following::input[1]")
	private WebElement patientContact_CellphoneTextbox;

	@FindBy(linkText = "Guarantor Details")
	private WebElement guarantordetailsTab;

	@FindBy(linkText = "Contact Details")
	private WebElement contactdetailsTab;

	public String getPatientContact_Lastname() {
		String patientContact_Lastname = patientContact_LastnameTextbox.getAttribute("value");
		return patientContact_Lastname;
	}

	public void setPatientContact_LastnameTextbox(WebElement patientContact_LastnameTextbox) {
		this.patientContact_LastnameTextbox = patientContact_LastnameTextbox;
	}

	public String getPatientContact_Firstname() {
		String patientContact_Firstname = patientContact_FirstnameTextbox.getAttribute("value");
		return patientContact_Firstname;
	}

	public void setPatientContact_FirstnameTextbox(WebElement patientContact_FirstnameTextbox) {
		this.patientContact_FirstnameTextbox = patientContact_FirstnameTextbox;
	}

	public String getPatientContact_Gender() {
		String patientContact_Gender = patientContact_Genderdropdown.getAttribute("value");
		return patientContact_Gender;
	}

	public void setPatientContact_Genderdropdown(WebElement patientContact_Genderdropdown) {
		this.patientContact_Genderdropdown = patientContact_Genderdropdown;
	}

	public String getPatientContact_Dob() {
		String patientContact_Dob = patientContact_DobTextbox.getAttribute("value");
		return patientContact_Dob;
	}

	public void setPatientContact_DobTextbox(WebElement patientContact_DobTextbox) {
		this.patientContact_DobTextbox = patientContact_DobTextbox;
	}

	public String getPatientContact_SSN() {
		String patientContact_SSN = patientContact_SSNTextbox.getAttribute("value");
		return patientContact_SSN;
	}

	public void setPatientContact_SSNTextbox(WebElement patientContact_SSNTextbox) {
		this.patientContact_SSNTextbox = patientContact_SSNTextbox;
	}

	public String getPatientContact_Address() {
		String patientContact_AddressTextbox = patientContact_Address1Textbox.getAttribute("value")
				+ patientContact_Address2Textbox.getAttribute("value");
		return patientContact_AddressTextbox;
	}

	public void setPatientContact_Address1Textbox(WebElement patientContact_AddressTextbox) {
		this.patientContact_Address1Textbox = patientContact_AddressTextbox;
	}

	public void setPatientContact_Address2Textbox(WebElement patientContact_AddressTextbox) {
		this.patientContact_Address2Textbox = patientContact_AddressTextbox;
	}

	public String getPatientContact_City() {
		String patientContact_City = patientContact_CityDropdown.getAttribute("value");
		return patientContact_City;
	}

	public void setPatientContact_CityDropdown(WebElement patientContact_CityDropdown) {
		this.patientContact_CityDropdown = patientContact_CityDropdown;
	}

	public String getPatientContact_State() {
		String patientContact_State = patientContact_StateDropdown.getAttribute("value");
		return patientContact_State;
	}

	public void setPatientContact_StateDropdown(WebElement patientContact_StateDropdown) {
		this.patientContact_StateDropdown = patientContact_StateDropdown;
	}

	public String getPatientContact_Zipcode() {
		String patientContact_Zipcode = patientContact_ZipcodeDropdown.getAttribute("value");
		return patientContact_Zipcode;
	}

	public void setPatientContact_ZipcodeDropdown(WebElement patientContact_ZipcodeDropdown) {
		this.patientContact_ZipcodeDropdown = patientContact_ZipcodeDropdown;
	}

	public String getPatientContact_Homephone() {
		String patientContact_Homephone = patientContact_HomephoneTextbox.getAttribute("value");
		return patientContact_Homephone;
	}

	public void setPatientContact_HomephoneTextbox(WebElement patientContact_HomephoneTextbox) {
		this.patientContact_HomephoneTextbox = patientContact_HomephoneTextbox;
	}

	public String getPatientContact_Workphone() {
		String patientContact_Homephone = patientContact_WorkphoneTextbox.getAttribute("value");
		return patientContact_Homephone;
	}

	public void setPatientContact_Workphone(WebElement patientContact_WorkphoneTextbox) {
		this.patientContact_WorkphoneTextbox = patientContact_WorkphoneTextbox;
	}

	public String getPatientContact_Cellphone() {
		String patientContact_Cellphone = patientContact_CellphoneTextbox.getAttribute("value");
		return patientContact_Cellphone;
	}

	public void setPatientContact_CellphoneTextbox(WebElement patientContact_CellphoneTextbox) {

		this.patientContact_CellphoneTextbox = patientContact_CellphoneTextbox;
	}

	public void clickonGuarantordetailsTab() {
		guarantordetailsTab.click();
	}

	public void clickonContactdetailsTab() {
		contactdetailsTab.click();
	}

	public void editSelectedContact(String ContactName) {
		SupertestScript.driver.findElement(By.xpath(
				"(.//*[normalize-space(text()) and normalize-space(.)='David, Fernandez'])[1]/preceding::div[1]"))
				.click();
		SupertestScript.driver.findElement(By.xpath("//button[text()='Edit'] ")).click();
	}

	public String patientGuarantorType() {
		List<WebElement> radioButton = SupertestScript.driver.findElements(By.name("gurantorType"));
		boolean guarantorSelf = radioButton.get(0).isSelected();
		if (guarantorSelf == true) {
			return "Self";
		} else {
			return "Other";
		}

	}

}
