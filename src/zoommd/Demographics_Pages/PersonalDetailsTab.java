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

import zoommd.CommonLibrary.SupertestScript;

public class PersonalDetailsTab {

	public PersonalDetailsTab() {
			
			PageFactory.initElements(SupertestScript.driver, this);
		}
			@FindBy(xpath = "/html/body/div[1]/div/div/div/div/div/div/div/div/div[1]/div/div/div/div[1]/div/div/table/tbody/tr/td[3]/div/div/div/div/div/div/table/tbody/tr/td[5]/div/div/div/img")
			private WebElement createNewPatientMenuIcon;
			
			@FindBy(xpath = "//span[.='Personal Details']")
			private WebElement personalDetailsTab;
	
			@FindBy(name = "lastName")
			private WebElement dem_PatientLastnameTextbox;
			
			@FindBy(name = "firstName")
			private WebElement dem_PatientFirstnameTextbox;
			
			@FindBy(name = "dateDob")
			private WebElement dem_PatientDobTextbox;
			
			@FindBy(xpath = "//div[2]/div/div/img")
			private  WebElement dem_PatientPracticePhysicianCombobox;
			
			@FindBy(xpath = "/html/body/div[1]/div/div/div/div/div/div/div/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/div[2]/div/div/form/div/div[2]/div/div[1]/div/div/div/div/div/fieldset[1]/div/div/div/div[2]/div/div/div[2]/div[1]/div/input[2]")
			private WebElement dem_PatientGenderdropdown;
			
			@FindBy(xpath = "//fieldset/div/div/div/div/div/div/table/tbody/tr/td/div/img")
			private WebElement dem_PatientPrefixCombobox;
			
			@FindBy(xpath = "//tbody/tr/td[2]/div/img")
			private WebElement dem_PatientSuffixCombobox;
		 
			@FindBy(name = "ExternalAcountNumber")
			private WebElement dem_PatientExternalAccountNumberTextbox;
			
			@FindBy(name = "PatientAcountNumber")
			private WebElement dem_PatientAccountNumberTextbox;
			
			@FindBy(xpath = "//div[3]/div/div/div/div/input")
			private WebElement dem_PatientBirthTimeTextbox;
			
			@FindBy(xpath = "//div[3]/div/div/img")
			private WebElement dem_PatientSiteCombobox;
			
			@FindBy(name = "middleName")
			private WebElement dem_PatientMiddlenameTextbox;
			
			@FindBy(name = "motherMaidenName")
			private WebElement dem_PatientMothersMaidenNameTextbox;
			
			@FindBy(name = "previousFirstName")
			private WebElement dem_PatientPreviousNameTextbox;
			
			@FindBy(name = "previousStartDt")
			private WebElement dem_PatientPreviousNameStartDateTextbox;
			
			@FindBy(name = "previousEndDt")
			private WebElement dem_PatientPreviousNameEndDateTextbox;
			
			@FindBy(name = "multipleBirthOrder")
			private WebElement dem_PatientBirthOrderCombobox;
			
			@FindBy(name = "//label[.='Yes']")
			private WebElement dem_PatientMultipleBirthIndicatorsRadiobutton;
			
			@FindBy(xpath = "//label[.='Yes']")
			private WebElement dem_PatientMultipleBirthIndicatorsRadioButtonYes;
			
			@FindBy(xpath = "//label[.='No']")
			private WebElement dem_PatientMultipleBirthIndicatorsRadioButtonNo;
			
			@FindBy(xpath = "//td[2]/div/div/div/img")
			private WebElement dem_PatientPronounCombobox;		
					
			@FindBy(xpath = "//td[4]/input")
			private WebElement dem_PatientPronounDescriptionTextbox;
			
			@FindBy(name = "dc")
			private WebElement dem_PatientDocumentUploadIcon;
			
			@FindBy(name = "nickName")
			private WebElement dem_PatientNicknameTextnox;
			
