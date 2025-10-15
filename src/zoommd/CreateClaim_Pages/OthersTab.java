package zoommd.CreateClaim_Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import zoommd.CommonLibrary.SuperPage;
import zoommd.CommonLibrary.SupertestScript;

public class OthersTab extends SuperPage {
	public OthersTab() {

		PageFactory.initElements(SupertestScript.driver, this);
	}

	@FindBy(xpath = "//div[text()='Others']")
	private WebElement OthersTab;

	@FindBy(name = "resubmission")
	private WebElement resubmissionType;

	@FindBy(name = "referenceNo")
	private WebElement icnNo;

	@FindBy(name = "hospFromDate")
	private WebElement admissionDate;

	@FindBy(name = "hospToDate")
	private WebElement dischargeDate;

	@FindBy(xpath = "//input[@value='1']")
	private WebElement autoAccidentRadiobutton;

	@FindBy(xpath = "//input[@value='2']")
	private WebElement otherAccidentRadiobutton;

	@FindBy(xpath = "//input[@value='3']")
	private WebElement unknownAccidentRadiobutton;

	@FindBy(name = "accidentState")
	private WebElement accidentState;

	@FindBy(name = "xrayDate")
	private WebElement lastXrayDate;

	@FindBy(name = "deathStatus")
	private WebElement deathStatusDropdown;

	@FindBy(name = "accidentDate")
	private WebElement accidentDate;

	@FindBy(name = "workFromDate")
	private WebElement unabletoWorkFromDate;

	@FindBy(name = "workToDate")
	private WebElement unabletoWorkToDate;

	@FindBy(name = "tdFromDate")
	private WebElement totalDisabilityFromDate;

	@FindBy(name = "tdToDate")
	private WebElement totalDisabilityToDate;

	@FindBy(name = "pdFromDate")
	private WebElement partialDisabilityFromDate;

	@FindBy(name = "pdToDate")
	private WebElement partialDisabilityToDate;

	@FindBy(name = "illnessDate")
	private WebElement currentIllnessDate;

	@FindBy(name = "lmpDate")
	private WebElement lmpDate;

	@FindBy(name = "symptomsDate")
	private WebElement similarsymptomsDate;

	@FindBy(name = "illnessIndicator")
	private WebElement illnessIndicator;

	@FindBy(name = "consultationDate")
	private WebElement firstConsultationDate;

	@FindBy(name = "initialTreatmentDate")
	private WebElement initialTreatmentDate;

	@FindBy(name = "sameSymptoms")
	private WebElement sameSymptomsCheckbox;

	@FindBy(name = "employmentRelated")
	private WebElement employmentRelatedCheckbox;

	@FindBy(name = "emergency")
	private WebElement emergencyCheckbox;

	@FindBy(name = "workerCompensation")
	private WebElement workerCompensation;

	@FindBy(name = "workIndicator")
	private WebElement workIndicator;

	@FindBy(name = "percentDisability")
	private WebElement percentDisability;

	@FindBy(name = "lastWorkDate")
	private WebElement lastWorkDate;

	@FindBy(name = "isPregnant")
	private WebElement isPregnantCheckbox;

	@FindBy(name = "estimatedDOB")
	private WebElement estimatedDOB;

	@FindBy(name = "assumedCareDate")
	private WebElement assumedCareDate;

	@FindBy(name = "caseRelinquished")
	private WebElement caseRelinquished;

	@FindBy(name = "labWork")
	private WebElement labWork;

	@FindBy(name = "outLabCharges")
	private WebElement outLabCharges;

	@FindBy(name = "localUseA")
	private WebElement localUseA;

	@FindBy(name = "localUseB")
	private WebElement localUseB;

	@FindBy(name = "labIndicator")
	private WebElement labIndicator;

	@FindBy(name = "prescriptionDate")
	private WebElement prescriptionDate;

	public void clickonOthersTab() {
		OthersTab.click();
		SupertestScript.driver.switchTo().frame(0);
	}

	public String get_clm_resubmissionType() {
		String resubmission = resubmissionType.getAttribute("value");
		return resubmission;
	}

	public String get_clm_INNo() {
		String icn = icnNo.getAttribute("value");
		return icn;
	}

	public String get_clm_AdmissionDate() {
		String admission = admissionDate.getAttribute("value");
		return admission;
	}

	public String get_clm_DischargeDate() {
		String discharge = dischargeDate.getAttribute("value");
		return discharge;
	}

	public String get_clm_AccidentState() {
		String accidentSt = accidentState.getAttribute("value");
		return accidentSt;
	}

	public String get_clm_LastXrayDate() {
		String xrayDate = lastXrayDate.getAttribute("value");
		return xrayDate;
	}

	public String get_clm_DeathStatusDropdown() {
		String deathStatus = new Select(deathStatusDropdown).getFirstSelectedOption().getText();
		return deathStatus;
	}

	public String get_clm_AccidentDate() {
		String accidentDt = accidentDate.getAttribute("value");
		return accidentDt;
	}

