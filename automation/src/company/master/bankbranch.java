package company.master;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class bankbranch {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver ds = new ChromeDriver();

		ds.manage().window().maximize();

		WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(20));

		Actions action = new Actions(ds);

		// OPEN WEBSITE

		ds.get("https://zeronine.ai/");

		// LOGIN

		ds.findElement(By.xpath("//button[text()='Login']")).click();

		ds.findElement(By.xpath("//input[@placeholder='Email']"))
				.sendKeys("priyanshu7rajput@gmail.com");

		ds.findElement(By.xpath("//input[@type='password']"))
				.sendKeys("priyanshu7rajput@gmail.com");

		ds.findElement(By.xpath("//button[text()='Sign In']")).click();

		Thread.sleep(4000);
		action.sendKeys(Keys.ESCAPE).perform();
		action.sendKeys(Keys.ESCAPE).perform();
		action.sendKeys(Keys.ESCAPE).perform();
		action.sendKeys(Keys.ESCAPE).perform();
		action.sendKeys(Keys.ESCAPE).perform();

		// ─── Masters Link Click ───────────────────────────────────────────────────────
		WebElement mastersLink = wait.until(ExpectedConditions.presenceOfElementLocated(
		    By.xpath("//a[@href='/admin/masters/customers']")
		));
		{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", mastersLink); }
		
		// ─── Bank Branch Tab Button ───────────────────────────────────────────────────
		WebElement bankBranchTab = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//button[@data-tab='bankbranch']")
		));
		{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", bankBranchTab); }
		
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

		// ─── Name ─────────────────────────────────────────────────────────────────────
		WebElement name = wait.until(ExpectedConditions.elementToBeClickable(By.id("name")));
		{ name.click(); name.clear(); name.sendKeys("Test Bank 1023"); }

		// ─── IFSC ─────────────────────────────────────────────────────────────────────
		WebElement ifsc = wait.until(ExpectedConditions.elementToBeClickable(By.id("ifsc")));
		{ ifsc.click(); ifsc.clear(); ifsc.sendKeys("SBIN0004521"); }

		// ─── Area Dropdown ────────────────────────────────────────────────────────────
		WebElement areaDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='arId']//input[@role='combobox']")
		));
		{ areaDropdown.click(); areaDropdown.sendKeys("Surat"); areaDropdown.sendKeys(Keys.ENTER); }

		// ─── Address ──────────────────────────────────────────────────────────────────
		WebElement address = wait.until(ExpectedConditions.elementToBeClickable(By.id("address")));
		{ address.click(); address.clear(); address.sendKeys("Ring Road, Surat"); }

		// ─── Pincode ──────────────────────────────────────────────────────────────────
		WebElement pincode = wait.until(ExpectedConditions.elementToBeClickable(By.id("pincode")));
		{ pincode.click(); pincode.clear(); pincode.sendKeys("395002"); }

		// ─── Landline ─────────────────────────────────────────────────────────────────
		WebElement landline = wait.until(ExpectedConditions.elementToBeClickable(By.id("landline")));
		{ landline.click(); landline.clear(); landline.sendKeys("0261456789"); }

		// ─── Mobile ───────────────────────────────────────────────────────────────────
		WebElement mobile = wait.until(ExpectedConditions.elementToBeClickable(By.id("mobile")));
		{ mobile.click(); mobile.clear(); mobile.sendKeys("9876543210"); }

		// ─── Email ────────────────────────────────────────────────────────────────────
		WebElement email = wait.until(ExpectedConditions.elementToBeClickable(By.id("email")));
		{ email.click(); email.clear(); email.sendKeys("testbank1023@gmail.com"); }

		// ─── Contact Person ───────────────────────────────────────────────────────────
		WebElement contactPerson = wait.until(ExpectedConditions.elementToBeClickable(By.id("contactPerson")));
		{ contactPerson.click(); contactPerson.clear(); contactPerson.sendKeys("Rahul Sharma"); }

		// ─── Company Dropdown ─────────────────────────────────────────────────────────
		WebElement companyDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='company']//input[@role='combobox']")
		));
		{ companyDropdown.click(); companyDropdown.sendKeys("STRYKER CREATION"); companyDropdown.sendKeys(Keys.ENTER); }

		// ─── Save & Finish Button Click ───────────────────────────────────────────────
		WebElement saveFinishBtn = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//button[contains(.,'Save & Finish')]")
		));
		saveFinishBtn.click();
	}

}