			@FindBy(name = "ssn")
			private WebElement dem_PatientSSNTextbox;
			
			@FindBy(xpath = "//fieldset[2]/div/div/div/div[3]/div/div/div/div/div/img")
			private WebElement dem_PatientReligionCombobox;
			
			@FindBy(xpath = "//fieldset[2]/div/div/div/div/div/div/div[2]/div/div/img")
			private WebElement dem_PatientOccupationCategoryCombobox;
			
     		@FindBy(xpath = "//fieldset[2]/div/div/div/div[2]/div/div/div[2]/div/div/img")
			private WebElement dem_PatientEmploymentStatusCombobox;
			
			@FindBy(xpath = "//div[3]/div/div/div[2]/div/div/img")
			private WebElement dem_PatientMaritalStatusCombobox;			
			
			@FindBy(xpath = "//div[2]/div/div/div[3]/div/div/img")
			private WebElement dem_PatientPreferredLanguageCombobox;
			
			@FindBy(xpath = "//div[4]/div/div/img")
			private WebElement dem_PatientEthnicityCombobox;
			
			@FindBy(xpath = "//fieldset[2]/div/div/div/div[2]/div/div/div[6]/div/div/img")
			private WebElement dem_PatientRaceCombobox;
			
			@FindBy(xpath = "//span[.=' Declined to specify Language']")
			private WebElement dem_PatientDeclinedtospecifyLanguageCheckbox;
			
			@FindBy(xpath = "//span[.=' Declined to specify Race']")
			private WebElement dem_PatientDeclinedtospecifyRaceCheckbox;
			
			@FindBy(xpath = "//span[.=' Declined to specify Ethnicity']")
			private WebElement dem_PatientDeclinedtospecifyEthnicityCheckbox;
			
			@FindBy(xpath = "//fieldset[2]/div/div/div/div/div/div/div[6]/div/div/img")
			private WebElement dem_PatientSexualOrientationCombobox;
			
			@FindBy(xpath = "//div[8]/div/input")
			private WebElement dem_PatientSexualOrientationDescriptionTextbox;			
			
			@FindBy(xpath = "//div[7]/div/div/table/tbody/tr/td[2]/div/div/div/div/div/div/table/tbody/tr/td[2]/div/div/div/img")
			private WebElement dem_PatientGenderIdentityCombobox;
			
			@FindBy(xpath = "//td[4]/input")
			private WebElement dem_PatientGenderIdentityComboboxDescription;
			
			@FindBy(xpath = "//fieldset[3]/div/div/div/div/div/div/div/div/div/div/div/div/img")
			private WebElement dem_PatientAddressTypeCombobox;
			
			@FindBy(name = "address1")
			private WebElement dem_PatientAddress1Textbox;
			
			@FindBy(name = "address2")
			private WebElement dem_PatientAddress2Textbox;
			
			@FindBy(xpath = "//div/div/div/div/div[3]/div/div/div[2]/div/div/img")
			private WebElement dem_PatientCountryCombobox;
			
			@FindBy(xpath = "//div/div/div/div/div/div/div/div[2]/div/div/img")
			private WebElement dem_PatientStateCombobox;
			
			@FindBy(xpath = "//div/div/div/div/div[2]/div/div/div[2]/div/div/img")
			private WebElement dem_PatientCityCombobox;

			@FindBy(xpath = "//div/div/div/div/div[2]/div/div/div[3]/div/div/img")
			private WebElement dem_PatientZipcodeCombobox;

			@FindBy(xpath = "//div/div/div/div/div[2]/div/div/div[4]/div/input")
			private WebElement dem_PatientZipcodeExtTextbox;

			@FindBy(xpath = "//label[.=' Address Update Not Allowed From Eligibility']")
			private WebElement dem_PatientAddressUpdateNotAllowedFromEligibilityCheckbox;

			@FindBy(xpath = "//div/div/div/div/div[3]/div/div/div[3]/div/div/img")
			private WebElement dem_PatientOtherCountryTextbox;
			
