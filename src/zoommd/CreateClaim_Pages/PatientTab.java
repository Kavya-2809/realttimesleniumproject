package zoommd.CreateClaim_Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import zoommd.CommonLibrary.SuperPage;
import zoommd.CommonLibrary.SupertestScript;

public class PatientTab extends SuperPage {

	public PatientTab() {

		PageFactory.initElements(SupertestScript.driver, this);
	}

	@FindBy(xpath = "/html/body/form/table/tbody/tr/td/table[1]/tbody/tr[4]/td/table/tbody/tr/td/table/tbody/tr/td/div/div/div[1]/div/div[1]/div[3]")
	private WebElement patientTab;

	@FindBy(name = "lastName")
	private WebElement clm_PatientLastnameTextbox;

	@FindBy(name = "firstName")
	private WebElement clm_PatientFirstnameTextbox;

	@FindBy(name = "gender")
	private WebElement clm_PatientGenderdropdown;

	@FindBy(name = "dob")
	private WebElement clm_PatientDobTextbox;

	@FindBy(name = "ssnPart1")
	private WebElement clm_PatientSSNpart1Textbox;

	@FindBy(name = "ssnPart2")
	private WebElement clm_PatientSSNpart2Textbox;

	@FindBy(name = "ssnPart3")
	private WebElement clm_PatientSSNpart3Textbox;

	@FindBy(name = "patientEmail")
	private WebElement clm_PatientEmailTextbox;

	@FindBy(name = "employmentStatusId")
	private WebElement clm_PatientEmploymentStatusDropdown;

	@FindBy(name = "maritalStatusId")
	private WebElement clm_PatientMaritalStatusDropdown;

	@FindBy(name = "address")
	private WebElement clm_PatientAddressTextbox;

	@FindBy(name = "city")
	private WebElement clm_PatientCityDropdown;

	@FindBy(name = "state")
	private WebElement clm_PatientStateDropdown;

	@FindBy(name = "zipcode")
	private WebElement clm_PatientZipcodeDropdown;

	@FindBy(name = "patientZipcodeExtension")
	private WebElement clm_PatientZipcodeExtTextbox;

	@FindBy(name = "homePhonePart1")
	private WebElement clm_PatientHomephonePart1Textbox;

	@FindBy(name = "homePhonePart2")
	private WebElement clm_PatientHomephonePart2Textbox;

	@FindBy(name = "homePhonePart3")
	private WebElement clm_PatientHomephonePart3Textbox;

	@FindBy(name = "workPhonePart1")
	private WebElement clm_PatientWorkphonePart1Textbox;

	@FindBy(name = "workPhonePart2")
	private WebElement clm_PatientWorkphonePart2Textbox;

	@FindBy(name = "workPhonePart3")
	private WebElement clm_PatientWorkphonePart3Textbox;

	@FindBy(name = "cellPhonePart1")
	private WebElement clm_PatientCellphonePart1Textbox;

	@FindBy(name = "cellPhonePart2")
	private WebElement clm_PatientCellphonePart2Textbox;

	@FindBy(name = "cellPhonePart3")
	private WebElement clm_PatientCellphonePart3Textbox;

	@FindBy(name = "isAddressUpdateNotAllowedFromEligibility")
	private WebElement clm_PatientEligibilityCheckbox;

	@FindBy(name = "guarantorsList")
	private WebElement guarantorsListDropdown;

	@FindBy(name = "guarantorLastName")
	private WebElement gurantor_LastnameTextbox;

	@FindBy(name = "guarantorFirstName")
	private WebElement gurantor_FirstnameTextbox;

	@FindBy(name = "guarantorGender")
	private WebElement gurantor_Genderdropdown;

	// @FindBy(name = "gurantorRelationshipId")
	@FindBy(className = "EHRWebDropDown")
	private WebElement guarantorRelationshiptopatientDropdown;

	@FindBy(name = "guarantorDob")
	private WebElement gurantor_DobTextbox;

	@FindBy(name = "guarantorAddress")
	private WebElement gurantor_AddressTextbox;