	public String get_clm_UnabletoWorkFromDate() {
		String unabletoWorkFrom = unabletoWorkFromDate.getAttribute("value");
		return unabletoWorkFrom;
	}

	public String get_clm_UnabletoWorkToDate() {
		String unabletoWorkTo = unabletoWorkToDate.getAttribute("value");
		return unabletoWorkTo;
	}

	public String get_clm_TotalDisabilityFromDate() {
		String totalDisabilityFrom = totalDisabilityFromDate.getAttribute("value");
		return totalDisabilityFrom;
	}

	public String get_clm_TotalDisabilityToDate() {
		String totalDisabilityTo = totalDisabilityToDate.getAttribute("value");
		return totalDisabilityTo;
	}

	public String get_clm_PartialDisabilityFromDate() {
		String partialDisabilityFrom = partialDisabilityFromDate.getAttribute("value");
		return partialDisabilityFrom;
	}

	public String get_clm_PartialDisabilityToDate() {
		String partialDisabilityTo = partialDisabilityToDate.getAttribute("value");
		return partialDisabilityTo;
	}

	public String get_clm_CurrentIllnessDate() {
		String currentIllness = currentIllnessDate.getAttribute("value");
		return currentIllness;

	}

	public String get_clm_LmpDate() {
		String lmp = lmpDate.getAttribute("value");
		return lmp;
	}

	public String get_clm_SimilarsymptomsDate() {
		String similarsymptoms = similarsymptomsDate.getAttribute("value");
		return similarsymptoms;
	}

	public String get_clm_IllnessIndicator() {
		String illnessIndi = new Select(illnessIndicator).getFirstSelectedOption().getText();
		return illnessIndi;
	}

	public String get_clm_FirstConsultationDate() {
		String firstConsultation = firstConsultationDate.getAttribute("value");
		return firstConsultation;
	}

	public String get_clm_InitialTreatmentDate() {
		String initialTreatment = initialTreatmentDate.getAttribute("value");
		return initialTreatment;
	}

	public String get_clm_WorkerCompensation() {
		String workerComp = workerCompensation.getAttribute("value");
		return workerComp;
	}

	public String get_clm_WorkIndicator() {
		String workIndi = workIndicator.getAttribute("value");
		return workIndi;
	}

	public String get_clm_PercentDisability() {
		String workerComp = workerCompensation.getAttribute("value");
		return workerComp;
	}

	public String get_clm_LastWorkDate() {
		String lastWork = lastWorkDate.getAttribute("value");
		return lastWork;
	}

	public String get_clm_IsPregnantCheckbox() {
		String isPregnant = isPregnantCheckbox.getAttribute("value");
		return isPregnant;
	}

	public String get_clm_EstimatedDOB() {
		String estDOB = estimatedDOB.getAttribute("value");
		return estDOB;
	}

	public String get_clm_OB() {
		String estDOB = estimatedDOB.getAttribute("value");
		return estDOB;
	}

	public String get_clm_CaseRelinquished() {
		String caseRelinquish = caseRelinquished.getAttribute("value");
		return caseRelinquish;
	}

	public String get_clm_LabWork() {
		String lab = labWork.getAttribute("value");
		return lab;
	}

	public String get_clm_OutLabCharges() {
		String outLabCharge = outLabCharges.getAttribute("value");
		return outLabCharge;
	}

	public String get_clm_LocalUseA() {
		String lUseA = localUseA.getAttribute("value");
		return lUseA;
	}

	public String get_clm_LocalUseB() {
		String lUseB = localUseB.getAttribute("value");
		return lUseB;
	}

	public String get_clm_LabIndicator() {
		String labIndi = labIndicator.getAttribute("value");
		return labIndi;
	}

	public String get_clm_PrescriptionDate() {
		String prescription = prescriptionDate.getAttribute("value");
		return prescription;
	}

	public void set_clm_resubmissionType(String resubmission) {
		new Select(resubmissionType).selectByVisibleText(resubmission);
	}

	public void set_clm_icnNo(String icn) {
		icnNo.clear();
		icnNo.sendKeys(icn);
	}

	public void set_clm_AdmissionDate(String admissionDt) {
		admissionDate.clear();
		admissionDate.sendKeys(admissionDt);

	}

	public void set_clm_DischargeDate(String dischargeDt) {
		dischargeDate.clear();
		dischargeDate.sendKeys(dischargeDt);
	}

	public void set_clm_AccidentState(String accidentSt) {
		new Select(accidentState).selectByVisibleText(accidentSt);
	}

	public void set_clm_LaseXrayDate(String lastXrayDt) {
		lastXrayDate.clear();
		lastXrayDate.sendKeys(lastXrayDt);
	}

	public void set_clm_DeathStatusDropdown(String deathStatus) {
		new Select(deathStatusDropdown).selectByVisibleText(deathStatus);

	}

	public void set_clm_AccidentDate(String accidentDt) {
		accidentDate.clear();
		accidentDate.sendKeys(accidentDt);
	}

	public void set_clm_UnabletoWorkFromDate(String unabletoWorkFrom) {
		unabletoWorkFromDate.clear();
		unabletoWorkFromDate.sendKeys(unabletoWorkFrom);

	}

