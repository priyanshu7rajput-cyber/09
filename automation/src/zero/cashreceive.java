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

public class cashreceive {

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
		
		
		// ─── Step 1: Sidebar mein Cash menu dhundo ────────────────────────────────────
		WebElement cashMenu = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//span[normalize-space(text())='Cash']/ancestor::a")
		));
		{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", cashMenu); }
		
		// ─── Receive Button ───────────────────────────────────────────────────────────
		WebElement receiveBtn = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//span[normalize-space(text())='Receive']/ancestor::button")
		));
		{ receiveBtn.click(); }
		
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(
			    By.xpath("//div[contains(@class,'chakra-modal__body')]")
			));
		WebElement docNumber = wait.until(ExpectedConditions.elementToBeClickable(
			    By.id("docNumber")
			));
			{ docNumber.click(); docNumber.clear(); docNumber.sendKeys("88"); }
			
		// ─── Account Dropdown ─────────────────────────────────────────────────────────
		WebElement accountDropdown = wait.until(ExpectedConditions.elementToBeClickable(
			    By.id("react-select-3-input")
			));
			{ accountDropdown.click(); accountDropdown.sendKeys("PRIYA"); accountDropdown.sendKeys(Keys.ENTER); }
		
			Thread.sleep(2000);
			
			WebElement receivedAmount = wait.until(ExpectedConditions.elementToBeClickable(
				    By.id("receivedAmount")
				));
				{ receivedAmount.click(); receivedAmount.sendKeys("15000"); }

			
		WebElement notes = wait.until(ExpectedConditions.elementToBeClickable(
			    By.id("userNote")
			));
			{ notes.click(); notes.sendKeys("your notes"); }
		

			
			// ─── Create Button ────────────────────────────────────────────────────────────
			WebElement createBtn = wait.until(ExpectedConditions.elementToBeClickable(
			    By.cssSelector("button.css-1cxpyge")
			));
			{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", createBtn); }
			

	}

}
