package zoommd.Billing.TestScripts;

import java.io.File;
import java.io.IOException;

import org.testng.annotations.Test;
import zoommd.CreateClaim_Pages.Billing_Mainmenu;
import zoommd.CommonLibrary.ExcelLibrary;
import zoommd.CommonLibrary.SupertestScript;
@Test
public class CreateClaim_Testscript_002 extends SupertestScript {
	
	public void createclaimTC_001() throws InterruptedException, IOException, Exception {
		try {
			ExcelLibrary.sheetName = "sheet1";
			// ExcelLibrary.file = new File("C:\\Users\\Kavya\\Downloads\\testdata.xls");
			ExcelLibrary.file = new File(
					"C:\\Users\\Kavya\\eclipse-workspace\\zoommdautomationworkspace\\src\\res\\testdata.xls");
			for (int i = 1; i <= ExcelLibrary.numberofRows(); i++) {
				try {
					if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(i, 0)) == true) {
						ClaimDetails_Testscript_001 cdt = new ClaimDetails_Testscript_001();
						cdt.createclaim();
						System.out.println("Patient Number = " + i);
						System.out.println(ExcelLibrary.readStringData(i, 0));
						cdt.enterPatientTabDetails(i);
						driver.switchTo().parentFrame();
						cdt.clickonProviderTab();
						cdt.enterProviderTabDetails(i);
						driver.switchTo().parentFrame();
						cdt.clickonServiceTab();
						cdt.selectDia1(i);
						cdt.select12Diacodes(i);
						cdt.selectFacilityReferringOrderingProvider(i);
						cdt.enterCheckInformation(i);
						cdt.enterServiceDate(i);
						cdt.selectCPT(i);
						cdt.enterAdditionalLineitemInformation(i);
						cdt.selectAppliedDiacodesandModifiers(i);
						Thread.sleep(3000);
						cdt.addLineitem();
						driver.switchTo().parentFrame();
						cdt.clickonInsuranceTab();
						cdt.selectInsuranceType(i);
						cdt.clickonOthersTab();
						cdt.enterResubmissionInformation(i);
						cdt.enterHospitalizationInformation(i);
						cdt.enterOtherTabInformation(i);
						driver.switchTo().parentFrame();
						Thread.sleep(3000);
						cdt.saveClaim(i);
						Thread.sleep(3000);
						System.out.println("Claim created sucessfully");
					}
				} catch (Exception e) {
					System.out.println("Claim not created");
					ExcelLibrary.writeData(i, 86, "Fail");
					ExcelLibrary.writeData(i, 87, e.getLocalizedMessage());
					driver.switchTo().parentFrame();
					driver.switchTo().parentFrame();
					Billing_Mainmenu bmm = new Billing_Mainmenu();
					bmm.closeCreateClaimTab();
					Thread.sleep(3000);
				}
			}
		} catch (Exception e) {
			System.out.println("exception in create claim data");
		}
	}
}