	@FindBy(name = "guarantorCity")
	private WebElement gurantor_CityDropdown;

	@FindBy(name = "guarantorState")
	private WebElement gurantor_StateDropdown;

	@FindBy(name = "guarantorZipCode")
	private WebElement gurantor_ZipcodeDropdown;

	@FindBy(name = "guarantorHomePhonePart1")
	private WebElement gurantor_Homephone1Textbox;

	@FindBy(name = "guarantorHomePhonePart2")
	private WebElement gurantor_Homephone2Textbox;

	@FindBy(name = "guarantorHomePhonePart3")
	private WebElement gurantor_Homephone3Textbox;

	@FindBy(name = "guarantorWorkPhonePart1")
	private WebElement gurantor_Workphone1Textbox;

	@FindBy(name = "guarantorWorkPhonePart2")
	private WebElement gurantor_Workphone2Textbox;

	@FindBy(name = "guarantorWorkPhonePart3")
	private WebElement gurantor_Workphone3Textbox;

	@FindBy(name = "guarantorCellPhonePart1")
	private WebElement gurantor_Cellphone1Textbox;

	@FindBy(name = "guarantorCellPhonePart2")
	private WebElement gurantor_Cellphone2Textbox;

	@FindBy(name = "guarantorCellPhonePart3")
	private WebElement gurantor_Cellphone3Textbox;

	@FindBy(name = "guarantorSsnPart1")
	private WebElement gurantor_SSN1Textbox;

	@FindBy(name = "guarantorSsnPart2")
	private WebElement gurantor_SSN2Textbox;

	@FindBy(name = "guarantorSsnPart3")
	private WebElement gurantor_SSN3Textbox;
	
	@FindBy(id = "pName")
	private WebElement patientName;
	

	public void clickonPatientTab() {
		patientTab.click();
		SupertestScript.driver.switchTo().frame(0);
	}

	public void selectPatientfromAutosearchbox(String PatName) throws InterruptedException {
		//String s1 = PatName.toUpperCase();
		//s1 = s1.replaceAll(",", ", ");
		Thread.sleep(1000);
		patientName.sendKeys(PatName);
		Actions act2 = new Actions(SupertestScript.driver);
		act2.moveToElement(SupertestScript.driver.findElement(
				By.xpath("//*[@id=\"patientGridbox\"]/table/tbody/tr[2]/td/div/div/table/tbody/tr[2]/td[2]\r\n")))
				.doubleClick().perform();
	}
	public String get_clm_PatientLastname() {
		String patLN = clm_PatientLastnameTextbox.getAttribute("value");
		return patLN;
	}

	public String get_clm_PatientFirstname() {
		String patFN = clm_PatientFirstnameTextbox.getAttribute("value");
		return patFN;
	}

	public String get_clm_PatientGender() {
		String patGender = clm_PatientGenderdropdown.getAttribute("value");
		return patGender;
	}

	public String get_clm_PatientDob() {
		String patDob = clm_PatientDobTextbox.getAttribute("value");
		return patDob;
	}

	public String get_clm_PatientSSN() {
		String patSSN = clm_PatientSSNpart1Textbox.getAttribute("value") + "-"
				+ clm_PatientSSNpart2Textbox.getAttribute("value") + "-"
				+ clm_PatientSSNpart3Textbox.getAttribute("value");
		return patSSN;
	}

	public String get_clm_PatMaritalStatus() {
		String clmPatientMarStatus = new Select(clm_PatientMaritalStatusDropdown).getFirstSelectedOption().getText();
		return clmPatientMarStatus;
	}

	public String get_clm_PatientEmploymentStatus() {
		String patEmpstatus = new Select(clm_PatientEmploymentStatusDropdown).getFirstSelectedOption().getText();
		return patEmpstatus;
	}

	public String get_clm_PatientEmail() {
		String patEmail = clm_PatientEmailTextbox.getAttribute("value");
		return patEmail;
	}

	public String get_clm_PatientAddress() {
		String patAdd = clm_PatientAddressTextbox.getAttribute("value");
		return patAdd;
	}

