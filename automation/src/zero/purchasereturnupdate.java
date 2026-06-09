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

public class purchasereturnupdate {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver ds=new ChromeDriver();
		ds.manage().window().maximize();
		ds.get("http://localhost:3000/");
		ds.getCurrentUrl();
		ds.findElement(By.xpath("//button[text()='Login']")).click();
		ds.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("priyanshu7rajput@gmail.com");
		ds.findElement(By.xpath("//input[@type='password']")).sendKeys("priyanshu7rajput@gmail.com");
		ds.findElement(By.xpath("//button[text()='Sign In']")).click();
		
		Thread.sleep(2000);
		Actions act = new Actions(ds);
		act.sendKeys(Keys.ESCAPE).perform();
		WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(10));
		WebElement purchaseBtn = wait.until(ExpectedConditions.elementToBeClickable(
			    By.xpath("//span[normalize-space(text())='Purchase']/ancestor::button")
			));
			{ purchaseBtn.click(); }

			// ─── Step 2: Wait for Submenu ─────────────────────────────────────────────────
		Thread.sleep(1000);

			// ─── Step 3: Purchase Return Link Click ───────────────────────────────────────
		WebElement purchaseReturnLink = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//a[@href='/admin/purchase/return']")
		));
		{ purchaseReturnLink.click(); }
		
		Thread.sleep(1000);
		
		
		WebElement editBtn = wait.until(ExpectedConditions.elementToBeClickable(
			    By.xpath("//button[@aria-label='Edit']")
			));
			{ editBtn.click(); }
			
			
			
			Thread.sleep(6);
			// ─── Daybook Dropdown ─────────────────────────────────────────────────────────
			WebElement daybookDropdown = wait.until(ExpectedConditions.elementToBeClickable(
			    By.id("react-select-2-input")
			));
			{ daybookDropdown.click(); daybookDropdown.sendKeys("PURCHASE RETURN"); daybookDropdown.sendKeys(Keys.ENTER); }

			WebElement transactionDate = wait.until(ExpectedConditions.elementToBeClickable(
			    By.id("transactionAt")
			));
			{ transactionDate.click(); transactionDate.sendKeys("05/21/2026"); }
			
			
			Thread.sleep(2000);

			// ─── Account Dropdown ─────────────────────────────────────────────────────────
			WebElement accountDropdown = wait.until(ExpectedConditions.elementToBeClickable(
			    By.id("react-select-3-input")
			));
			{ accountDropdown.click(); accountDropdown.sendKeys("ROYAL"); accountDropdown.sendKeys(Keys.ENTER); }

			// ─── Party Bill No ────────────────────────────────────────────────────────────
			WebElement partyNo = wait.until(ExpectedConditions.elementToBeClickable(
			    By.id("partyNo")
			));
			{ partyNo.click(); partyNo.sendKeys("777"); }

			// ─── Party Bill Date ──────────────────────────────────────────────────────────


			// ─── Original Bill No ─────────────────────────────────────────────────────────
			WebElement originalBillNo = wait.until(ExpectedConditions.elementToBeClickable(
			    By.id("originalBillNo")
			));
			{ originalBillNo.click(); originalBillNo.sendKeys("777"); }

			WebElement itemDropdown = wait.until(ExpectedConditions.elementToBeClickable(
				    By.id("react-select-7-input")
				));
				{ itemDropdown.click(); itemDropdown.sendKeys("REDMI"); itemDropdown.sendKeys(Keys.ENTER); }
				
				Thread.sleep(1000);
				
				// ─── Checkbox Click ───────────────────────────────────────────────────────────
				WebElement checkbox = wait.until(ExpectedConditions.presenceOfElementLocated(
				    By.xpath("//td//span[contains(@class,'chakra-checkbox__control')]")
				));
				{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox); }
				
				Thread.sleep(1000);
				// ─── Add Serial Numbers Button ────────────────────────────────────────────────
				WebElement addSerialBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
				    By.cssSelector("button.css-1hdf8kt")
				));
				{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", addSerialBtn); }
				
				Thread.sleep(1000);
				
				// ─── Update Button ────────────────────────────────────────────────────────────
				WebElement updateBtn = wait.until(ExpectedConditions.elementToBeClickable(
				    By.cssSelector("button.css-16cbcx1")
				));
				{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", updateBtn); }
				
				WebElement noBtn = wait.until(ExpectedConditions.elementToBeClickable(
					    By.cssSelector("button.swal2-cancel")
					));
					{ noBtn.click(); }
					
			
				
		
	}

}
