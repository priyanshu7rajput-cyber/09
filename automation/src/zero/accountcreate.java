package zero;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class accountcreate {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver ds=new ChromeDriver();
		ds.manage().window().maximize();
		ds.get("https://zeronine.ai/");
		ds.getCurrentUrl();
		ds.findElement(By.xpath("//button[text()='Login']")).click();
		ds.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("priyanshu7rajput@gmail.com");
		ds.findElement(By.xpath("//input[@type='password']")).sendKeys("priyanshu7rajput@gmail.com");
		ds.findElement(By.xpath("//button[text()='Sign In']")).click();
		
		Thread.sleep(2500);
		Actions act = new Actions(ds);
		act.sendKeys(Keys.ESCAPE).perform();
		WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(10));
		
		// ─── Masters Link Click ───────────────────────────────────────────────────────
		WebElement mastersLink = wait.until(ExpectedConditions.presenceOfElementLocated(
		    By.xpath("//a[@href='/admin/masters/customers']")
		));
		{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", mastersLink); }
		
		// ─── Add New Button ───────────────────────────────────────────────────────────
		WebElement addNewBtn = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//span[normalize-space(text())='Add New']/ancestor::button")
		));
		{ addNewBtn.click(); }
		
		
		// ─── Wait for Modal to Open ───────────────────────────────────────────────────
		wait.until(ExpectedConditions.visibilityOfElementLocated(
		    By.xpath("//div[contains(@class,'chakra-modal__body')]")
		));
		Thread.sleep(1000);

		// ─── GST ──────────────────────────────────────────────────────────────────────
		WebElement gst = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("gstRegNo")
		));
		{ gst.click(); gst.clear(); gst.sendKeys(""); }

		// ─── Name ─────────────────────────────────────────────────────────────────────
		WebElement name = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("name")
		));
		{ name.click(); name.clear(); name.sendKeys("PRIYANSHU"); }

		// ─── Mobile ───────────────────────────────────────────────────────────────────
		WebElement mobile = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("mobile")
		));
		{ mobile.click(); mobile.clear(); mobile.sendKeys("9824075260"); }

		// ─── Pan No ───────────────────────────────────────────────────────────────────
		WebElement panNo = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("panNo")
		));
		{ panNo.click(); panNo.clear(); panNo.sendKeys("TYUIO1357M"); }

		// ─── Email ────────────────────────────────────────────────────────────────────
		WebElement email = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("email")
		));
		{ email.click(); email.clear(); email.sendKeys("pr469810@gmail.com"); }

		// ─── Address 1 ────────────────────────────────────────────────────────────────
		WebElement address1 = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("address1")
		));
		{ address1.click(); address1.clear(); address1.sendKeys("Flat 302, Shree Residency"); }

		// ─── Address 2 ────────────────────────────────────────────────────────────────
		WebElement address2 = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("address2")
		));
		{ address2.click(); address2.clear(); address2.sendKeys("Near Lake View Garden"); }

		// ─── Pincode ──────────────────────────────────────────────────────────────────
		WebElement pincode = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("pincode")
		));
		{ pincode.click(); pincode.clear(); pincode.sendKeys("395009"); }

		// ─── City Dropdown ────────────────────────────────────────────────────────────
		WebElement cityDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='cityId']//input[@role='combobox']")
		));
		{ cityDropdown.click(); cityDropdown.sendKeys("Surat"); cityDropdown.sendKeys(Keys.ENTER); }

		// ─── State Dropdown ───────────────────────────────────────────────────────────
