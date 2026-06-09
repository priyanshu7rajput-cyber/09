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

public class newaccount {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		ChromeDriver ds = new ChromeDriver();
		ds.manage().window().maximize();
		ds.get("https://zeronine.ai/");

		ds.findElement(By.xpath("//button[text()='Login']")).click();
		ds.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("priyanshu7rajput@gmail.com");
		ds.findElement(By.xpath("//input[@type='password']")).sendKeys("priyanshu7rajput@gmail.com");
		ds.findElement(By.xpath("//button[text()='Sign In']")).click();

		Thread.sleep(2000);
		new Actions(ds).sendKeys(Keys.ESCAPE).perform();

		WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(10));

		WebElement mastersLink = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//a[@href='/admin/masters/customers']")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", mastersLink);
		
		WebElement addNewBtn = ds.findElement(
			    By.xpath("//button[.//span[text()='Add New']]")
			);
			addNewBtn.click();

		
		// ─── GST ──────────────────────────────────────────────────────────────────────
//		WebElement gst = wait.until(ExpectedConditions.elementToBeClickable(By.id("gstRegNo")));
//		{ gst.click(); gst.clear(); gst.sendKeys("your gst"); }

		// ─── Name ─────────────────────────────────────────────────────────────────────
		WebElement name = wait.until(ExpectedConditions.elementToBeClickable(By.id("name")));
		{ name.click(); name.clear(); name.sendKeys("TEST1"); }

		// ─── Mobile ───────────────────────────────────────────────────────────────────
		WebElement mobile = wait.until(ExpectedConditions.elementToBeClickable(By.id("mobile")));
		{ mobile.click(); mobile.clear(); mobile.sendKeys("9638527410"); }

		// ─── Pan No ───────────────────────────────────────────────────────────────────
		WebElement panNo = wait.until(ExpectedConditions.elementToBeClickable(By.id("panNo")));
		{ panNo.click(); panNo.clear(); panNo.sendKeys(""); }

		// ─── Email ────────────────────────────────────────────────────────────────────
		WebElement email = wait.until(ExpectedConditions.elementToBeClickable(By.id("email")));
		{ email.click(); email.clear(); email.sendKeys("your email"); }

		// ─── Address 1 ────────────────────────────────────────────────────────────────
		WebElement address1 = wait.until(ExpectedConditions.elementToBeClickable(By.id("address1")));
		{ address1.click(); address1.clear(); address1.sendKeys("your address 1"); }

		// ─── Address 2 ────────────────────────────────────────────────────────────────
		WebElement address2 = wait.until(ExpectedConditions.elementToBeClickable(By.id("address2")));
		{ address2.click(); address2.clear(); address2.sendKeys("your address 2"); }

		// ─── Pincode ──────────────────────────────────────────────────────────────────
		WebElement pincode = wait.until(ExpectedConditions.elementToBeClickable(By.id("pincode")));
		{ pincode.click(); pincode.clear(); pincode.sendKeys("your pincode"); }

		// ─── City Dropdown ────────────────────────────────────────────────────────────
		WebElement cityDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='cityId']//input[@role='combobox']")
		));
		{ cityDropdown.click(); cityDropdown.sendKeys("your city"); cityDropdown.sendKeys(Keys.ENTER); }

		// ─── State Dropdown ───────────────────────────────────────────────────────────
		WebElement stateDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='stateId']//input[@role='combobox']")
		));
		{ stateDropdown.click(); stateDropdown.sendKeys("your state"); stateDropdown.sendKeys(Keys.ENTER); }

		// ─── Country Dropdown ─────────────────────────────────────────────────────────
		WebElement countryDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='coId']//input[@role='combobox']")
		));
		{ countryDropdown.click(); countryDropdown.sendKeys("your country"); countryDropdown.sendKeys(Keys.ENTER); }

		// ─── Company Type Dropdown ────────────────────────────────────────────────────
		WebElement companyTypeDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='companyType']//input[@role='combobox']")
		));
		{ companyTypeDropdown.click(); companyTypeDropdown.sendKeys("your type"); companyTypeDropdown.sendKeys(Keys.ENTER); }

		// ─── User Type Dropdown ───────────────────────────────────────────────────────
		WebElement userTypeDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='glGroupId']//input[@role='combobox']")
		));
		{ userTypeDropdown.click(); userTypeDropdown.sendKeys("Sundry Debtors"); userTypeDropdown.sendKeys(Keys.ENTER); }

		// ─── Udhyog Aadhar Number ─────────────────────────────────────────────────────
		WebElement udhyogAadhar = wait.until(ExpectedConditions.elementToBeClickable(By.id("udhyogAadharNumber")));
		{ udhyogAadhar.click(); udhyogAadhar.clear(); udhyogAadhar.sendKeys("your udhyog aadhar"); }

		// ─── Company Dropdown ─────────────────────────────────────────────────────────
		WebElement companyDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='company']//input[@role='combobox']")
		));
		{ companyDropdown.click(); companyDropdown.sendKeys("STRYKER CREATION"); companyDropdown.sendKeys(Keys.ENTER); }

		// ─── Balance ──────────────────────────────────────────────────────────────────
		WebElement balance = wait.until(ExpectedConditions.elementToBeClickable(By.id("balance")));
		{ balance.click(); balance.clear(); balance.sendKeys("your balance"); }

		// ─── Payable Radio Button ─────────────────────────────────────────────────────
		WebElement payableRadio = wait.until(ExpectedConditions.presenceOfElementLocated(
		    By.id("radio-:rca:")
		));
		{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", payableRadio); }

		// ─── Shipping Address Same Checkbox ──────────────────────────────────────────
		WebElement shippingCheckbox = wait.until(ExpectedConditions.presenceOfElementLocated(
		    By.xpath("//span[contains(@class,'chakra-checkbox__label') and contains(text(),'Shipping Address Same')]")
		));
		{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", shippingCheckbox); }

		// ─── Shipping Address 1 ───────────────────────────────────────────────────────
		WebElement shippingAddress1 = wait.until(ExpectedConditions.elementToBeClickable(By.id("shippingAddress1")));
		{ shippingAddress1.click(); shippingAddress1.clear(); shippingAddress1.sendKeys("your shipping address 1"); }

		// ─── Shipping Address 2 ───────────────────────────────────────────────────────
		WebElement shippingAddress2 = wait.until(ExpectedConditions.elementToBeClickable(By.id("shippingAddress2")));
		{ shippingAddress2.click(); shippingAddress2.clear(); shippingAddress2.sendKeys("your shipping address 2"); }

		// ─── Shipping Pincode ─────────────────────────────────────────────────────────
		WebElement shippingPincode = wait.until(ExpectedConditions.elementToBeClickable(By.id("shippingPincode")));
		{ shippingPincode.click(); shippingPincode.clear(); shippingPincode.sendKeys("your shipping pincode"); }

		// ─── Shipping City Dropdown ───────────────────────────────────────────────────
		WebElement shippingCityDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='shippingCityId']//input[@role='combobox']")
		));
		{ shippingCityDropdown.click(); shippingCityDropdown.sendKeys("your shipping city"); shippingCityDropdown.sendKeys(Keys.ENTER); }

		// ─── Shipping State Dropdown ──────────────────────────────────────────────────
		WebElement shippingStateDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='shippingStateId']//input[@role='combobox']")
		));
		{ shippingStateDropdown.click(); shippingStateDropdown.sendKeys("your shipping state"); shippingStateDropdown.sendKeys(Keys.ENTER); }

		// ─── Shipping Country Dropdown ────────────────────────────────────────────────
		WebElement shippingCountryDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='shippingCoId']//input[@role='combobox']")
		));
		{ shippingCountryDropdown.click(); shippingCountryDropdown.sendKeys("your shipping country"); shippingCountryDropdown.sendKeys(Keys.ENTER); }
	}

}