			@FindBy(name = "otherState")
			private WebElement dem_PatientOtherStateTextbox;
			
			@FindBy(xpath = "//div/div/div/div/div/div/div/div[4]/div/div/img")
			private WebElement dem_PatientOtherCountryCodeTextbox;		
			
			@FindBy(name = "Insbadaddress")
			private WebElement dem_InsuranceBadAddressCombobox;
		
			@FindBy(name = "homePhone")
			private WebElement dem_PatientHomephoneTextbox;
			
			@FindBy(name = "workPhone")
			private WebElement dem_PatientWorkphoneTextbox;
			
			@FindBy(name = "cellPhone")
			private WebElement dem_PatientCellphoneTextbox;
			
			@FindBy(name = "otherPhone")
			private WebElement dem_PatientOtherphoneTextbox;
			
			@FindBy(name = "fax")
			private WebElement dem_PatientFaxTextbox;
			
			@FindBy(name = "pager")
			private WebElement dem_PatientPagerTextbox;
			
			@FindBy(name = "email")
			private WebElement dem_PatientEmailTextbox;
			
			@FindBy(name = "priCarePhy")
			private WebElement dem_PatientPrimaryCarePhysicianAutosearchbox;
			
			@FindBy(xpath = "//img[@ src='zmdrs/images/16X16/Add1.png")
			private WebElement dem_PatientPrimaryCarePhysicianAddicon;
			
			@FindBy(name = "refPhysician")
			private WebElement dem_PatientRefferingCarePhysicianAutosearchbox;
			
			@FindBy(xpath = "//img[@ src='zmdrs/images/16X16/Add1.png")
			private WebElement dem_PatientRefferingCarePhysicianAddicon;
		
			@FindBy(xpath ="//div[3]/div/div/div/div/div/div/table/tbody/tr/td[3]/table/tbody/tr/td[2]/em/button")
			private WebElement dem_FavoritePharmacySearchIcon;
			
			@FindBy(xpath = "//fieldset[5]/div/div/div/div/div/div/div[2]/div/div/img")
			private WebElement dem_PatienSignatureOnFileCombobox;
			
			@FindBy(name = "chiefComplaint")
			private WebElement dem_PatientChiefComplaintTextbox;
			
			@FindBy(name = "signatureDate")
			private WebElement dem_PatientSignatureDateTextbox;
			
			@FindBy(xpath = "//label[.='Mailing Address']")
			private WebElement dem_PatientCommnicationPreMaillingAddressCheckbox;
			
			@FindBy(xpath = "//label[.='Email']")
			private WebElement dem_PatientCommnicationPrePhoneCheckbox;
			
			@FindBy(xpath = "//label[.='Phone']")
			private WebElement dem_PatientCommnicationPreEmailCheckbox;
			
			@FindBy(xpath = "//fieldset[6]/div/div/div/div/div/div/div/div/div/img")
			private WebElement dem_IspatientBillableCombobox;
			
			@FindBy(xpath = "//fieldset[6]/div/div/div/div[2]/div/div/div/div/div/img")
			private WebElement dem_PatientExemptFromReportCombobox;
			
			@FindBy(xpath = "//fieldset[6]/div/div/div/div[3]/div/div/div/div/div/img")
			private WebElement dem_PatientDeathIndicatorCombobox;
			
			@FindBy(name = "dateOfDeath")
			private WebElement dem_PatientDateofDeathTextbox;
			
			@FindBy(xpath = "//button[text()='Attach a file']")
			private WebElement dem_AttachDoumentIcon;
			
			@FindBy(xpath = "input[name='file0']")
			private WebElement dem_AddDoumentIcon;
			
			@FindBy(xpath = "//img[@alt='AddImage']")
			private WebElement dem_DeleteDoumentIcon;
	
			@FindBy(xpath = "//button[text()='Save']")
			private WebElement dem_PatientSaveButton;
			
