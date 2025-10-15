package zoommd.Billing.TestScripts;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.openqa.selenium.By;
import org.testng.annotations.Test;
import zoommd.CreateClaim_Pages.Billing_Mainmenu;
import zoommd.CreateClaim_Pages.InsuranceTab;
import zoommd.CreateClaim_Pages.ListofClaims;
import zoommd.CreateClaim_Pages.OthersTab;
import zoommd.CreateClaim_Pages.PatientTab;
import zoommd.CreateClaim_Pages.ProviderTab;
import zoommd.CreateClaim_Pages.ServiceTab;
import zoommd.CommonLibrary.ExcelLibrary;
import zoommd.CommonLibrary.SupertestScript;

public class ClaimDetails_Testscript_001 extends SupertestScript {

	@Test
	public void createclaimTC_001() throws InterruptedException, IOException, Exception {
		try {
			ExcelLibrary.sheetName = "sheet1";
			// ExcelLibrary.file = new File("C:\\Users\\Kavya\\Downloads\\testdata.xls");
			ExcelLibrary.file = new File(
					"C:\\Users\\Kavya\\eclipse-workspace\\ZoomMDAutomation\\src\\res\\testdata.xls");
			for (int i = 1; i <= ExcelLibrary.numberofRows(); i++) {
				try {
					if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(i, 0)) == true) {
						createclaim();
						System.out.println("Patients Number = " + i);
						System.out.println(ExcelLibrary.readStringData(i, 0));
						enterPatientTabDetails(i);
						clickonProviderTab();
						enterProviderTabDetails(i);
						clickonServiceTab();
						selectDia1(i);
						select12Diacodes(i);
						selectFacilityReferringOrderingProvider(i);
						enterCheckInformation(i);
						enterServiceDate(i);
						selectCPT(i);
						enterAdditionalLineitemInformation(i);
						selectAppliedDiacodesandModifiers(i);
						addLineitem();
						driver.switchTo().parentFrame();
						clickonOthersTab();
						enterResubmissionInformation(i);
						enterHospitalizationInformation(i);
						enterOtherTabInformation(i);
						driver.switchTo().parentFrame();
						Thread.sleep(3000);
						saveClaim(i);
						Thread.sleep(1000);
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

	public void clickonPatientTab() throws Exception {
		PatientTab patTab = new PatientTab();
		try {
			patTab.clickonPatientTab();
		} catch (Exception e) {
			System.out.println("Exception in clickonPatienttab " + e.getMessage());
			throw e;
		}
	}
	
	public void createclaim() throws Exception {
		Billing_Mainmenu bmm = new Billing_Mainmenu();
		try {
			bmm.clickonBillingMainmenuButton();
			bmm.clickonClaimsLink();
			bmm.clickoncreateClaimLink();
			bmm.switchFrame();
		    } catch (Exception e) {
			System.out.println("Exception in createClaim " + e.getMessage());
			throw e;
		}
	}

	public void enterPatientTabDetails(int row) throws FileNotFoundException, IOException, Exception {
		PatientTab patTab = new PatientTab();
		try {
			patTab.switchFrame();
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 0)) == true) {
				patTab.selectPatientfromAutosearchbox(ExcelLibrary.readStringData(row, 0));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 0)) != true) {
				ExcelLibrary.writeData(row, 87, "Please provide patient name");
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 1)) == true) {
				patTab.set_clm_Guarantor(ExcelLibrary.readStringData(row, 1));
			}
			patTab.switchToParentFrame();
		} catch (Exception e) {
			// patTab.takeScreenShot("patientDetails");
			System.out.println("Exception in patientDetails " + e.getMessage());
		}
	}

	public void clickonProviderTab() throws Exception {
		ProviderTab prvTab = new ProviderTab();
		try {
			prvTab.clickonProviderTab();
		} catch (Exception e) {
			System.out.println("Exception in clickonProvidertab " + e.getMessage());
			throw e;
		}
	}

	public void enterProviderTabDetails(int row) throws FileNotFoundException, IOException {
		ProviderTab prvTab = new ProviderTab();
		try {
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 2)) == true) {
				prvTab.selectProviderfromAutosearchbox(ExcelLibrary.readStringData(row, 2));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 2)) != true) {
				ExcelLibrary.writeData(row, 88, "Default provider selected");
			}

			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 3)) == true) {					
				prvTab.set_clm_ProviderPinset(ExcelLibrary.readStringData(row, 3));
			}
			prvTab.switchToParentFrame();
		} catch (Exception e) {
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 2)) != true) {
				System.out.println("Exception in providerDetails " + e.getMessage());
			}
		}
	}

	public void clickonServiceTab() throws Exception {
		ServiceTab serviceTab = new ServiceTab();
		try {
			serviceTab.clickonServiceTab();
		} catch (Exception e) {
			System.out.println("Exception in clickonServicetab " + e.getMessage());
			throw e;
		}
	}

	public void selectDia1(int row) throws FileNotFoundException, IOException, Exception {
		ServiceTab serviceTab = new ServiceTab();
		Thread.sleep(1000);
		try {
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 4)) == true) {
				serviceTab.set_clm_Diagnosis1(ExcelLibrary.readStringData(row, 4));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 4)) != true) {
				ExcelLibrary.writeData(row, 88, "Please provide Dia1 ");
			}
		} catch (Exception e) {
			System.out.println("Exception in selectDia1 " + e.getMessage());
		}
	}

	public void select12Diacodes(int row) throws Exception {
		ServiceTab serviceTab = new ServiceTab();
		try {
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 5)) == true) {
				serviceTab.set_clm_Diagnosis2(ExcelLibrary.readStringData(row, 5));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 6)) == true) {
				serviceTab.set_clm_Diagnosis3(ExcelLibrary.readStringData(row, 6));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 7)) == true) {
				serviceTab.set_clm_Diagnosis4(ExcelLibrary.readStringData(row, 7));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 8)) == true) {
				serviceTab.set_clm_Diagnosis5(ExcelLibrary.readStringData(row, 8));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 9)) == true) {
				serviceTab.set_clm_Diagnosis6(ExcelLibrary.readStringData(row, 9));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 10)) == true) {
				serviceTab.set_clm_Diagnosis7(ExcelLibrary.readStringData(row, 10));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 11)) == true) {
				serviceTab.set_clm_Diagnosis8(ExcelLibrary.readStringData(row, 11));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 12)) == true) {
				serviceTab.set_clm_Diagnosis9(ExcelLibrary.readStringData(row, 12));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 13)) == true) {
				serviceTab.set_clm_Diagnosis10(ExcelLibrary.readStringData(row, 13));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 14)) == true) {
				serviceTab.set_clm_Diagnosis11(ExcelLibrary.readStringData(row, 14));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 15)) == true) {
				serviceTab.set_clm_Diagnosis12(ExcelLibrary.readStringData(row, 15));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 19)) == true) {
				serviceTab.set_clm_Source(ExcelLibrary.readStringData(row, 19));
			}
		} catch (Exception e) {
			System.out.println("Exception in select12Diacodes " + e.getMessage());
			throw e;
		}
	}

	public void selectFacilityReferringOrderingProvider(int row) throws Exception {
		ServiceTab serviceTab = new ServiceTab();
		Thread.sleep(1000);
		try {
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 16)) == true) {
				serviceTab.set_clm_Facility(ExcelLibrary.readStringData(row, 16));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 16)) != true) {
				ExcelLibrary.writeData(row, 88, "Default facility selected");
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 17)) == true) {
				serviceTab.set_clm_ReferringProvider(ExcelLibrary.readStringData(row, 17));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 18)) == true) {
				serviceTab.set_clm_OrderingProvider(ExcelLibrary.readStringData(row, 18));
			}
		} catch (Exception e) {
			System.out.println("Exception in selectFacility/Provider/Referring provider " + e.getMessage());
		}

	}

	public void enterCheckInformation(int row) throws Exception {
		ServiceTab serviceTab = new ServiceTab();
		try {
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 20)) == true) {
				serviceTab.set_clm_Paymenttype(ExcelLibrary.readStringData(row, 20));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 21)) == true) {
				serviceTab.set_clm_ReceiptNumber(ExcelLibrary.readStringData(row, 21));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 22)) == true) {
				serviceTab.set_clm_paymentAmount(ExcelLibrary.readStringData(row, 22));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 33)) == true) {
				serviceTab.set_clm_AppliedCopay(ExcelLibrary.readStringData(row, 33));
			}
		} catch (Exception e) {
			System.out.println("Exception in checkInformation " + e.getMessage());
			throw e;
		}
	}

	public void selectCPT(int row) throws Exception {
		ServiceTab serviceTab = new ServiceTab();
		try {
			// Thread.sleep(2000);
			serviceTab.set_clm_CptCode(ExcelLibrary.readStringData(row, 25));
			// serviceTab.unexpectedAlert(row);
		} catch (Exception e) {
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 25)) != true) {
				ExcelLibrary.writeData(row, 87, "Plese provider CPT code");
			} else {
				System.out.println("Exception in selectCPT " + e.getMessage());
			}
			throw e;
		}
	}

	public void enterServiceDate(int row) throws Exception {
		ServiceTab serviceTab = new ServiceTab();
		try {
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 23)) == true) {
				serviceTab.set_clm_DosFrom(ExcelLibrary.readStringData(row, 23));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 24)) == true) {
				serviceTab.set_clm_DosTo(ExcelLibrary.readStringData(row, 24));
			}
			// serviceTab.unexpectedAlert(row);
		} catch (Exception e) {
			System.out.println("Exception in serviceDate " + e.getMessage());
			throw e;
		}
	}

	public void enterAdditionalLineitemInformation(int row) throws Exception {
		ServiceTab serviceTab = new ServiceTab();
		try {
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 28)) == true) {
				serviceTab.set_clm_NdcCode(ExcelLibrary.readStringData(row, 28));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 29)) == true) {
				serviceTab.set_clm_NdcQuantity(ExcelLibrary.readStringData(row, 29));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 30)) == true) {
				serviceTab.set_clm_NdcQualifier(ExcelLibrary.readStringData(row, 30));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 31)) == true) {
				serviceTab.set_clm_NdcUnitPrice(ExcelLibrary.readStringData(row, 31));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 26)) == true) {
				serviceTab.set_clm_Units(ExcelLibrary.readStringData(row, 26));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 27)) == true) {
				serviceTab.set_clm_CptQualifier(ExcelLibrary.readStringData(row, 27));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 32)) == true) {
				serviceTab.set_clm_LineNote(ExcelLibrary.readStringData(row, 32));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 34)) == true) {
				serviceTab.set_clm_AuthorizationCode(ExcelLibrary.readStringData(row, 34));
			}
			// serviceTab.unexpectedAlert(row);
		} catch (Exception e) {
			System.out.println("Exception in additionalLineitemInformation " + e.getMessage());
			throw e;
		}
	}

	public void selectAppliedDiacodesandModifiers(int row) throws Exception {
		ServiceTab serviceTab = new ServiceTab();
		try {
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 35)) == true) {
				serviceTab.set_clm_Diagnosis1Applied(ExcelLibrary.readStringData(row, 35));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 36)) == true) {
				serviceTab.set_clm_Diagnosis2Applied(ExcelLibrary.readStringData(row, 36));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 37)) == true) {
				serviceTab.set_clm_Diagnosis3Applied(ExcelLibrary.readStringData(row, 37));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 38)) == true) {
				serviceTab.set_clm_Diagnosis4Applied(ExcelLibrary.readStringData(row, 38));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 39)) == true) {
				serviceTab.set_clm_Mod1(ExcelLibrary.readStringData(row, 39));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 40)) == true) {
				serviceTab.set_clm_Mod2(ExcelLibrary.readStringData(row, 40));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 41)) == true) {
				serviceTab.set_clm_Mod3(ExcelLibrary.readStringData(row, 41));
			}
		} catch (Exception e) {
			System.out.println("Exception in appliedDiacodes " + e.getMessage());
			throw e;
		}
	}

	public void addLineitem() throws IOException {
		ServiceTab serviceTab = new ServiceTab();
		try {
			serviceTab.clickonAddLineItemButton();
		} catch (Exception e) {
			System.out.println("Exception in resubmissionInformation " + e.getMessage());
			throw e;
		}
	}

	/*
	 * public void claimAmountDetails(int row) throws Exception { ServiceTab
	 * serviceTab = new ServiceTab(); try { if
	 * (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 42)) == true)
	 * { serviceTab.set_clm_TotalCharge(ExcelLibrary.readStringData(row, 42)); } if
	 * (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 43)) == true)
	 * { serviceTab.set_clm_BalanceDue(ExcelLibrary.readStringData(row, 43)); } if
	 * (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 44)) == true)
	 * { serviceTab.set_clm_AmountPaid(ExcelLibrary.readStringData(row, 44)); } if
	 * (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 45)) == true)
	 * { serviceTab.set_clm_Copay(ExcelLibrary.readStringData(row, 45)); } } catch
	 * (Exception e) { serviceTab.takeScreenShot("resubmissionInformation"); throw
	 * e; } }
	 */

	public void clickonInsuranceTab() throws Exception {
		InsuranceTab insuranceTab = new InsuranceTab();
		try {
			insuranceTab.clickonInsuranceTab();
		} catch (Exception e) {
			System.out.println("Exception in clickonInsurancetab " + e.getMessage());
			throw e;
		}
	}

	public void selectInsuranceType(int row) throws Exception {
		InsuranceTab insuranceTab = new InsuranceTab();
		try {
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 46)) == true) {
				insuranceTab.setTransmitAs(ExcelLibrary.readStringData(row, 46));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 47)) == true) {
				insuranceTab.setTransmitTo(ExcelLibrary.readStringData(row, 47));
			}
			insuranceTab.switchToParentFrame();
		} catch (Exception e) {
			System.out.println("Exception in selectInsuranceType " + e.getMessage());
		}
	}

	public void clickonOthersTab() throws Exception {
		OthersTab othersTab = new OthersTab();
		try {
			othersTab.clickonOthersTab();
		} catch (Exception e) {
			System.out.println("Exception in clickonOtherstab " + e.getMessage());
			throw e;
		}
	}

	public void enterResubmissionInformation(int row) throws Exception {
		OthersTab othersTab = new OthersTab();
		try {
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 48)) == true) {
				othersTab.set_clm_resubmissionType(ExcelLibrary.readStringData(row, 48));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 49)) == true) {
				othersTab.set_clm_icnNo(ExcelLibrary.readStringData(row, 49));
			}
		} catch (Exception e) {
			System.out.println("Exception in resubmissionInformation " + e.getMessage());
			throw e;
		}
	}

	public void enterHospitalizationInformation(int row) throws Exception {
		OthersTab othersTab = new OthersTab();
		try {
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 50)) == true) {
				othersTab.set_clm_AdmissionDate(ExcelLibrary.readStringData(row, 50));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 51)) == true) {
				othersTab.set_clm_DischargeDate(ExcelLibrary.readStringData(row, 51));
			}
		} catch (Exception e) {
			System.out.println("Exception in hospitalizationInformation " + e.getMessage());
			throw e;
		}
	}

	public void enterOtherTabInformation(int row) throws Exception {
		OthersTab othersTab = new OthersTab();
		try {
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 52)) == true) {
				othersTab.set_clm_natureOfAccident(ExcelLibrary.readStringData(row, 52));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 53)) == true) {
				othersTab.set_clm_LaseXrayDate(ExcelLibrary.readStringData(row, 53));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 54)) == true) {
				othersTab.set_clm_DeathStatusDropdown(ExcelLibrary.readStringData(row, 54));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 55)) == true) {
				othersTab.set_clm_AccidentDate(ExcelLibrary.readStringData(row, 55));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 56)) == true) {
				othersTab.set_clm_UnabletoWorkFromDate(ExcelLibrary.readStringData(row, 56));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 57)) == true) {
				othersTab.set_clm_UnabletoWorkToDate(ExcelLibrary.readStringData(row, 57));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 58)) == true) {
				othersTab.set_clm_TotalDisabilityFromDate(ExcelLibrary.readStringData(row, 58));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 59)) == true) {
				othersTab.set_clm_TotalDisabilityToDate(ExcelLibrary.readStringData(row, 59));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 60)) == true) {
				othersTab.set_clm_PartialDisabilityFromDate(ExcelLibrary.readStringData(row, 60));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 61)) == true) {
				othersTab.set_clm_PartialDisabilityToDate(ExcelLibrary.readStringData(row, 61));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 62)) == true) {
				othersTab.set_clm_CurrentIllnessDate(ExcelLibrary.readStringData(row, 62));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 63)) == true) {
				othersTab.set_clm_LmpDate(ExcelLibrary.readStringData(row, 63));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 64)) == true) {
				othersTab.set_clm_SimilarsymptomsDate(ExcelLibrary.readStringData(row, 64));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 65)) == true) {
				othersTab.set_clm_IllnessIndicator(ExcelLibrary.readStringData(row, 65));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 66)) == true) {
				othersTab.set_clm_FirstConsultationDate(ExcelLibrary.readStringData(row, 66));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 67)) == true) {
				othersTab.set_clm_InitialTreatmentDate(ExcelLibrary.readStringData(row, 67));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 68)) == true) {
				othersTab.clickonSameSymptomsCheckbox(ExcelLibrary.readStringData(row, 68));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 69)) == true) {
				othersTab.clickonEmploymentRelatedCheckbox(ExcelLibrary.readStringData(row, 69));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 70)) == true) {
				othersTab.clickonEmergencyCheckbox(ExcelLibrary.readStringData(row, 70));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 71)) == true) {
				othersTab.set_clm_WorkerCompensation(ExcelLibrary.readStringData(row, 71));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 72)) == true) {
				othersTab.set_clm_ReturntoWorkIndicator(ExcelLibrary.readStringData(row, 72));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 73)) == true) {
				othersTab.set_clm_PercentDisability(ExcelLibrary.readStringData(row, 73));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 74)) == true) {
				othersTab.set_clm_LastWorkDate(ExcelLibrary.readStringData(row, 74));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 75)) == true) {
				othersTab.clickonIsPregnantCheckbox(ExcelLibrary.readStringData(row, 75));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 76)) == true) {
				othersTab.set_clm_EstimatedDOB(ExcelLibrary.readStringData(row, 76));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 77)) == true) {
				othersTab.set_clm_assumedCareDate(ExcelLibrary.readStringData(row, 77));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 78)) == true) {
				othersTab.set_clm_CaseRelinquished(ExcelLibrary.readStringData(row, 78));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 79)) == true) {
				othersTab.clickonOutsideLabWork(ExcelLibrary.readStringData(row, 79));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 80)) == true) {
				othersTab.set_clm_OutLabCharges(ExcelLibrary.readStringData(row, 80));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 81)) == true) {
				othersTab.set_clm_LocalUseA(ExcelLibrary.readStringData(row, 81));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 82)) == true) {
				othersTab.set_clm_LocalUseB(ExcelLibrary.readStringData(row, 82));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 83)) == true) {
				othersTab.set_clm_LabIndicator(ExcelLibrary.readStringData(row, 83));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 84)) == true) {
				othersTab.set_clm_PrescriptionDate(ExcelLibrary.readStringData(row, 84));
			}
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 85)) == true) {
				othersTab.set_clm_AccidentState(ExcelLibrary.readStringData(row, 85));
			}
		} catch (Exception e) {
			System.out.println("Exception in enterOthersTabDetails " + e.getMessage());
			throw e;
		}
	}

	public void saveClaim(int row) throws InterruptedException, FileNotFoundException, IOException {
		Billing_Mainmenu bmm = new Billing_Mainmenu();
		ServiceTab serviceTab = new ServiceTab();
		try {
			if (ExcelLibrary.isDataAvailable(ExcelLibrary.readStringData(row, 42)) == true) {
				serviceTab.set_clm_ClaimStatusDropdown(ExcelLibrary.readStringData(row, 42));
			}
			serviceTab.clickonClaimsaveButton();
			if(bmm.isAlertPresent()==true){
			String alert =	bmm.getAlertText(); 
			System.out.println(alert);
			 alert = "Insurances doesnt exists,want to make as patient pay. Do you want to continue?";
				bmm.acceptAlert();
			}
			String success = driver.findElement(By.xpath("/html/body/form/table/tbody/tr/td/table[1]/tbody/tr[2]/td[2]/font")).getText();
			System.out.println(success);
			driver.switchTo().parentFrame();
			driver.switchTo().parentFrame();
			ExcelLibrary.writeData(row, 86, "Pass");
			bmm.closeCreateClaimTab();
		} catch (Exception e) {
			driver.switchTo().parentFrame();
			System.out.println("Exception in save claim " + e.getLocalizedMessage());
			ExcelLibrary.writeData(row, 87, e.getLocalizedMessage());
			Thread.sleep(3000);
			throw e;
		}
	}

	public void getLatestClaimID(int row) throws InterruptedException, FileNotFoundException, IOException {
		Billing_Mainmenu bmm = new Billing_Mainmenu();
		ListofClaims loc = new ListofClaims();
		try {
//		bmm.switchToBillingFrame();
			bmm.clickonClaimsLink();
			ExcelLibrary.writeData(row, 87, loc.getFirstPatientName() + ", " + loc.getFirstClaimID());
			SupertestScript.driver.switchTo().parentFrame();
			// bmm.clickonShowsubmenuLink();
			bmm.clickoncreateClaimLink();
			// bmm.switchToClaimslistContentFrame();
		} catch (Exception e) {
			bmm.takeScreenShot("saveClaim");
			throw e;
		}
	}

	public void saveUpdatedClaim(int row) throws InterruptedException, FileNotFoundException, IOException {
		Billing_Mainmenu bmm = new Billing_Mainmenu();
		ServiceTab serviceTab = new ServiceTab();
		try {
			serviceTab.clickonUpdatedclaimSaveButton();
			// bmm.resolveAllAlerts(3, true);
			SupertestScript.driver.switchTo().defaultContent();
			ExcelLibrary.writeData(row, 86, "Pass");
			// bmm.switchToBillingFrame();
			// bmm.clickonShowsubmenuLink();
			// bmm.clickonClaimsLink();
			// ExcelLibrary.writeData(row, 87, loc.getFirstPatientName() + ", " +
			// loc.getFirstClaimID());
			// driver.switchTo().parentFrame();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			bmm.takeScreenShot("saveClaim");
			throw e;
		}
	}

}