	public String get_clm_PatientCity() {
		String patCity = clm_PatientCityDropdown.getAttribute("value");
		return patCity;
	}

	public String get_clm_PatientState() {
		String patstate = clm_PatientStateDropdown.getAttribute("value");
		return patstate;
	}

	public String get_clm_PatientZipcode() {
		String patZipcode = clm_PatientZipcodeDropdown.getAttribute("value");
		return patZipcode;
	}

	public String get_clm_PatientZipcodeExt() {
		String patZipcodeExt = clm_PatientZipcodeExtTextbox.getAttribute("value");
		return patZipcodeExt;
	}

	public String get_clm_PatientHomephone() {
		String patHP = clm_PatientHomephonePart1Textbox.getAttribute("value") + "-"
				+ clm_PatientHomephonePart2Textbox.getAttribute("value") + "-"
				+ clm_PatientHomephonePart3Textbox.getAttribute("value");
		return patHP;
	}

	public String get_clm_PatientWorkphone() {
		String patWP = clm_PatientWorkphonePart1Textbox.getAttribute("value") + "-"
				+ clm_PatientWorkphonePart2Textbox.getAttribute("value") + "-"
				+ clm_PatientWorkphonePart3Textbox.getAttribute("value");
		return patWP;
	}

	public String get_clm_PatientCellphone() {
		String patCP = clm_PatientCellphonePart1Textbox.getAttribute("value") + "-"
				+ clm_PatientCellphonePart2Textbox.getAttribute("value") + "-"
				+ clm_PatientCellphonePart3Textbox.getAttribute("value");
		return patCP;
	}

	public String get_clm_PatientEligibilityCheckboxValue() {
		String PatCheckEligibilityValue = clm_PatientEligibilityCheckbox.getAttribute("value");
		return PatCheckEligibilityValue;
	}

	public String get_clm_guarantorsList() {
		String guarantorName = new Select(guarantorsListDropdown).getFirstSelectedOption().getText();
		return guarantorName;
	}

	public String get_clm_GurantorLastname() {
		String gurantor_Lastname = gurantor_LastnameTextbox.getAttribute("value");
		return gurantor_Lastname;
	}

	public String get_clm_GurantorFirstname() {
		String gurantor_Firstname = gurantor_FirstnameTextbox.getAttribute("value");
		return gurantor_Firstname;
	}

	public String get_clm_GurantorGender() {
		String gurantor_Gender = gurantor_Genderdropdown.getAttribute("value");
		return gurantor_Gender;
	}

	public String get_clm_GuarantorRelationshiptopatientDropdown() {
		String GuarantorRelationship = new Select(guarantorRelationshiptopatientDropdown).getFirstSelectedOption()
				.getText();
		return GuarantorRelationship;
	}

	public String get_clm_GurantorDob() {
		String gurantor_Dob = gurantor_DobTextbox.getAttribute("value");
		return gurantor_Dob;
	}

	public String get_clm_GurantorAddress() {
		String gurantor_Address = gurantor_AddressTextbox.getAttribute("value");
		return gurantor_Address;
	}

	public String get_clm_GurantorCity() {
		String gurantor_City = gurantor_CityDropdown.getAttribute("value");
		return gurantor_City;
	}

	public String get_clm_GurantorState() {
		String gurantor_State = gurantor_StateDropdown.getAttribute("value");
		return gurantor_State;
	}

	public String get_clm_GurantorZipcode() {
		String gurantor_Zipcode = gurantor_ZipcodeDropdown.getAttribute("value");
		return gurantor_Zipcode;
	}

	public String get_clm_GurantorHomephone() {
		String gurantor_HomephoneTextbox = gurantor_Homephone1Textbox.getAttribute("value")
				+ gurantor_Homephone2Textbox.getAttribute("value");
		return gurantor_HomephoneTextbox;
	}

	public String get_clm_GurantorWorkphone() {
		String gurantor_WorkphoneTextbox = gurantor_Workphone1Textbox.getAttribute("value")
				+ gurantor_Workphone2Textbox.getAttribute("value");
		return gurantor_WorkphoneTextbox;
	}