			@FindBy(xpath = "//button[text()='Cancel']")
			private WebElement dem_PatientCancelButton;
			
			@FindBy(xpath = "/html/body/div[38]/div[2]/div[1]/div/div/div/table/tbody/tr[2]/td[2]/div/b/font")
			private WebElement dem_createPatientSucessMessage;
			
			@FindBy(xpath = "/html/body/div[78]/div[2]/div[1]/div/div/div/table/tbody/tr[2]/td[2]/div/b/font")
			private WebElement dem_createPatientFailMessage;
			
			@FindBy(xpath = "//span[.='Patient Exists with same Last Name,First Name And Dob .Do u want to continue ']")
			private WebElement dem_duplicatePatientConfirmation;
			
			@FindBy(xpath = "//button[text()='Yes']")
			private WebElement dem_duplicatePatientConfirmationYes;
			
			@FindBy(xpath = "//button[text()='No']")
			private WebElement dem_duplicatePatientConfirmationNo;
			
			@FindBy(xpath = "//span[.='Do you want to cancel the changes ?']")
			private WebElement dem_CancelChangesConfirmation;
			
			@FindBy(xpath = "//button[text()='Yes']")
			private WebElement dem_CancelChangesConfirmationYes;
			
			@FindBy(xpath = "//button[text()='No']")
			private WebElement dem_CancelChangesConfirmationNo;
			
			public void clickonCreateNewPatientMenuIcon() {
				Wait<WebDriver> wait = new WebDriverWait(SupertestScript.driver, Duration.ofSeconds(30));
				    wait.until(ExpectedConditions.visibilityOf(createNewPatientMenuIcon));
					createNewPatientMenuIcon.click();
				}
			
			public void clickOnPersonalDetailsTab() {
				personalDetailsTab.click();
			}
			public void enterPatientLastname(String PatientLastname) {
				dem_PatientLastnameTextbox.sendKeys(PatientLastname);
			}
			public void enterPatientFirstname(String PatientFirstname) {
				dem_PatientFirstnameTextbox.sendKeys(PatientFirstname);
			}
			
			public void enterPatientDob(String PatientDob) {
				dem_PatientDobTextbox.sendKeys(PatientDob);
			}
			
			public void selectPatientPracticePhysician(String PatientPracticePhysician) throws InterruptedException {
				Thread.sleep(1000);
				dem_PatientPracticePhysicianCombobox.click();
				String practicePhysician = PatientPracticePhysician;
				SupertestScript.driver.findElement(By.xpath("//div[.='" + practicePhysician + "']")).click();
			}
			
			public void selectPatientGender(String patientGender) {
				dem_PatientGenderdropdown.click();
				String patGender = patientGender;
				SupertestScript.driver.findElement(By.xpath("//div[.='" + patGender + "']")).click();
			}
			
			public void selectPatientPrefix(String PatientPrefix) {
				String Prefix = PatientPrefix;
				dem_PatientPrefixCombobox.click();
				SupertestScript.driver.findElement(By.xpath("//div[.='" + Prefix + "']")).click();
			}

			public void selectPatientfromSuffix(String PatientSuffix) {
				String Suffix = PatientSuffix;
				dem_PatientSuffixCombobox.click();
				SupertestScript.driver.findElement(By.xpath("//div[.='" + Suffix + "']")).click();
			}
			
			public void enterPatientExternalAccountNumber(String PatientExternalAccountNumber) {
				dem_PatientExternalAccountNumberTextbox.sendKeys(PatientExternalAccountNumber);
			}

			public void enterPatientAccountNumber(String PatientAccountNumber) {
				dem_PatientAccountNumberTextbox.sendKeys(PatientAccountNumber);
			}

			public void enterPatientMiddlename(String PatientMiddlename) {
				dem_PatientMiddlenameTextbox.sendKeys(PatientMiddlename);
			}
			
