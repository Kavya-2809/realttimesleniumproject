package zoommd.TestScripts;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.KeyFactory;
import java.time.Duration;
import java.util.Properties;
import java.util.Set;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.v85.indexeddb.model.Key;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Demo {
	public static File file;
	static FileInputStream fin;
	static HSSFWorkbook wb;
	static HSSFRow row;
	static HSSFCell cell;
    static WebDriver driver;
	@BeforeClass
	public void config() throws Exception {
		try {
			String browsertype = "ff";
			if (browsertype.equalsIgnoreCase("FF")) {
				System.setProperty("webdriver.gecko.driver", "./src/res/geckodriver.exe");
				driver = new FirefoxDriver();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
				driver.manage().window().maximize();
				System.out.println("Firefox Browser Login Success");
			}
			if (browsertype.equalsIgnoreCase("GC")) {
				System.setProperty("webdriver.chrome.driver", "./src/res/chromedriver_135.0.7049.85.exe");
				driver = new ChromeDriver();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
				driver.manage().window().maximize();
				ChromeOptions options = new ChromeOptions();
				options.addArguments("--disable-popup-blocking");
				System.out.println("Chrome Browser Login Success");
				/*
				ChromeOptions options = new ChromeOptions();
				options.addArguments("--start-maximized");
			     driver = new ChromeDriver(options);
			     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			    */
			}
			if (browsertype.equalsIgnoreCase("IE")) {
				System.setProperty("webdriver.ie.driver",
						"C:\\Users\\Kavya\\eclipse-workspace\\ZoomMDAutomation\\src\\res\\msedgedriver.exe");
				driver = new InternetExplorerDriver();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
				driver.manage().window().maximize();
			}
			Properties prop = new Properties();
			FileInputStream fileInputStream = new FileInputStream("./src/res/config.properties");
			prop.load(fileInputStream);
			fileInputStream.close();
			driver.get(prop.getProperty("url"));
	    	driver.findElement(By.name("userName")).sendKeys(prop.getProperty("userName"));
			driver.findElement(By.name("password")).sendKeys(prop.getProperty("password"));
			Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("ext-gen39"))));
			driver.findElement(By.id("ext-gen39")).click();
		} catch (Exception e) {
			System.out.println(driver.getTitle());
			System.out.println(driver.getPageSource());
			throw e;
		}
	}

	@Test
	public void Practicetest() {
		try {
			// String loaingMessage = driver.findElement(By.id("mydiv")).getText();
			// System.out.println(loaingMessage);
			// Click on create new patient icon
			
			WebElement createPatientMenuIcon = driver.findElement(By.cssSelector("img[src='zmdrs/images/16X16/AddPatient.png']"));
			Wait<WebDriver> wait1 = new WebDriverWait(driver, Duration.ofSeconds(5));
			wait1.until(ExpectedConditions.visibilityOf(createPatientMenuIcon));
			createPatientMenuIcon.click();

			// Enter patient lastname

			WebElement lastName = driver.findElement(By.name("lastName"));
			lastName.sendKeys(xmlFileReader.readData(0, "lastname"));

			// Enter patient firstname
			
			WebElement firstName = driver.findElement(By.name("firstName"));
			firstName.sendKeys(xmlFileReader.readData(0, "firstname"));

			// Select practice physician
			WebElement praphyiciandropdown = driver.findElement(By.xpath("//div[2]/div/div/img"));
			String selectPhysician = xmlFileReader.readData(0, "practicePhysician");
			for (int i = 0; i <= 1; i++) {
				try {
					praphyiciandropdown.click();
					driver.findElement(By.xpath("//div[.='" + selectPhysician + "']")).click();
					System.out.println(i);
					break;
				} catch (Exception e) {
				}
			}
			// Enter patient DOB
			
			WebElement dob = driver.findElement(By.name("dateDob"));
			dob.sendKeys(xmlFileReader.readData(0, "dob"));

			// Select patient gender
			
			WebElement paientGender = driver.findElement(By.xpath("//div[2]/div/div/div[2]/div/div/img"));
			paientGender.click();
			String gender = "Female";
			driver.findElement(By.xpath("//div[.='" + gender + "']")).click();

			// Select patient prefix
			
			WebElement paientPrefix = driver.findElement(By.xpath("//fieldset/div/div/div/div/div/div/table/tbody/tr/td/div/img"));
			paientPrefix.click();
			String prefix = "Miss";
			driver.findElement(By.xpath("//div[.='" + prefix + "']")).click();

			// Select patient suffix
			
			WebElement paientSuffix = driver.findElement(By.xpath("//tbody/tr/td[2]/div/img"));
			paientSuffix.click();
			String suffix = "Jr";
			driver.findElement(By.xpath("//div[.='" + suffix + "']")).click();
			
			// Enter patient external account number

			WebElement externalAccountNumber = driver.findElement(By.name("ExternalAcountNumber"));
			externalAccountNumber.sendKeys("Ext2589632");

			// Enter patient birth time
			
			WebElement patientBirthTime = driver.findElement(By.name("birthTime"));
			patientBirthTime.clear();
			patientBirthTime.sendKeys("10:56:05");
			
			//Select site

			WebElement paientSite = driver.findElement(By.xpath("//div[3]/div/div/img"));
			paientSite.click();
			String site = "apolo";
			driver.findElement(By.xpath("//div[.='" + site + "']")).click();

			// Enter patient middle name
			
			WebElement patientMiddleName = driver.findElement(By.name("middleName"));
			patientMiddleName.sendKeys("Richa");
			
			// Enter patient mothers maiden name

			WebElement mothersMaidenName = driver.findElement(By.name("motherMaidenName"));
			mothersMaidenName.sendKeys("Kal, Ria");
			
			// Enter patient previous name

			WebElement patientPreviousName = driver.findElement(By.name("previousFirstName"));
			patientPreviousName.sendKeys("Richa");
			
			// Enter patient previous name start date

			WebElement previousNameStartDate = driver.findElement(By.name("previousStartDt"));
			previousNameStartDate.sendKeys("10-05-1996");

			// Enter patient previous name end date
			
			WebElement previousNameEndDate = driver.findElement(By.name("previousEndDt"));
			previousNameEndDate.sendKeys("10-05-2015");
			
			// Select multiple birth indicator radio button

			String multipleBirthIndicator = "Yes";
			if (multipleBirthIndicator=="Yes") {
				WebElement multipleBirthIndYes = driver.findElement(By.name("multipleBirthYes"));
				multipleBirthIndYes.click();
			}
			if (multipleBirthIndicator=="No") {
				WebElement multipleBirthIndNo = driver.findElement(By.name("multipleBirthNo"));
				multipleBirthIndNo.click();
			}

			// Select patient Birth order
			
			WebElement paientBirthOrder = driver.findElement(By.xpath("//div[5]/div/div/img"));
			paientBirthOrder.click();
			String birthOrder = "5";
			driver.findElement(By.xpath("//div[.='" + birthOrder + "']")).click();

            // Select pronoun
			
			WebElement pronoun = driver.findElement(By.xpath("//td[2]/div/div/div/img"));
			pronoun.click();
			driver.findElement(By.name("Not in the list, please describe")).click();
			driver.findElement(By.name("Not in the list, please describe_Description")).sendKeys("Pronoun Description Textbox Testing");
			
			// Upload profile image	

			driver.findElement(By.xpath("//button[text()='Upload Photo']")).click();
			WebElement uploadPhoto = driver.findElement(By.cssSelector("input[type='file']"));
			uploadPhoto.sendKeys("C:\\Users\\Kavya\\eclipse-workspace\\ZoomMDAutomation\\src\\res\\Person PNG.png");
			driver.findElement(By.xpath("//button[text()='Upload']")).click();
			String uploadedsucess = driver.findElement(By.xpath("//span[.='Attaching file...']")).getText();
			System.out.println(uploadedsucess);
			
			//Enter patient nick name
			
			WebElement patientNickName = driver.findElement(By.name("nickName"));
			patientNickName.sendKeys("Stella");

			//Enter patient ssn

			WebElement patientSSN = driver.findElement(By.name("ssn"));
			patientSSN.sendKeys("258962548");
			
			//Select patient religion
			WebElement paientReligion = driver.findElement(By.xpath("//fieldset[2]/div/div/div/div[3]/div/div/div/div/div/img"));

			Wait<WebDriver> wait3 = new WebDriverWait(driver, Duration.ofSeconds(2));
			wait3.until(ExpectedConditions.visibilityOf(paientReligion));
			paientReligion.click();
			String religion = "AMERICAN INDIAN";
			driver.findElement(By.xpath("//div[.='" + religion + "']")).click();
			
			//Select patient occupation category
			
			WebElement paientOccupationCategory  = driver.findElement(By.xpath("//fieldset[2]/div/div/div/div/div/div/div[2]/div/div/img"));
			paientOccupationCategory.click();
			String occupationCategory = "Administrative Officers";
			driver.findElement(By.xpath("//div[.='" + occupationCategory + "']")).click();
			
			//Select patient employment status

			WebElement paientEmploymentStatus = driver.findElement(By.xpath("//fieldset[2]/div/div/div/div[2]/div/div/div[2]/div/div/img"));
			paientEmploymentStatus.click();
			String employmentStatus = "Employed";
			driver.findElement(By.xpath("//div[.='" + employmentStatus + "']")).click();
			
			//Select patient marital status
			
			WebElement paientMaritalStatus = driver.findElement(By.xpath("//div[3]/div/div/div[2]/div/div/img"));
			paientMaritalStatus.click();
			String maritalStatus = "Divorced";
			driver.findElement(By.xpath("//div[.='" + maritalStatus + "']")).click();
			
			//Select patient preferred language
			
			WebElement paientPreferredLanguage = driver.findElement(By.xpath("//div[2]/div/div/div[3]/div/div/img"));
			paientPreferredLanguage.click();
			String preferredLanguage = "English, Middle (1100-1500)";
			driver.findElement(By.xpath("//div[.='" + preferredLanguage + "']")).click();
			
			//Select patient ethnicity
			
			WebElement paientEthnicity = driver.findElement(By.xpath("//div[4]/div/div/img"));
			paientEthnicity.click();
			String ethnicity = "Guatemalan";
			driver.findElement(By.xpath("//div[.='" + ethnicity + "']")).click();
			
			//Select patient race

			WebElement paientRace = driver.findElement(By.xpath("//fieldset[2]/div/div/div/div[2]/div/div/div[6]/div/div/img"));
			paientRace.click();
			String race = "Alaska Indian";
			driver.findElement(By.xpath("//div[.='" + race + "']")).click();

			//Check declined to specify language checkbox
	
			WebElement declinedLan = driver.findElement(By.name("declinedLanguage"));
			if (declinedLan.isSelected() == false) {
			declinedLan.click();
			}
			
			//Check declined to specify ethnicity checkbox

			WebElement declinedEthinicity = driver.findElement(By.name("declinedEthnicity"));
			if (declinedEthinicity.isSelected() == false) {
				declinedEthinicity.click();
			}

			//Check declined to specify race checkbox

			WebElement declinedRace = driver.findElement(By.name("declinedRace"));
			if (declinedRace.isSelected() == false) {
				declinedRace.click();
			}

			//Select sexual orientation
			
			WebElement patientSexualOrientation = driver.findElement(By.xpath("//fieldset[2]/div/div/div/div/div/div/div[6]/div/div/img"));
			patientSexualOrientation.click();
			String sexualOrientation = "Something else, please describe";
			driver.findElement(By.xpath("//div[.='" + sexualOrientation + "']")).click();
			
			WebElement patientSexualOrientationDescription = driver.findElement(By.xpath("//div[8]/div/input"));
			patientSexualOrientationDescription.sendKeys("Sexual Orientation Description Automation");
			
			//Select gender identity
		
			 WheelInput.ScrollOrigin scrollOrigin = WheelInput.ScrollOrigin.fromViewport(100, 120);
			 new Actions(driver).scrollFromOrigin(scrollOrigin, 0, 220).perform();
			WebElement genderIdentity = driver.findElement(By.xpath("//div[7]/div/div/table/tbody/tr/td[2]/div/div/div/div/div/div/table/tbody/tr/td[2]/div/div/div/img"));
			genderIdentity.click();
			driver.findElement(By.name("Identifies as Male")).click();
			driver.findElement(By.name("Male-to-Female (MTF)/Transgender Female/Trans Woman")).click();
			driver.findElement(By.name("Additional gender category or other, please specify")).click();
			driver.findElement(By.name("Choose Not to disclose")).click();
			driver.findElement(By.name("Additional gender category or other, please specify_Description")).sendKeys("Test gender identity");
			new Actions(driver).sendKeys(Keys.ESCAPE).perform();

			
			// Select address type

			WebElement addressType = driver.findElement(By.xpath("//fieldset[3]/div/div/div/div/div/div/div/div/div/div/div/div/img"));
			addressType.click();
			String addType = "Shipping Address";
			driver.findElement(By.xpath("//div[.='" + addType + "']")).click();
			
			// Enter Address1
			
			WebElement patientAddress1 = driver.findElement(By.name("address1"));
			patientAddress1.sendKeys("16898 California 49");
			
			// Enter Address2
			
			WebElement patientAddress2 = driver.findElement(By.name("address2"));
			patientAddress2.sendKeys("2nd floor");
			
			String patientCountry = "CA";
			WebElement patientCountryCB = driver.findElement(By.xpath("//div/div/div/div/div[3]/div/div/div[2]/div/div/img"));
			patientCountryCB.click();
			if(patientCountry.equals("US")) {
			driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='CA'])[1]/preceding::div[1]")).click();
			}
			if(patientCountry.equals("CA")) {
				driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='US'])[1]/following::div[1]")).click();
			}
			if(patientCountry.equals("Other")) {
				driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='US'])[1]/following::div[2]")).click();
			
			String patientOtherCountry = "India";
			WebElement patientOC = driver.findElement(By.xpath("//div/div/div/div/div[3]/div/div/div[3]/div/div/img"));
			patientOC.click();
			driver.findElement(By.xpath("//*/text()[normalize-space(.)='"+patientOtherCountry+"']/parent::*")).click();
			
			WebElement patientOtherState = driver.findElement(By.xpath("//div/div/div/div/div/div/div/div[2]/div/div/img"));
			patientOtherState.click();
			String otherState = "Other";
			driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Other'])[4]/following::div[19]")).click();
			driver.findElement(By.name("otherState")).sendKeys("TG");
			}
			
			WebElement patientState = driver.findElement(By.xpath("//div/div/div/div/div/div/div/div[2]/div/div/img"));
			patientState.click();
			String state = "British Columbia";
			driver.findElement(By.xpath("//div[.='" + state + "']")).click();
						
			WebElement patientCity = driver.findElement(By.xpath("//div/div/div/div/div[2]/div/div/div[2]/div/div/img"));
			Wait<WebDriver> wait4 = new WebDriverWait(driver, Duration.ofSeconds(2));
			wait4.until(ExpectedConditions.visibilityOf(patientCity));
			patientCity.click();
			String city = "Victoria";
			driver.findElement(By.xpath("//div[.='" + city + "']")).click();
			
			WebElement patientZipcode = driver.findElement(By.xpath("//div/div/div/div/div[2]/div/div/div[3]/div/div/img"));
			patientZipcode.click();
			String zipcode = "V8P1A1";
			driver.findElement(By.xpath("//div[.='" + zipcode + "']")).click();
			
			WebElement patientZipcodeExt = driver.findElement(By.xpath("//div/div/div/div/div[2]/div/div/div[4]/div/input"));
			patientZipcodeExt.sendKeys("5265");
			
			//WebElement patientCountryCode = driver.findElement(By.xpath("//div/div/div/div/div/div/div/div[4]/div/div/img"));
			//patientCountryCode.sendKeys("52605");
			
			WebElement eligibilityCheckbox = driver.findElement(By.xpath("//label[.=' Address Update Not Allowed From Eligibility']"));
			eligibilityCheckbox.click();
			
		/*    String badAddressInput = "Yes";
			WebElement badAddress = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div/div/div/div/div/div[2]/div/div/div/div[2]/div/div[2]/div/div/div/div/div/div[2]/div/div/form/div/div[2]/div/div[1]/div/div/div/div/div/fieldset[3]/div/div/div/div/div/div/div[1]/div/div/div[5]/div[1]/div/img"));
			badAddress.click();
			if(badAddressInput.equals("No")) {
			     	driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='No'])")).click();
			}
			if(badAddressInput.equals("Yes")) {
				driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Yes'][1])")).click();
			}
*/
			WebElement patientHomephone = driver.findElement(By.name("homePhone"));
			patientHomephone.sendKeys("9874563210");
			
			WebElement patientWorkphone = driver.findElement(By.name("workPhone"));
			patientWorkphone.sendKeys("4569871230");
			
			WebElement patientCellphone = driver.findElement(By.name("cellPhone"));
			patientCellphone.sendKeys("7897897898");
			
			WebElement patientOtherphone = driver.findElement(By.name("otherPhone"));
			patientOtherphone.sendKeys("4747474747");
			
			WebElement patientFax = driver.findElement(By.name("fax"));
			patientFax.sendKeys("4564564568");
			
			WebElement patientPager = driver.findElement(By.name("pager"));
			patientPager.sendKeys("1112223332");
			
			WebElement patientEmail = driver.findElement(By.name("email"));
			patientEmail.sendKeys("kkavya@metasolutionsinc.com");
			
			
			
	
		/*	String primarycarePhyIP = "Yan";
		    WebElement primarycarePhysician = driver.findElement(By.name("priCarePhy"));
		    primarycarePhysician.sendKeys(primarycarePhyIP);
		    String selectPrimarycarePhy = "Yan, Rohan";
		    WebElement pp =  driver.findElement(By.xpath("//div[.='" + selectPrimarycarePhy + "']"));
		    pp.click();
						    
			String referringPhyIP = "tara";
			WebElement referringPhysician = driver.findElement(By.name("refPhysician"));
			referringPhysician.sendKeys(referringPhyIP);
			String selectReferringPhy = "Soto, Tara";
			driver.findElement(By.xpath("//div[.='" + selectReferringPhy + "']")).click();
			
		*/
			WebElement pharmacy = driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Pharmacy Name'])[1]/preceding::button[1]"));
		    pharmacy.click();
		     driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Favorite Pharmacy Search'])[1]/preceding::div[1]")).click();
		  
			String signatureonfileInput = "No";
			WebElement signatureOnFile = driver.findElement(By.xpath("//fieldset[5]/div/div/div/div/div/div/div/div/div/img"));
			signatureOnFile.click();
			if(signatureonfileInput.equals("No")) {
			     	driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='No'])[15]")).click();
			}
			if(signatureonfileInput.equals("Yes")) {
				driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Yes'])")).click();
			}
	
			WebElement chiefComplaint = driver.findElement(By.name("chiefComplaint"));
			chiefComplaint.sendKeys("chiefComplaint description of patient");
			
			WebElement signatureDate = driver.findElement(By.name("signatureDate"));
			signatureDate.clear();
			signatureDate.sendKeys("03-30-2025");
			
			WebElement commnicationMail = driver.findElement(By.xpath("//label[.='Mailing Address']"));
			commnicationMail.click();
			
			WebElement commnicationPhone = driver.findElement(By.xpath("//label[.='Phone']"));
			commnicationPhone.click();
			
			WebElement commnicationEmail = driver.findElement(By.xpath("//label[.='Email']"));
			commnicationEmail.click();
			
			String isPatientBillableInput = "No";
			WebElement isPatientBillable = driver.findElement(By.xpath("//fieldset[6]/div/div/div/div/div/div/div/div/div/img"));
			isPatientBillable.click();
			if(isPatientBillableInput.equals("No")) {
			driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='No'])[16]")).click();
            }
			if(isPatientBillableInput.equals("Yes")) {
				driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Yes'])")).click();
	            } 
 		
			String exemptFromReportInput = "No";
			WebElement exemptFromReport = driver.findElement(By.xpath("//fieldset[6]/div/div/div/div[2]/div/div/div/div/div/img"));
			exemptFromReport.click();
			if(exemptFromReportInput.equals("No")) {
				driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='No'])[17]")).click();
			}
			if(exemptFromReportInput.equals("Yes")) {
				driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Yes'])[4]/following::div[16]")).click();
			}
			
			String deathIndicatorInput = "No";
			WebElement deathIndicator = driver.findElement(By.xpath("//fieldset[6]/div/div/div/div[3]/div/div/div/div/div/img"));
			deathIndicator.click();
			if(deathIndicatorInput.equals("No")) {
				driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='No'])[18]")).click();
			}
			if(deathIndicatorInput.equals("Yes")) {
				driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Yes'])[5]/following::div[17]")).click();
			}
		
			WebElement dateOfDeath = driver.findElement(By.name("dateOfDeath"));
			dateOfDeath.sendKeys("10-15-2024");
			

			
            // Upload multiple attachments

			driver.findElement(By.xpath("//button[text()='Attach a file']")).click();

			WebElement attachFile1 = driver.findElement(By.cssSelector("input[name='file0']"));
			attachFile1.sendKeys("C:\\Users\\Kavya\\eclipse-workspace\\ZoomMDAutomation\\src\\res\\sample.pdf");

			//driver.findElement(By.xpath("//img[@alt='AddImage']")).click();

			//WebElement attachFile2 = driver.findElement(By.cssSelector("input[name='file1']"));
			//attachFile2.sendKeys(
			//		"C:\\Users\\Kavya\\eclipse-workspace\\ZoomMDAutomation\\src\\res\\Get_Started_With_Smallpdf.pdf");

			driver.findElement(By.xpath("//button[text()=' Upload ']")).click();

			String uploadfile1 = driver.findElement(By.xpath("//span[.='Uploading File(s)...']")).getText();
			System.out.println(uploadfile1);
			
			// save patient
			//WebElement saveButton = driver.findElement(By.xpath("//button[text()='Save']"));
			//saveButton.click();

			// success message

			WebElement successMessage =	driver.findElement(By.xpath("/html/body/div[38]/div[2]/div[1]/div/div/div/table/tbody/tr[2]/td[2]/div/b/font"));
			System.out.println(successMessage.getText());

			System.out.println("-----Test Passed---------");
			
		
		} catch (Exception e) {
			System.out.println("Exception in create new patient" + e);
	     	String confirmationmessage = "Patient Exists with same Last Name,First Name And Dob .Do u want to continue ";
			WebElement conmessage = driver.findElement(By.xpath("//span[.='Patient Exists with same Last Name,First Name And Dob .Do u want to continue ']"));
			if(conmessage.getText() == confirmationmessage) {
			driver.findElement(By.xpath("//button[text()='Yes']")).click();
			}

		}
	}

	@AfterClass()
	public void postConfig() {
	//driver.quit();

	}

	public static String readExcelData(int rowNum, int cellNum)
			throws IOException, FileNotFoundException, NoSuchElementException {
		String data = "";
		try {
			wb = new HSSFWorkbook(new FileInputStream("/ZoomMDAutomation/src/res/createpatientestdata.xls"));
			row = wb.getSheet("Sheet1").getRow(rowNum);
			if (row != null) {
				cell = row.getCell(cellNum);
				if (cell != null && cell.getCellType() != CellType.BLANK) {
					DataFormatter formatter = new DataFormatter();
					data = formatter.formatCellValue(cell).trim();
				} else if (cell == null) {
				}
			}
		} catch (Exception e) {
			System.out.println("Exception in readStringData " + e.getMessage());
			throw e;
		}
		wb.close();
		return data;
	}
}