	public String get_clm_GurantorCellphone() {
		String gurantor_CellphoneTextbox = gurantor_Cellphone1Textbox.getAttribute("value")
				+ gurantor_Cellphone2Textbox.getAttribute("value");
		return gurantor_CellphoneTextbox;
	}

	public String get_clm_GurantorSSN() {
		String gurantor_SSNTextbox = gurantor_SSN1Textbox.getAttribute("value")
				+ gurantor_SSN2Textbox.getAttribute("value");
		return gurantor_SSNTextbox;
	}

	public void set_clm_PatientLastnameTextbox(String clm_PatientLastname) {
		clm_PatientLastnameTextbox.sendKeys(clm_PatientLastname);
	}

	public void set_clm_PatientFirstnameTextbox(String clm_PatientFirstname) {
		clm_PatientFirstnameTextbox.sendKeys(clm_PatientFirstname);
	}

	public void set_clm_PatientGenderdropdown(String clm_PatientGender) {
		new Select(clm_PatientGenderdropdown).selectByVisibleText(clm_PatientGender);
	}

	public void set_clm_PatientDobTextbox(String clm_PatientDob) {
		clm_PatientDobTextbox.sendKeys(clm_PatientDob);
	}

	public void set_clm_PatientEmploymentStatusDropdown(String clm_PatientEmploymentStatus) {
		new Select(clm_PatientEmploymentStatusDropdown).selectByVisibleText(clm_PatientEmploymentStatus);
	}

	public void set_clm_PatientMaritalStatusDropdown(String clm_PatientMaritalStatus) {
		new Select(clm_PatientMaritalStatusDropdown).selectByVisibleText(clm_PatientMaritalStatus);
	}

	public void set_clm_PatientSSNTextbox(String clm_PatientSSNpart) {
		clm_PatientSSNpart1Textbox.sendKeys(clm_PatientSSNpart.substring(0, 2));
		clm_PatientSSNpart2Textbox.sendKeys(clm_PatientSSNpart.substring(3, 5));
		clm_PatientSSNpart3Textbox.sendKeys(clm_PatientSSNpart.substring(6, 9));
	}

	public void set_clm_PatientEmailTextbox(String clm_PatientEmail) {
		clm_PatientEmailTextbox.sendKeys(clm_PatientEmail);
	}

	public void set_clm_PatientAddressTextbox(String clm_PatientAddress) {
		clm_PatientAddressTextbox.sendKeys(clm_PatientAddress);
	}

	public void set_clm_PatientCityDropdown(String clm_PatientCity) {
		new Select(clm_PatientCityDropdown).selectByVisibleText(clm_PatientCity);
	}

	public void set_clm_PatientStateDropdown(String clm_PatientState) {
		new Select(clm_PatientStateDropdown).selectByVisibleText(clm_PatientState);
	}

	public void set_clm_PatientZipcodeDropdown(String clm_PatientZipcode) {
		new Select(clm_PatientZipcodeDropdown).selectByVisibleText(clm_PatientZipcode);
	}

	public void set_clm_PatientZipcodeExtTextbox(String clm_PatientZipcodeExt) {
		clm_PatientZipcodeExtTextbox.sendKeys(clm_PatientZipcodeExt);
	}

	public void set_clm_PatientHomephonePartTextbox(String clm_PatientHomephone) {
		clm_PatientHomephonePart1Textbox.sendKeys(clm_PatientHomephone.substring(0, 2));
		clm_PatientHomephonePart2Textbox.sendKeys(clm_PatientHomephone.substring(3, 5));
		clm_PatientHomephonePart3Textbox.sendKeys(clm_PatientHomephone.substring(6, 9));
	}

	public void set_clm_PatientWorkphonePartTextbox(String clm_PatientWorkphonePart) {
		clm_PatientWorkphonePart1Textbox.sendKeys(clm_PatientWorkphonePart.substring(0, 2));
		clm_PatientWorkphonePart2Textbox.sendKeys(clm_PatientWorkphonePart.substring(3, 5));
		clm_PatientWorkphonePart3Textbox.sendKeys(clm_PatientWorkphonePart.substring(6, 9));
	}