			public void enterPatientBirthTime(String PatientBirthTime) {
				dem_PatientBirthTimeTextbox.sendKeys(PatientBirthTime);
			}
			
			public void selectSite(String Site) {
				dem_PatientSiteCombobox.click();
			}
			
			public void enterPatientMiddleName(String MiddleName) {
				dem_PatientMiddlenameTextbox.sendKeys(MiddleName);
			}
			
			public void enterPatientMothersMaidenName(String patientMotherMaidenName) {
				dem_PatientMothersMaidenNameTextbox.sendKeys(patientMotherMaidenName);
			}
			
			public void enterPatientPreviousName(String PatientPreviousName) {
				dem_PatientPreviousNameTextbox.sendKeys(PatientPreviousName);
			}

			public void enterPatientPreviousNameStartDate(String PatientPreviousNameStartDate) {
				dem_PatientPreviousNameStartDateTextbox.sendKeys(PatientPreviousNameStartDate);
			}

			public void enterPatientPreviousNameEndDate(String PatientPreviousNameEndDate) {
				dem_PatientPreviousNameEndDateTextbox.sendKeys(PatientPreviousNameEndDate);
			}

			public void selectPatientBirthOrder(String PatientBrithOrder) {
				dem_PatientBirthOrderCombobox.sendKeys(PatientBrithOrder);
			}

			public void selectPatientBirthIndicatorRadiobutton(String PatientBirthIndicator) {
				dem_PatientMultipleBirthIndicatorsRadiobutton.sendKeys(PatientBirthIndicator);
			}
			
			public void selectPatientPronoun(String PatientPronoun) {
				dem_PatientPronounCombobox.sendKeys(PatientPronoun);
			}
			
			public void enterPronounDescription(String PatientPronounDescription) {
				dem_PatientPronounDescriptionTextbox.sendKeys(PatientPronounDescription);
			}
			
			public void enterPatientNickname(String PatientNickname) {
				dem_PatientNicknameTextnox.sendKeys(PatientNickname);
			}

			public void enterPatientSSN(String PatientSSN) {
				dem_PatientSSNTextbox.sendKeys(PatientSSN);
			}
			
			public void selectPatientReligion(String PatientReligion) {
				dem_PatientReligionCombobox.sendKeys(PatientReligion);
			}

			public void selectPatientOccupationCategory(String PatientOccupationCategory) {
				dem_PatientOccupationCategoryCombobox.sendKeys(PatientOccupationCategory);
			}

			public void selectPatientEmploymentStatus(String PatientEmploymentStatus) {
				dem_PatientEmploymentStatusCombobox.sendKeys(PatientEmploymentStatus);
			}

			public void selectPatientMaritalStatus(String PatientMaritalStatus) {
				dem_PatientMaritalStatusCombobox.sendKeys(PatientMaritalStatus);
			}
			
			public void selectPatientPreferredLanguage(String PatientPreferredLanguage) {
				dem_PatientPreferredLanguageCombobox.sendKeys(PatientPreferredLanguage);
			}
			
			public void selectPatientEthnicity(String PatientEthnicity) {
				dem_PatientEthnicityCombobox.sendKeys(PatientEthnicity);
			}
			
			public void selectPatientRace(String PatientRace) {
				dem_PatientRaceCombobox.sendKeys(PatientRace);
			}

			public void checkPatientDeclinedtospecifyLanguage() {
				if(!dem_PatientDeclinedtospecifyLanguageCheckbox.isSelected()){
					dem_PatientDeclinedtospecifyLanguageCheckbox.click();
				}
			}
			
			public void checkPatientDeclinedtospecifyEthnicity() {
				if(!dem_PatientDeclinedtospecifyEthnicityCheckbox.isSelected()) {
					dem_PatientDeclinedtospecifyEthnicityCheckbox.click();
				}
			}
			
