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

public class transport {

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
		
		
		// ─── Transport Tab Button ─────────────────────────────────────────────────────
		WebElement transportTab = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//button[@data-tab='transport']")
		));
		{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", transportTab); }
		
		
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
		{ name.click(); name.clear(); name.sendKeys("ABC Transport"); }

		// ─── Mode Dropdown ────────────────────────────────────────────────────────────
		WebElement modeDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='mode']//input[@role='combobox']")
		));
		{ modeDropdown.click(); modeDropdown.sendKeys("ROAD"); modeDropdown.sendKeys(Keys.ENTER); }

		// ─── GST No ───────────────────────────────────────────────────────────────────
		WebElement gst = wait.until(ExpectedConditions.elementToBeClickable(By.id("gst")));
		{ gst.click(); gst.clear(); gst.sendKeys(""); }

		// ─── Email ────────────────────────────────────────────────────────────────────
		WebElement email = wait.until(ExpectedConditions.elementToBeClickable(By.id("email")));
		{ email.click(); email.clear(); email.sendKeys("transport@gmail.com"); }

		// ─── Mobile ───────────────────────────────────────────────────────────────────
		WebElement mobile = wait.until(ExpectedConditions.elementToBeClickable(By.id("mobile")));
		{ mobile.click(); mobile.clear(); mobile.sendKeys("9876543210"); }

		// ─── Company Dropdown ─────────────────────────────────────────────────────────
		WebElement companyDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='company']//input[@role='combobox']")
		));
		{ companyDropdown.click(); companyDropdown.sendKeys("TOY"); companyDropdown.sendKeys(Keys.ENTER); }
		
		// ─── Save & Finish Button ─────────────────────────────────────────────────────
		WebElement saveFinishBtn = wait.until(ExpectedConditions.elementToBeClickable(
		    By.cssSelector("button.css-1vqc79u")
		));
		{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", saveFinishBtn); }
		
		
		
		Thread.sleep(10000);
		// ─── Driver Tab Button ────────────────────────────────────────────────────────
		WebElement driverTab = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//button[@data-tab='driver']")
		));
		{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", driverTab); }
		
		
		// ─── Add New Button ───────────────────────────────────────────────────────────
		WebElement addNewBtn1 = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//span[normalize-space(text())='Add New']/ancestor::button")
		));
		{ addNewBtn1.click(); }
		
		// ─── Wait for Modal to Open ───────────────────────────────────────────────────
		wait.until(ExpectedConditions.visibilityOfElementLocated(
		    By.xpath("//div[contains(@class,'chakra-modal__body')]")
		));
		Thread.sleep(1000);

		// ─── Name ─────────────────────────────────────────────────────────────────────
		WebElement name1 = wait.until(ExpectedConditions.elementToBeClickable(By.id("name")));
		{ name1.click(); name1.clear(); name1.sendKeys("ABC 1"); }

		// ─── Company Dropdown ─────────────────────────────────────────────────────────
		WebElement companyDropdown1 = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='company']//input[@role='combobox']")
		));
		{ companyDropdown1.click(); companyDropdown1.sendKeys("TOY"); companyDropdown1.sendKeys(Keys.ENTER); }
		
		
		// ─── Save & Finish Button ─────────────────────────────────────────────────────
		WebElement saveFinishBtn1 = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//button[normalize-space()='Save & Finish']")
		));
		((JavascriptExecutor) ds).executeScript( "arguments[0].click();", saveFinishBtn1);
		
		Thread.sleep(8000);
		// ─── Vehicle Tab Button ───────────────────────────────────────────────────────
		WebElement vehicleTab = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//button[@data-tab='vehicle']")
		));
		{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", vehicleTab); }
		
		// ─── Add New Button ───────────────────────────────────────────────────────────
		WebElement addNewBtn2 = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//span[normalize-space(text())='Add New']/ancestor::button")
		));
		{ addNewBtn2.click(); }
		
		// ─── Wait for Modal to Open ───────────────────────────────────────────────────
		wait.until(ExpectedConditions.visibilityOfElementLocated(
		    By.xpath("//div[contains(@class,'chakra-modal__body')]")
		));
		Thread.sleep(1000);

		// ─── Name ─────────────────────────────────────────────────────────────────────
		WebElement name2 = wait.until(ExpectedConditions.elementToBeClickable(By.id("name")));
		{ name2.click(); name2.clear(); name2.sendKeys("BharatBenz Truck"); }

		// ─── Vehicle No ───────────────────────────────────────────────────────────────
		WebElement vehicleNo = wait.until(ExpectedConditions.elementToBeClickable(By.id("vehicleNo")));
		{ vehicleNo.click(); vehicleNo.clear(); vehicleNo.sendKeys("GJ01XY9087"); }

		// ─── Company Dropdown ─────────────────────────────────────────────────────────
		WebElement companyDropdown2 = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='company']//input[@role='combobox']")
		));
		{ companyDropdown2.click(); companyDropdown2.sendKeys("TOY"); companyDropdown2.sendKeys(Keys.ENTER); }
		
		// ─── Save & Finish Button ─────────────────────────────────────────────────────
		WebElement saveFinishBtn2 = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//button[contains(@class,'css-1j15ea5') and contains(.,'Save') and contains(.,'Finish')]")
		));
		{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", saveFinishBtn2); }
		
		
	}

}
