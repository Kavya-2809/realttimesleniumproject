package zoommd.Charting.TestScripts;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.testng.annotations.Test;
import zoommd.CommonLibrary.ExcelLibrary;
import zoommd.CommonLibrary.SupertestScript;
import zoommd.Demographics_Pages.PersonalDetailsTab;

public class AddNewPatient_TestScript001 extends SupertestScript {

	@Test
	public void createPatientwithPersonalDetails_001() throws FileNotFoundException, IOException {
			ExcelLibrary.sheetName = "sheet1";
			ExcelLibrary.file = new File(
					"C:\\Users\\Kavya\\eclipse-workspace\\ZoomMDAutomation\\src\\res\\createpatientestdata.xls");
			for (int i = 1; i <= ExcelLibrary.numberofRows(); i++) {
				try {
					System.out.println("Total number of patients = " + ExcelLibrary.numberofRows());
					System.out.println("Patient number = " + i);
	            PersonalDetailsTab pmd = new PersonalDetailsTab();
			    pmd.clickonCreateNewPatientMenuIcon();
				pmd.enterPatientLastname(ExcelLibrary.readStringData(i, 1));
				pmd.enterPatientFirstname(ExcelLibrary.readStringData(i, 2));
				pmd.enterPatientDob(ExcelLibrary.readStringData(i, 3));
				pmd.selectPatientPracticePhysician(ExcelLibrary.readStringData(i, 4));
				pmd.selectPatientGender(ExcelLibrary.readStringData(i, 5));
				pmd.selectPatientPrefix(ExcelLibrary.readStringData(i, 6));
				pmd.selectPatientfromSuffix(ExcelLibrary.readStringData(i, 7));
				pmd.enterPatientExternalAccountNumber(ExcelLibrary.readStringData(i, 8));
				//pmd.enterPatientAccountNumber(ExcelLibrary.readStringData(i, 9));
				pmd.enterPatientBirthTime(ExcelLibrary.readStringData(i, 10));
				pmd.enterPatientMiddlename(ExcelLibrary.readStringData(i, 11));
				pmd.enterPatientMothersMaidenName(ExcelLibrary.readStringData(i, 12));
				pmd.enterPatientPreviousName(ExcelLibrary.readStringData(i, 13));
				pmd.enterPatientPreviousNameStartDate(ExcelLibrary.readStringData(i, 14));
				pmd.enterPatientPreviousNameEndDate(ExcelLibrary.readStringData(i, 15));
				pmd.selectSite(ExcelLibrary.readStringData(i, 16));
				//pmd.selectPatientBirthIndicatorRadiobutton(ExcelLibrary.readStringData(i, 17));
				pmd.selectPatientBirthOrder(ExcelLibrary.readStringData(i, 18));
				pmd.selectPatientPronoun(ExcelLibrary.readStringData(i, 19));
				pmd.enterPronounDescription(ExcelLibrary.readStringData(i, 20));
				pmd.enterPatientNickname(ExcelLibrary.readStringData(i, 22));;
				pmd.enterPatientSSN(ExcelLibrary.readStringData(i, 23));
				pmd.selectPatientReligion(ExcelLibrary.readStringData(i, 24));
				pmd.selectPatientOccupationCategory(ExcelLibrary.readStringData(i, 25));
				pmd.selectPatientEmploymentStatus(ExcelLibrary.readStringData(i, 26));;
				pmd.selectPatientMaritalStatus(ExcelLibrary.readStringData(i, 27));
				pmd.selectPatientPreferredLanguage(ExcelLibrary.readStringData(i, 28));
				pmd.selectPatientEthnicity(ExcelLibrary.readStringData(i, 29));
				pmd.selectPatientRace(ExcelLibrary.readStringData(i, 30));
				pmd.checkPatientDeclinedtospecifyLanguage();
				pmd.checkPatientDeclinedtospecifyEthnicity();
				pmd.checkPatientDeclinedtospecifyRace();
				pmd.selectPatientSexualOrientation(ExcelLibrary.readStringData(i, 34));;
				pmd.enterPatientSexualOrientationDescription(ExcelLibrary.readStringData(i, 35));
				pmd.selectPatientGenderIdentity(ExcelLibrary.readStringData(i, 36));
				pmd.selectPatientGenderIdentityDescription(ExcelLibrary.readStringData(i, 37));;
				pmd.selectPatientAddressType(ExcelLibrary.readStringData(i, 38));
				pmd.enterPatientAddress1(ExcelLibrary.readStringData(i, 39));
				pmd.enterPatientAddress2(ExcelLibrary.readStringData(i, 40));
				pmd.selectPatientCountry(ExcelLibrary.readStringData(i, 41));
				pmd.selectPatientState(ExcelLibrary.readStringData(i, 42));
				pmd.enterPatientCity(ExcelLibrary.readStringData(i, 43));
				pmd.enterPatientZipcode(ExcelLibrary.readStringData(i, 44));
				pmd.enterPatientZipcodeExt(ExcelLibrary.readStringData(i, 45));
				pmd.checkPatientAddressUpdateNotAllowedFromEligibilitychekbox(ExcelLibrary.readStringData(i, 46));
				pmd.enterPatientOtherCountry(ExcelLibrary.readStringData(i, 47));
				pmd.enterPatientOtherState(ExcelLibrary.readStringData(i, 48));
				pmd.enterPatientOtherCountryCode(ExcelLibrary.readStringData(i, 49));
			    pmd.selectInsuranceBadAddress(ExcelLibrary.readStringData(i, 50));
				pmd.enterPatientHomephone(ExcelLibrary.readStringData(i, 51));
				pmd.enterPatientWorkphone(ExcelLibrary.readStringData(i, 52));
				pmd.enterPatientCellphone(ExcelLibrary.readStringData(i, 53));
				pmd.enterPatientOtherphone(ExcelLibrary.readStringData(i, 54));
				pmd.enterPatientFax(ExcelLibrary.readStringData(i, 55));
				pmd.enterPatientPager(ExcelLibrary.readStringData(i, 56));
				pmd.enterPatientEmail(ExcelLibrary.readStringData(i, 57));
				pmd.searchPrimaryCarePhysician();
				pmd.clickonPatientPrimaryCarePhysicianAddicon();
				pmd.searchRefferingPhysician();
				pmd.clickonPatientPrimaryCarePhysicianAddicon();
				pmd.searchFavoritePharmacy();
				pmd.selectPatienSignatureOnFile(ExcelLibrary.readStringData(i, 63));
				pmd.enterPatientChiefComplaint(ExcelLibrary.readStringData(i, 64));
				pmd.enterPatientSignatureDate(ExcelLibrary.readStringData(i, 65));
				pmd.checkPatientCommnicationPreMaillingAddress(ExcelLibrary.readStringData(i, 66));
				pmd.checkPatientCommnicationPrePhone(ExcelLibrary.readStringData(i, 67));
				pmd.checkPatientCommnicationPreEMail(ExcelLibrary.readStringData(i, 68));
	            pmd.selectIspatientBillable(ExcelLibrary.readStringData(i, 69));
				pmd.selectPatientExemptFromReport(ExcelLibrary.readStringData(i, 70));
				pmd.selectPatientDeathIndicator(ExcelLibrary.readStringData(i, 71));
				pmd.enterPatientDateofDeath(ExcelLibrary.readStringData(i, 72));
				pmd.uploadAttachment(ExcelLibrary.readStringData(i, 73));
				pmd.clickonPatientSaveButton();
				String sucessmessage = pmd.getCreatePatientSucessMessage();
				if (sucessmessage == "Patient Added successfully") {
					System.out.println(sucessmessage);
					ExcelLibrary.writeData(i, 75, "Pass");
				}
				} catch (Exception e) {
			ExcelLibrary.writeData(i, 75, "Fail");
			System.out.println("Exception in CreateNewPatient()" + e);
			}
		}
	}
}