			public void checkPatientDeclinedtospecifyRace() {
				if(!dem_PatientDeclinedtospecifyRaceCheckbox.isSelected()) {
				dem_PatientDeclinedtospecifyRaceCheckbox.click();
				}
			}
			
			public void selectPatientSexualOrientation(String PatientSexualOrientation) {
				dem_PatientSexualOrientationCombobox.sendKeys(PatientSexualOrientation);
			}

			public void enterPatientSexualOrientationDescription(
					String PatientSexualOrientationDescription) {
				dem_PatientSexualOrientationDescriptionTextbox.sendKeys(PatientSexualOrientationDescription);
			}

			public void selectPatientGenderIdentity(String PatientGenderIdentity) {
				dem_PatientGenderIdentityCombobox.sendKeys(PatientGenderIdentity);
			}

			public void selectPatientGenderIdentityDescription(String PatientGenderIdentityDescription) {
				dem_PatientGenderIdentityComboboxDescription.sendKeys(PatientGenderIdentityDescription);
			}
			
			public void selectPatientAddressType(String PatientAddressType) {
				dem_PatientAddressTypeCombobox.sendKeys(PatientAddressType);
			}

			public void enterPatientAddress1(String PatientAddress1) {
				dem_PatientAddress1Textbox.sendKeys(PatientAddress1);
			}

			public void enterPatientAddress2(String PatientAddress2) {
				dem_PatientAddress2Textbox.sendKeys(PatientAddress2);
			}
			
			public void selectPatientCountry(String PatientCountry) {
				dem_PatientCountryCombobox.sendKeys(PatientCountry);
			}
			
			public void selectPatientState(String PatientState) {
				dem_PatientStateCombobox.sendKeys(PatientState);
			}

			public void enterPatientCity(String PatientCity) {
				dem_PatientCityCombobox.sendKeys(PatientCity);
			}
			
			public void enterPatientZipcode(String PatientZipcode) {
				dem_PatientZipcodeCombobox.sendKeys(PatientZipcode);
			}
			
			public void enterPatientZipcodeExt(String PatientZipcodeExt) {
				dem_PatientZipcodeExtTextbox.sendKeys(PatientZipcodeExt);
			}
			
			public void checkPatientAddressUpdateNotAllowedFromEligibilitychekbox(
					String PatientAddressUpdateNotAllowedFromEligibility) {
				dem_PatientAddressUpdateNotAllowedFromEligibilityCheckbox.click();
			}

			public void enterPatientOtherCountry(String PatientOtherCountry) {
				dem_PatientOtherCountryTextbox.sendKeys(PatientOtherCountry);
			}

			public void enterPatientOtherState(String PatientOtherState) {
				dem_PatientOtherStateTextbox.sendKeys(PatientOtherState);
			}

			public void enterPatientOtherCountryCode(String PatientOtherCountryCode) {
				dem_PatientOtherCountryCodeTextbox.sendKeys(PatientOtherCountryCode);
			}
	
			public void selectInsuranceBadAddress(String PatientOtherCountryCode) {
				dem_InsuranceBadAddressCombobox.sendKeys(PatientOtherCountryCode);
			}

			public void enterPatientHomephone(String PatientHomephone) {
				dem_PatientHomephoneTextbox.sendKeys(PatientHomephone);
			}

			public void enterPatientWorkphone(String PatientWorkphone) {
				dem_PatientWorkphoneTextbox.sendKeys(PatientWorkphone);
			}

			public void enterPatientCellphone(String PatientCellphone) {
				dem_PatientCellphoneTextbox.sendKeys(PatientCellphone);
			}

			public void enterPatientOtherphone(String PatientOtherphone) {
				dem_PatientOtherphoneTextbox.sendKeys(PatientOtherphone);
			}

			public void enterPatientFax(String PatientFax) {
				dem_PatientFaxTextbox.sendKeys(PatientFax);
			}

			public void enterPatientPager(String PatientPager) {
				dem_PatientPagerTextbox.sendKeys(PatientPager);
			}