//		WebElement stateDropdown = wait.until(ExpectedConditions.elementToBeClickable(
//		    By.xpath("//div[@id='stateId']//input[@role='combobox']")
//		));
//		{ stateDropdown.click(); stateDropdown.sendKeys("your state"); stateDropdown.sendKeys(Keys.ENTER); }
//
//		// ─── Country Dropdown ─────────────────────────────────────────────────────────
//		WebElement countryDropdown = wait.until(ExpectedConditions.elementToBeClickable(
//		    By.xpath("//div[@id='coId']//input[@role='combobox']")
//		));
//		{ countryDropdown.click(); countryDropdown.sendKeys("your country"); countryDropdown.sendKeys(Keys.ENTER); }

		// ─── Company Type Dropdown ────────────────────────────────────────────────────
		WebElement companyTypeDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='companyType']//input[@role='combobox']")
		));
		{ companyTypeDropdown.click(); companyTypeDropdown.sendKeys("INDIVIDUAL"); companyTypeDropdown.sendKeys(Keys.ENTER); }

		// ─── User Type Dropdown ───────────────────────────────────────────────────────
		WebElement userTypeDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='glGroupId']//input[@role='combobox']")
		));
		{ userTypeDropdown.click(); userTypeDropdown.sendKeys("Sundry Debtors"); userTypeDropdown.sendKeys(Keys.ENTER); }

		// ─── Udhyog Aadhar Number ─────────────────────────────────────────────────────
		WebElement udhyogAadhar = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("udhyogAadharNumber")
		));
		{ udhyogAadhar.click(); udhyogAadhar.clear(); udhyogAadhar.sendKeys("UDYAM-DL-10-0098765"); }

		// ─── Company Dropdown ─────────────────────────────────────────────────────────
		WebElement companyDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='company']//input[@role='combobox']")
		));
		{ companyDropdown.click(); companyDropdown.sendKeys("SSWEB CREATION"); companyDropdown.sendKeys(Keys.ENTER); }

		// ─── Balance ──────────────────────────────────────────────────────────────────
		WebElement balance = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("balance")
		));
		{ balance.click(); balance.clear(); balance.sendKeys("5000"); }

		// ─── Payable Radio Button ─────────────────────────────────────────────────────
		WebElement payableRadio = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("radio-:r48:")
		));
		{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", payableRadio); }

		// ─── Shipping Address Same Checkbox ──────────────────────────────────────────
		WebElement shippingCheckbox = wait.until(ExpectedConditions.presenceOfElementLocated(
		    By.xpath("//span[contains(@class,'chakra-checkbox__label') and contains(text(),'Shipping Address Same')]")
		));
		{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", shippingCheckbox); }

		// ─── Shipping Address 1 ───────────────────────────────────────────────────────
		WebElement shippingAddress1 = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("shippingAddress1")
		));
		{ shippingAddress1.click(); shippingAddress1.clear(); shippingAddress1.sendKeys("Shop No. 12, Krishna Commercial Complex"); }

		// ─── Shipping Address 2 ───────────────────────────────────────────────────────
		WebElement shippingAddress2 = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("shippingAddress2")
		));
		{ shippingAddress2.click(); shippingAddress2.clear(); shippingAddress2.sendKeys("Station Road"); }

		// ─── Shipping Pincode ─────────────────────────────────────────────────────────
		WebElement shippingPincode = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("shippingPincode")
		));
		{ shippingPincode.click(); shippingPincode.clear(); shippingPincode.sendKeys("396191"); }

		// ─── Shipping City Dropdown ───────────────────────────────────────────────────
		WebElement shippingCityDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='shippingCityId']//input[@role='combobox']")
		));
		{ shippingCityDropdown.click(); shippingCityDropdown.sendKeys("Vapi"); shippingCityDropdown.sendKeys(Keys.ENTER); }
		
		// ─── Next Button ──────────────────────────────────────────────────────────────
		WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//button[contains(text(),'Next')]")
		));
		{ nextBtn.click(); }
		
		
		// ─── Service Tax No ───────────────────────────────────────────────────────────
		WebElement serviceTaxNo = wait.until(ExpectedConditions.elementToBeClickable(By.id("serviceTaxNo")));
		{ serviceTaxNo.click(); serviceTaxNo.clear(); serviceTaxNo.sendKeys("STX1234567"); }

		// ─── Service Tax Date ─────────────────────────────────────────────────────────
		WebElement serviceTaxDate = wait.until(ExpectedConditions.elementToBeClickable(By.id("serviceTaxDate")));
		{ serviceTaxDate.click(); serviceTaxDate.clear(); serviceTaxDate.sendKeys("04/23/2026"); }

		// ─── MSME Type Dropdown ───────────────────────────────────────────────────────
		WebElement msmeType = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='msmeType']//input[@role='combobox']")));
		{ msmeType.click(); msmeType.sendKeys("Micro"); msmeType.sendKeys(Keys.ENTER); }

		// ─── Business Type Dropdown ───────────────────────────────────────────────────
		WebElement businessType = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='businessType']//input[@role='combobox']")));
		{ businessType.click(); businessType.sendKeys("Retail"); businessType.sendKeys(Keys.ENTER); }

		// ─── TDS Applicable Toggle ────────────────────────────────────────────────────
		WebElement tdsApplicable = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("tdsApplicable")));
		{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", tdsApplicable); }

		// ─── TDS Account Dropdown ─────────────────────────────────────────────────────
		WebElement tdsAccount = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='tdsAccountId']//input[@role='combobox']")));
		{ tdsAccount.click(); tdsAccount.sendKeys("TDS Payable"); tdsAccount.sendKeys(Keys.ENTER); }

		// ─── TDS Limit ────────────────────────────────────────────────────────────────
		WebElement tdsLimit = wait.until(ExpectedConditions.elementToBeClickable(By.id("tdsLimit")));
		{ tdsLimit.click(); tdsLimit.clear(); tdsLimit.sendKeys("50000"); }

		// ─── TDS Rate ─────────────────────────────────────────────────────────────────
		WebElement tdsRate = wait.until(ExpectedConditions.elementToBeClickable(By.id("tdsRate")));
		{ tdsRate.click(); tdsRate.clear(); tdsRate.sendKeys("10"); }

		// ─── TDS Nature of Payment ────────────────────────────────────────────────────
		WebElement tdsNatureOfPayment = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//label[contains(text(),'TDS Nature of Payment')]/following-sibling::input")));
		{ tdsNatureOfPayment.click(); tdsNatureOfPayment.clear(); tdsNatureOfPayment.sendKeys("Professional Fees"); }

		// ─── Interest Rate ────────────────────────────────────────────────────────────
		WebElement interestRate = wait.until(ExpectedConditions.elementToBeClickable(By.id("interestRate")));
		{ interestRate.click(); interestRate.clear(); interestRate.sendKeys("12"); }

		// ─── Compound Method Dropdown ─────────────────────────────────────────────────
		WebElement compoundMethod = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='compoundMethod']//input[@role='combobox']")));
		{ compoundMethod.click(); compoundMethod.sendKeys("Monthly"); compoundMethod.sendKeys(Keys.ENTER); }

		// ─── Compound Days ────────────────────────────────────────────────────────────
		WebElement compoundDays = wait.until(ExpectedConditions.elementToBeClickable(By.id("compoundDays")));
		{ compoundDays.click(); compoundDays.clear(); compoundDays.sendKeys("30"); }
		
		
		WebElement nextBtn1 = wait.until(ExpectedConditions.elementToBeClickable(
			    By.xpath("//button[contains(text(),'Next')]")
			));
			{ nextBtn1.click(); }
			
			
			
			// ─── Blood Group Dropdown ─────────────────────────────────────────────────────
			WebElement bloodGroup = wait.until(ExpectedConditions.elementToBeClickable(
			    By.xpath("//div[@id='bloodGroup']//input[@role='combobox']")
			));
			{ bloodGroup.click(); bloodGroup.sendKeys("A+"); bloodGroup.sendKeys(Keys.ENTER); }

			// ─── Birth Date ───────────────────────────────────────────────────────────────
			WebElement birthDate = wait.until(ExpectedConditions.elementToBeClickable(By.id("birthDate")));
			{ birthDate.click(); birthDate.clear(); birthDate.sendKeys("07/07/2003"); }

			// ─── Marital Status Toggle ────────────────────────────────────────────────────
			WebElement maritalStatus = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("maritalStatus")));
			{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", maritalStatus); }

			// ─── Anniversary Date ─────────────────────────────────────────────────────────
			WebElement anniversaryDate = wait.until(ExpectedConditions.elementToBeClickable(By.id("anniversaryDate")));
			{ anniversaryDate.click(); anniversaryDate.clear(); anniversaryDate.sendKeys("07/07/2003"); }

			// ─── Broker Dropdown ──────────────────────────────────────────────────────────
//			WebElement brokerDropdown = wait.until(ExpectedConditions.elementToBeClickable(
//			    By.xpath("//div[@id='brokerId']//input[@role='combobox']")
//			));
//			{ brokerDropdown.click(); brokerDropdown.sendKeys("ABC Broker"); brokerDropdown.sendKeys(Keys.ENTER); }
//
//			// ─── Transport Dropdown ───────────────────────────────────────────────────────
//			WebElement transportDropdown = wait.until(ExpectedConditions.elementToBeClickable(
//			    By.xpath("//div[@id='transportId']//input[@role='combobox']")
//			));
//			{ transportDropdown.click(); transportDropdown.sendKeys("VRL Logistics"); transportDropdown.sendKeys(Keys.ENTER); }
//
//			// ─── Bank Dropdown ────────────────────────────────────────────────────────────
//			WebElement bankDropdown = wait.until(ExpectedConditions.elementToBeClickable(
//			    By.xpath("//div[@id='bankId']//input[@role='combobox']")
//			));
//			{ bankDropdown.click(); bankDropdown.sendKeys("HDFC Bank"); bankDropdown.sendKeys(Keys.ENTER); }
//
//			// ─── Sales Representative Dropdown ───────────────────────────────────────────
//			WebElement salesRepDropdown = wait.until(ExpectedConditions.elementToBeClickable(
//			    By.xpath("//div[@id='salesRepresentativeId']//input[@role='combobox']")
//			));
//			{ salesRepDropdown.click(); salesRepDropdown.sendKeys("Rahul Sharma"); salesRepDropdown.sendKeys(Keys.ENTER); }
//
//			// ─── Haste Dropdown ───────────────────────────────────────────────────────────
//			WebElement hasteDropdown = wait.until(ExpectedConditions.elementToBeClickable(
//			    By.xpath("//div[@id='hasteId']//input[@role='combobox']")
//			));
//			{ hasteDropdown.click(); hasteDropdown.sendKeys("Normal"); hasteDropdown.sendKeys(Keys.ENTER); }

			// ─── Notes ────────────────────────────────────────────────────────────────────
			WebElement notes = wait.until(ExpectedConditions.elementToBeClickable(By.id("notes")));
			{ notes.click(); notes.clear(); notes.sendKeys("Test entry for automation"); }

			// ─── Notes 1 ──────────────────────────────────────────────────────────────────
			WebElement notes1 = wait.until(ExpectedConditions.elementToBeClickable(By.id("notes1")));
			{ notes1.click(); notes1.clear(); notes1.sendKeys("Secondary note data"); }

			// ─── Notes 2 ──────────────────────────────────────────────────────────────────
			WebElement notes2 = wait.until(ExpectedConditions.elementToBeClickable(By.id("notes2")));
			{ notes2.click(); notes2.clear(); notes2.sendKeys("Additional remarks"); }


			WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(
				    By.xpath("//button[contains(.,'Save & Finish')]")
				));
				((JavascriptExecutor) ds).executeScript("arguments[0].click();", saveBtn);
				
	}

}