	public void set_clm_PatientCellphonePartTextbox(String clm_PatientCellphone) {
		clm_PatientCellphonePart1Textbox.sendKeys(clm_PatientCellphone.substring(0, 2));
		clm_PatientCellphonePart2Textbox.sendKeys(clm_PatientCellphone.substring(3, 5));
		clm_PatientCellphonePart3Textbox.sendKeys(clm_PatientCellphone.substring(6, 9));
	}

	public void set_clm_Guarantor(String guarantorName) {
		guarantorsListDropdown.click();
		Select pps = new Select(guarantorsListDropdown);
		pps.selectByVisibleText(guarantorName);
	}

	public void set_clm_GurantorLastnameTextbox(String gurantor_Lastname) {
		gurantor_LastnameTextbox.sendKeys(gurantor_Lastname);
	}

	public void set_clm_GurantorFirstnameTextbox(String gurantor_Firstname) {
		gurantor_FirstnameTextbox.sendKeys(gurantor_Firstname);
	}

	public void set_clm_GurantorGenderdropdown(String gurantor_Gender) {
		new Select(gurantor_Genderdropdown).selectByVisibleText(gurantor_Gender);
	}

	public void set_clm_GurantorDobTextbox(String gurantor_Dob) {
		gurantor_DobTextbox.sendKeys(gurantor_Dob);
	}

	public void set_clm_GurantorAddressTextbox(String gurantor_Address) {
		gurantor_AddressTextbox.sendKeys(gurantor_Address);
	}

	public void set_clm_GurantorCityDropdown(String gurantor_City) {
		new Select(gurantor_CityDropdown).selectByVisibleText(gurantor_City);
	}

	public void set_clm_GurantorStateDropdown(String gurantor_State) {
		new Select(gurantor_StateDropdown).selectByVisibleText(gurantor_State);
	}

	public void set_clm_GurantorZipcodeDropdown(String gurantor_Zipcode) {
		new Select(gurantor_ZipcodeDropdown).selectByVisibleText(gurantor_Zipcode);
	}

	public void set_clm_GurantorHomephoneTextbox(String gurantor_Homephone) {
		gurantor_Homephone1Textbox.sendKeys(gurantor_Homephone.substring(0, 2));
		gurantor_Homephone1Textbox.sendKeys(gurantor_Homephone.substring(3, 5));
		gurantor_Homephone1Textbox.sendKeys(gurantor_Homephone.substring(6, 9));

	}

	public void set_clm_GurantorWorkphoneTextbox(String gurantor_Workphone) {
		gurantor_Workphone1Textbox.sendKeys(gurantor_Workphone.substring(0, 2));
		gurantor_Workphone2Textbox.sendKeys(gurantor_Workphone.substring(3, 5));
		gurantor_Workphone3Textbox.sendKeys(gurantor_Workphone.substring(6, 9));
	}

	public void set_clm_GurantorCellphoneTextbox(String gurantor_Cellphone) {
		gurantor_Cellphone1Textbox.sendKeys(gurantor_Cellphone.substring(0, 2));
		gurantor_Cellphone2Textbox.sendKeys(gurantor_Cellphone.substring(3, 5));
		gurantor_Cellphone3Textbox.sendKeys(gurantor_Cellphone.substring(6, 9));
	}

	public void set_clm_GurantorSSNTextbox(String gurantor_SSN) {
		gurantor_SSN1Textbox.sendKeys(gurantor_SSN.substring(0, 2));
		gurantor_SSN2Textbox.sendKeys(gurantor_SSN.substring(3, 5));
		gurantor_SSN3Textbox.sendKeys(gurantor_SSN.substring(6, 9));
	}

	public void set_clm_GuarantorRelationshiptopatientDropdown(String guarantorRelationshiptopatient) {
		new Select(guarantorRelationshiptopatientDropdown).selectByVisibleText(guarantorRelationshiptopatient);
	}

}