	public void set_clm_UnabletoWorkToDate(String unabletoWorkTo) {
		unabletoWorkToDate.clear();
		unabletoWorkToDate.sendKeys(unabletoWorkTo);

	}

	public void set_clm_TotalDisabilityFromDate(String totalDisabilityFrom) {
		totalDisabilityFromDate.clear();
		totalDisabilityFromDate.sendKeys(totalDisabilityFrom);

	}

	public void set_clm_TotalDisabilityToDate(String totalDisabilityTo) {
		totalDisabilityToDate.clear();
		totalDisabilityToDate.sendKeys(totalDisabilityTo);

	}

	public void set_clm_PartialDisabilityFromDate(String partialDisabilityFrom) {
		partialDisabilityFromDate.clear();
		partialDisabilityFromDate.sendKeys(partialDisabilityFrom);

	}

	public void set_clm_PartialDisabilityToDate(String partialDisabilityTo) {
		partialDisabilityToDate.clear();
		partialDisabilityToDate.sendKeys(partialDisabilityTo);

	}

	public void set_clm_CurrentIllnessDate(String currentIllness) {
		currentIllnessDate.clear();
		currentIllnessDate.sendKeys(currentIllness);
	}

	public void set_clm_LmpDate(String lmpDt) {
		lmpDate.clear();
		lmpDate.sendKeys(lmpDt);

	}

	public void set_clm_SimilarsymptomsDate(String similarsymptomsDt) {
		similarsymptomsDate.clear();
		similarsymptomsDate.sendKeys(similarsymptomsDt);

	}

	public void set_clm_IllnessIndicator(String illnessIndi) {
		new Select(illnessIndicator).selectByVisibleText(illnessIndi);
	}

	public void set_clm_FirstConsultationDate(String firstConsultationDt) {
		firstConsultationDate.clear();
		firstConsultationDate.sendKeys(firstConsultationDt);

	}

	public void set_clm_InitialTreatmentDate(String initialTreatmentDt) {
		initialTreatmentDate.clear();
		initialTreatmentDate.sendKeys(initialTreatmentDt);

	}

	public void clickonSameSymptomsCheckbox(String sameSymptoms) {
		sameSymptomsCheckbox.click();
	}

	public void clickonEmploymentRelatedCheckbox(String employmentRelated) {
		employmentRelatedCheckbox.click();
	}

	public void clickonEmergencyCheckbox(String emergency) {
		emergencyCheckbox.click();
	}

	public void set_clm_WorkerCompensation(String workerComp) {
		workerCompensation.clear();
		workerCompensation.sendKeys(workerComp);
	}

	public void set_clm_ReturntoWorkIndicator(String workIndi) {
		workIndicator.clear();
		workIndicator.sendKeys(workIndi);

	}

	public void set_clm_PercentDisability(String percentDis) {
		percentDisability.clear();
		percentDisability.sendKeys(percentDis);

	}

	public void set_clm_LastWorkDate(String lastWorkDt) {
		lastWorkDate.clear();
		lastWorkDate.sendKeys(lastWorkDt);

	}

	public void clickonIsPregnantCheckbox(String isPregnant) {
		isPregnantCheckbox.click();

	}

	public void set_clm_EstimatedDOB(String estDOB) {
		estimatedDOB.clear();
		estimatedDOB.sendKeys(estDOB);
	}

	public void set_clm_assumedCareDate(String assumedCareDt) {
		assumedCareDate.clear();
		assumedCareDate.sendKeys(assumedCareDt);
	}

	public void set_clm_CaseRelinquished(String caseRelinquish) {
		caseRelinquished.clear();
		caseRelinquished.sendKeys(caseRelinquish);
	}

	public void clickonOutsideLabWork(String lab) {
		labWork.click();
	}

	public void set_clm_OutLabCharges(String outLabCharge) {
		outLabCharges.clear();
		outLabCharges.sendKeys(outLabCharge);
	}

	public void set_clm_LocalUseA(String lUseA) {
		localUseA.clear();
		localUseA.sendKeys(lUseA);
	}

	public void set_clm_LocalUseB(String lUseB) {
		localUseB.clear();
		localUseB.sendKeys(lUseB);
	}

	public void set_clm_LabIndicator(String labIndi) {
		labIndicator.clear();
		labIndicator.sendKeys(labIndi);
	}

	public void set_clm_PrescriptionDate(String prescriptionDt) {
		prescriptionDate.clear();
		prescriptionDate.sendKeys(prescriptionDt);
	}

	public void set_clm_natureOfAccident(String natureOfAccident) {
		if (natureOfAccident.equalsIgnoreCase("AUTO ACCIDENT"))
			autoAccidentRadiobutton.click();
		else if (natureOfAccident.equalsIgnoreCase("OTHER ACCIDENT"))
			otherAccidentRadiobutton.click();
		else if (natureOfAccident.equalsIgnoreCase("UNKNOWN"))
			unknownAccidentRadiobutton.click();
	}

}
