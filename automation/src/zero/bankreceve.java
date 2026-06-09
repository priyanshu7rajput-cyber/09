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

public class bankreceve {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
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
		
		
		// ─── Bank Link - JavaScript Click ────────────────────────────────────────────
		WebElement bankLink = wait.until(ExpectedConditions.presenceOfElementLocated(
		    By.xpath("//a[@href='/admin/bank']")
		));
		{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", bankLink); }
		
		
		// ─── Receive Button ───────────────────────────────────────────────────────────
		WebElement receiveBtn = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//span[normalize-space(text())='Receive']/ancestor::button")
		));
		{ receiveBtn.click(); }
		
		// ─── Wait for Modal to Open ───────────────────────────────────────────────────
		wait.until(ExpectedConditions.visibilityOfElementLocated(
		    By.xpath("//div[contains(@class,'chakra-modal__body')]")
		));
		Thread.sleep(1000);



		// ─── Daybook Dropdown ─────────────────────────────────────────────────────────
		WebElement daybookDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='daybookId']//input[@role='combobox']")
		));
		{ daybookDropdown.click(); daybookDropdown.sendKeys("hdfc"); daybookDropdown.sendKeys(Keys.ENTER); }

		// ─── Account Dropdown ─────────────────────────────────────────────────────────
		WebElement accountDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='accountId']//input[@role='combobox']")
		));
		{ accountDropdown.click(); accountDropdown.sendKeys("RS"); accountDropdown.sendKeys(Keys.ENTER); }

		// ─── Doc Number ───────────────────────────────────────────────────────────────
		WebElement receivedAmount = wait.until(ExpectedConditions.elementToBeClickable(
			    By.id("receivedAmount")
			));
			{ receivedAmount.click(); receivedAmount.clear(); receivedAmount.sendKeys("101"); }
			
		WebElement docNumber = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("docNumber")
		));
		{ docNumber.click(); docNumber.clear(); docNumber.sendKeys("1"); }

		// ─── Received Amount ──────────────────────────────────────────────────────────


		// ─── Cheque Number ────────────────────────────────────────────────────────────
		WebElement chequeNo = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("chequeNo")
		));
		{ chequeNo.click(); chequeNo.clear(); chequeNo.sendKeys("7894561230"); }



		// ─── Notes ────────────────────────────────────────────────────────────────────
		WebElement notes = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("userNote")
		));
		{ notes.click(); notes.clear(); notes.sendKeys("your notes"); }

		// ─── Create Button ────────────────────────────────────────────────────────────
		WebElement createBtn = wait.until(ExpectedConditions.elementToBeClickable(
		    By.cssSelector("button.css-1cxpyge")
		));
		{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", createBtn); }

	}

}