			public void enterPatientEmail(String PatientEmail) {
				dem_PatientEmailTextbox.sendKeys(PatientEmail);
			}
			
			public void searchPrimaryCarePhysician() {
				dem_PatientPrimaryCarePhysicianAutosearchbox.click();
			}

 		   public void clickonPatientPrimaryCarePhysicianAddicon() {
				dem_PatientPrimaryCarePhysicianAddicon.click();
			}
			
			public void searchRefferingPhysician() {
				dem_PatientRefferingCarePhysicianAutosearchbox.click();
			}

			public void clickonPatientPrimaryCarePhysicianAddicon(String PatientPrimaryCarePhysicianAddicon) {
				dem_PatientPrimaryCarePhysicianAddicon.click();
			}
			
			public void searchFavoritePharmacy() {
				dem_FavoritePharmacySearchIcon.click();
			}

			public void selectPatienSignatureOnFile(String PatienSignatureOnFile) {
				dem_PatienSignatureOnFileCombobox.sendKeys(PatienSignatureOnFile);
			}

			public void enterPatientChiefComplaint(String PatientChiefComplaint) {
				dem_PatientChiefComplaintTextbox.sendKeys(PatientChiefComplaint);
			}

			public void enterPatientSignatureDate(String PatientSignatureDate) {
				dem_PatientSignatureDateTextbox.sendKeys(PatientSignatureDate);
			}

			public void checkPatientCommnicationPreMaillingAddress(
					String PatientCommnicationPreMaillingAddress) {
				dem_PatientCommnicationPreMaillingAddressCheckbox.click();
			}

			public void checkPatientCommnicationPrePhone(String PatientCommnicationPrePhone) {
				dem_PatientCommnicationPrePhoneCheckbox.click();
			}
			
			public void checkPatientCommnicationPreEMail(String PatientCommnicationPreMail) {
				dem_PatientCommnicationPreEmailCheckbox.click();
			}

			public void selectIspatientBillable(String IspatientBillable) {
				dem_IspatientBillableCombobox.sendKeys(IspatientBillable);
			}

			public void selectPatientExemptFromReport(String PatientExemptFromReport) {
				dem_PatientExemptFromReportCombobox.sendKeys(PatientExemptFromReport);
			}

			public void selectPatientDeathIndicator(String PatientDeathIndicator) {
				dem_PatientDeathIndicatorCombobox.sendKeys(PatientDeathIndicator);
			}

			public void enterPatientDateofDeath(String PatientDateofDeath) {
				dem_PatientDateofDeathTextbox.sendKeys(PatientDateofDeath);
			}

			public void uploadAttachment(String PatientDateofDeath) {
				dem_PatientDateofDeathTextbox.sendKeys(PatientDateofDeath);
			}

			public void deleteAttachment(String PatientDateofDeath) {
				dem_PatientDateofDeathTextbox.sendKeys(PatientDateofDeath);
			}
			
			public void clickonPatientSaveButton(){
				dem_PatientSaveButton.click();
			}
			
			public void clickonPatientCancelButton(){
				dem_PatientCancelButton.click();
			}

			public String getCreatePatientSucessMessage() {
			String message = dem_createPatientSucessMessage.getText();
				return message;
			}
			
			public String getDuplicatePatientConfimationMessage() {
				String alertmessage = dem_duplicatePatientConfirmation.getText();
				return alertmessage;
			}
			public void clickonMultipleBirthIndicatorsRadioButton(String multiBirthIndicator) {
				if(multiBirthIndicator=="Yes" || dem_PatientMultipleBirthIndicatorsRadioButtonNo.isSelected()) {
					dem_PatientMultipleBirthIndicatorsRadioButtonYes.click();
			}	
				if(multiBirthIndicator=="No" || dem_PatientMultipleBirthIndicatorsRadioButtonYes.isSelected())
					dem_PatientMultipleBirthIndicatorsRadioButtonNo.click();
			}

}