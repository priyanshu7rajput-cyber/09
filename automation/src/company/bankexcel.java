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

public class bankexcel {

	public static void main(String[] args) throws InterruptedException {
        ChromeDriver ds = new ChromeDriver();
        ds.manage().window().maximize();
        ds.get("https://zeronine.ai/");
        
        ds.findElement(By.xpath("//button[text()='Login']")).click();
        ds.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("priyanshu7rajput@gmail.com");
        ds.findElement(By.xpath("//input[@type='password']")).sendKeys("priyanshu7rajput@gmail.com");
        ds.findElement(By.xpath("//button[text()='Sign In']")).click();

        Thread.sleep(3000);
        Actions act = new Actions(ds);
        act.sendKeys(Keys.ESCAPE).perform();
        
        WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(10));
        
        WebElement bankLink = wait.until(ExpectedConditions.presenceOfElementLocated(
        	    By.xpath("//a[@href='/admin/bank']")
        	));
        	((JavascriptExecutor) ds).executeScript("arguments[0].click();", bankLink);
        	
        	// ─── Import Excel Button ──────────────────────────────────────────────────────
    	WebElement importExcelBtn = wait.until(ExpectedConditions.elementToBeClickable(
    	    By.xpath("//button[@aria-label='Import Excel']")
    	));
    	{ importExcelBtn.click(); }
    	
    	// Click on dropdown to open it
    	WebElement daybookDropdown = wait.until(ExpectedConditions.elementToBeClickable(
    	    By.xpath("//div[@id='daybookId']//input[@role='combobox']")
    	));
    	daybookDropdown.click();

    	// Type search text and press Enter
    	daybookDropdown.sendKeys("hdfc");
    	daybookDropdown.sendKeys(Keys.ENTER);
    	
    	// Method 1: Direct file input (using the hidden input element)
    	WebElement fileInput = wait.until(ExpectedConditions.presenceOfElementLocated(
    	    By.xpath("//div[contains(@class,'css-vgnh5g')]//input[@type='file']")
    	));
    	fileInput.sendKeys("E:\\SPY\\testss.xlsx");
    	
    	// Method 1: By button text
    	WebElement importButton = wait.until(ExpectedConditions.elementToBeClickable(
    	    By.xpath("//button[contains(text(),'Import')]")
    	));
    	importButton.click();
    	
    	
    	
        
        
	}

}
