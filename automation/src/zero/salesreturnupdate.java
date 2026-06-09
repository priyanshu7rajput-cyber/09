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

public class salesreturnupdate {

	public static void main(String[] args) throws InterruptedException {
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
		WebElement salesBtn = wait.until(ExpectedConditions.elementToBeClickable(
			    By.xpath("//span[normalize-space(text())='Sales']/ancestor::button")
			));
			{ salesBtn.click(); }

			// ─── Step 2: Wait for Submenu ─────────────────────────────────────────────────
			Thread.sleep(2000);

			// ─── Step 3: Return Link Click ────────────────────────────────────────────────
			WebElement returnLink = wait.until(ExpectedConditions.elementToBeClickable(
			    By.xpath("//a[@href='/admin/sales/return']")
			));
			{ returnLink.click(); }
			
			WebElement editBtn = wait.until(ExpectedConditions.elementToBeClickable(
				    By.xpath("//button[@aria-label='Edit']")
				));
				{ editBtn.click(); }
	
				
				
				WebElement docNo = wait.until(ExpectedConditions.elementToBeClickable(
					    By.id("docno")
					));
					{ docNo.click(); docNo.sendKeys("1"); }
					
				WebElement transactionDate = wait.until(ExpectedConditions.elementToBeClickable(
					    By.id("transactionAt")
					));
				
					{ transactionDate.click(); transactionDate.sendKeys("05/21/2026"); }
				WebElement accountDropdown = wait.until(ExpectedConditions.elementToBeClickable(
					    By.id("react-select-3-input")
					));
					{ accountDropdown.click(); accountDropdown.sendKeys("ROYAL"); accountDropdown.sendKeys(Keys.ENTER); }
				WebElement originalBillNo = wait.until(ExpectedConditions.elementToBeClickable(
					    By.id("originalBillNo")
					));
					{ originalBillNo.click(); originalBillNo.sendKeys("888"); }
						
					// ─── Item Dropdown (Table Row) ────────────────────────────────────────────────
					WebElement itemDropdown = wait.until(ExpectedConditions.elementToBeClickable(
					    By.id("react-select-6-input")
					));
					{ itemDropdown.click(); itemDropdown.sendKeys("REDMI"); itemDropdown.sendKeys(Keys.ENTER); }
					
					
					
					Thread.sleep(1000);	
				
				WebElement checkbox = wait.until(ExpectedConditions.presenceOfElementLocated(
					    By.xpath("//span[contains(@class,'chakra-checkbox__control')]")
					));
					{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox); }

					// ─── Step 2: Wait for button to enable ───────────────────────────────────────
				Thread.sleep(1000);

					// ─── Step 3: Add Serial Numbers Button - JavaScript Click ─────────────────────
				WebElement addSerialBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
				    By.cssSelector("button.css-1hdf8kt")
				));
				{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", addSerialBtn); }	
				
				
				// ─── Update Button ────────────────────────────────────────────────────────────
				WebElement updateBtn = wait.until(ExpectedConditions.elementToBeClickable(
				    By.xpath("//button[normalize-space(text())='Update']")
				));
				{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", updateBtn); }
	}

}
