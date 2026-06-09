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

public class journal {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		// ─── Journal Vouchers Link Click ──────────────────────────────────────────────
		
		ChromeDriver ds=new ChromeDriver();
		ds.manage().window().maximize();
		ds.get("https://zeronine.ai/");
		ds.getCurrentUrl();
		ds.findElement(By.xpath("//button[text()='Login']")).click();
		ds.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("priyanshu7rajput@gmail.com");
		ds.findElement(By.xpath("//input[@type='password']")).sendKeys("priyanshu7rajput@gmail.com");
		ds.findElement(By.xpath("//button[text()='Sign In']")).click();
		
		Thread.sleep(2000);
		Actions act = new Actions(ds);
		act.sendKeys(Keys.ESCAPE).perform();
		WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(10));
		WebElement journalVouchersLink = wait.until(ExpectedConditions.presenceOfElementLocated(
		    By.xpath("//a[@href='/admin/journal-vouchers']")
		));
		{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", journalVouchersLink); }
		
		// ─── Add New Button ───────────────────────────────────────────────────────────
		// Wait for overlay (important for your app)
		wait.until(ExpectedConditions.invisibilityOfElementLocated(
		    By.cssSelector(".chakra-modal__content-container")));

		// Wait for button
		WebElement addNewBtn = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//button[.//span[normalize-space()='Add New']]")
		));

		// Scroll to element
		((JavascriptExecutor) ds).executeScript(
		    "arguments[0].scrollIntoView({block:'center'});", addNewBtn);

		// Click
		addNewBtn.click();
		
//		
//		// ─── Wait for Modal to Open ───────────────────────────────────────────────────
//		wait.until(ExpectedConditions.visibilityOfElementLocated(
//		    By.xpath("//div[contains(@class,'chakra-modal__body')]")
//		));
//		Thread.sleep(1000);
//
//
//
//		// ─── Daybook Dropdown ─────────────────────────────────────────────────────────
//		WebElement daybookDropdown = wait.until(ExpectedConditions.elementToBeClickable(
//		    By.xpath("//div[@id='daybookId']//input[@role='combobox']")
//		));
//		{ daybookDropdown.click(); daybookDropdown.sendKeys("JOURNAL VOUCHER"); daybookDropdown.sendKeys(Keys.ENTER); }
//
//		// ─── Account Dropdown ─────────────────────────────────────────────────────────
//		WebElement accountDropdown = wait.until(ExpectedConditions.elementToBeClickable(
//		    By.xpath("//div[@id='account']//input[@role='combobox']")
//		));
//		{ accountDropdown.click(); accountDropdown.sendKeys("RS"); accountDropdown.sendKeys(Keys.ENTER); }
//
//		// ─── Amount ───────────────────────────────────────────────────────────────────
//		WebElement amount = wait.until(ExpectedConditions.elementToBeClickable(
//		    By.xpath("//input[@type='number' and @placeholder='0.00']")
//		));
//		{ amount.click(); amount.clear(); amount.sendKeys("100"); }
//
//		// ─── Debit/Credit Select ──────────────────────────────────────────────────────
//		WebElement debitCreditSelect = wait.until(ExpectedConditions.elementToBeClickable(
//		    By.xpath("//select[contains(@class,'chakra-select')]")
//		));
//		{ new org.openqa.selenium.support.ui.Select(debitCreditSelect).selectByVisibleText("Debit"); }
//
//		// ─── Add Account Button ───────────────────────────────────────────────────────
//		WebElement addAccountBtn = wait.until(ExpectedConditions.elementToBeClickable(
//		    By.xpath("//button[contains(.,'RS')]")
//		));
//		{ addAccountBtn.click(); }
//
//		// ─── Notes ────────────────────────────────────────────────────────────────────
//		WebElement notes = wait.until(ExpectedConditions.elementToBeClickable(
//		    By.name("notes")
//		));
//		{ notes.click(); notes.clear(); notes.sendKeys("your notes"); }
	}

}
