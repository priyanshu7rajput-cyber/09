package company;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class deletecompany {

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
		

		// ─── Profile / Company Card Click ──────────────────────────────────────────────
		WebElement profileCard = wait.until(ExpectedConditions.presenceOfElementLocated(
		    By.xpath("//p[text()='SSWEB CREATION']/ancestor::div[contains(@class,'cursor-pointer')]")
		));

		// JS Click (safe)
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", profileCard);
		
		

		// ─── Options Button for SSWEB CREATION ───────────────────────────────────────
		WebElement optionsBtn = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//p[contains(text(),'SSWEB CREATION')]/ancestor::div[contains(@class,'css-69i1ev')]//button[@aria-label='Options']")
		));
		{ optionsBtn.click(); }

		// ─── Wait for Menu to Open ────────────────────────────────────────────────────
		Thread.sleep(1000);

		// ─── Delete - Same Company Menu Only ─────────────────────────────────────────
		WebElement deleteMenuItem = wait.until(ExpectedConditions.presenceOfElementLocated(
		    By.xpath("//p[contains(text(),'SSWEB CREATION')]/ancestor::div[contains(@class,'css-69i1ev')]//button[@role='menuitem' and contains(.,'Delete')]")
		));
		{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", deleteMenuItem); }

		// ─── Type DELETE Input ────────────────────────────────────────────────────────
		WebElement deleteInput = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//input[@placeholder='Type DELETE here']")
		));
		{ deleteInput.click(); deleteInput.clear(); deleteInput.sendKeys("DELETE"); }

		// ─── Checkbox ─────────────────────────────────────────────────────────────────
		WebElement checkbox = wait.until(ExpectedConditions.presenceOfElementLocated(
		    By.xpath("//span[contains(@class,'chakra-checkbox__control css-1dnp747')]")
		));
		{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox); }

		// ─── Permanently Delete Button ────────────────────────────────────────────────
		WebElement permanentlyDeleteBtn = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//button[contains(.,'Permanently Delete')]")
		));
		{ permanentlyDeleteBtn.click(); }
		
		
		
	}

}
