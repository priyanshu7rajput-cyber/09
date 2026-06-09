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

public class newcompany {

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
		// ─── Profile / Company Card Click ──────────────────────────────────────────────
		WebElement profileCard = wait.until(ExpectedConditions.presenceOfElementLocated(
		    By.xpath("//p[text()='Rajput']/ancestor::div[contains(@class,'cursor-pointer')]")
		));

		// JS Click (safe)
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", profileCard);
		
		
		// ─── Add Button (+) ───────────────────────────────────────────────────────────
		WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(
		    By.cssSelector("button.css-1n7qe7b")
		));
		{ addBtn.click(); }
		
		// ─── Setup Without GSTIN Button ───────────────────────────────────────────────
		WebElement setupWithoutGstinBtn = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//button[contains(text(),'SETUP WITHOUT GSTIN')]")
		));
		{ setupWithoutGstinBtn.click(); }
		
		
		// ─── GST No ───────────────────────────────────────────────────────────────────
		WebElement gstNo = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("gstRegNo")
		));
		{ gstNo.click(); gstNo.clear(); gstNo.sendKeys(""); }

		// ─── Company Name ─────────────────────────────────────────────────────────────
		WebElement companyName = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("name")
		));
		{ companyName.click(); companyName.clear(); companyName.sendKeys("SSWEB CREATION"); }

		// ─── Short Name ───────────────────────────────────────────────────────────────
		WebElement shortName = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("shortName")
		));
		{ shortName.click(); shortName.clear(); shortName.sendKeys("SSWEB"); }

		// ─── Pan No ───────────────────────────────────────────────────────────────────
//		WebElement panNo = wait.until(ExpectedConditions.elementToBeClickable(
//		    By.id("panNo")
//		));
//		{ panNo.click(); panNo.clear(); panNo.sendKeys("your pan no"); }

		// ─── Mobile ───────────────────────────────────────────────────────────────────
		WebElement mobile = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("mobile")
		));
		{ mobile.click(); mobile.clear(); mobile.sendKeys("9876543210"); }

		// ─── Email ────────────────────────────────────────────────────────────────────
		WebElement email = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("email")
		));
		{ email.click(); email.clear(); email.sendKeys("pr469810@gmail.com"); }

		// ─── Group ID Dropdown ────────────────────────────────────────────────────────
		WebElement groupIdDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='coGroupId']//input[@role='combobox']")
		));
		{ groupIdDropdown.click(); groupIdDropdown.sendKeys("Rajput"); groupIdDropdown.sendKeys(Keys.ENTER); }

		// ─── Template Company Dropdown ────────────────────────────────────────────────
		WebElement templateCompanyDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='tempCompanyId']//input[@role='combobox']")
		));
		{ templateCompanyDropdown.click(); templateCompanyDropdown.sendKeys("Rajput"); templateCompanyDropdown.sendKeys(Keys.ENTER);}
		
		// ─── Address 1 ────────────────────────────────────────────────────────────────
		WebElement address1 = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("address1")
		));
		{ address1.click(); address1.clear(); address1.sendKeys("your address 1"); }

		// ─── Address 2 ────────────────────────────────────────────────────────────────
		WebElement address2 = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("address2")
		));
		{ address2.click(); address2.clear(); address2.sendKeys("your address 2"); }

		// ─── Address 3 ────────────────────────────────────────────────────────────────
		WebElement address3 = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("address3")
		));
		{ address3.click(); address3.clear(); address3.sendKeys("your address 3"); }

		// ─── City Dropdown ────────────────────────────────────────────────────────────
		WebElement cityDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='city']//input[@role='combobox']")
		));
		{ cityDropdown.click(); cityDropdown.sendKeys("surat"); cityDropdown.sendKeys(Keys.ENTER); }

		// ─── Pincode ──────────────────────────────────────────────────────────────────
		WebElement pincode = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("pincode")
		));
		{ pincode.click(); pincode.clear(); pincode.sendKeys("394221"); }
		// ─── Save Company Button ──────────────────────────────────────────────────────
		WebElement saveCompanyBtn = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//button[normalize-space(text())='Save Company']")
		));
		{ saveCompanyBtn.click(); }
		
		
	}

}
