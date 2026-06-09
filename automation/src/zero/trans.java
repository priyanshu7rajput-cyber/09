package zero;

import java.awt.AWTException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class trans {

	public static void main(String[] args)throws InterruptedException, AWTException {
		ChromeDriver ds=new ChromeDriver();
		ds.manage().window().maximize();
		ds.get("https://zeronine.ai/");
		ds.getCurrentUrl();
		ds.findElement(By.xpath("//button[text()='Login']")).click();
		ds.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("priyanshu7rajput@gmail.com");
		ds.findElement(By.xpath("//input[@type='password']")).sendKeys("priyanshu7rajput@gmail.com");
		ds.findElement(By.xpath("//button[text()='Sign In']")).click();
        
		
		Thread.sleep(5000);
		Actions act = new Actions(ds);
		act.sendKeys(Keys.ESCAPE).perform();
		
		
		WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(20));

		// Locate Purchase button
		WebElement purchaseBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//span[normalize-space()='Purchase']/ancestor::button")
		));

		// Scroll
		((JavascriptExecutor) ds).executeScript("arguments[0].scrollIntoView(true);", purchaseBtn);

		// Click using JS (most reliable)
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", purchaseBtn);
		
		ds.findElement(By.cssSelector("a[href='/admin/purchase/invoice']")).click();
		
		ds.findElement(
			    By.xpath("//span[normalize-space()='Add New']/ancestor::button")
			).click();
		
//		
//		WebDriverWait wait2 = new WebDriverWait(ds, Duration.ofSeconds(20));
//
//		WebElement prefix = wait2.until(ExpectedConditions.visibilityOfElementLocated(
//		        By.id("prefix")
//		));
//
//		prefix.sendKeys("INV");
//		
//		WebDriverWait wait3 = new WebDriverWait(ds, Duration.ofSeconds(10));
//		WebElement docNo = wait3.until(ExpectedConditions.visibilityOfElementLocated(
//		        By.id("docno")
//		));
//		docNo.clear();
//		try {
//		    Thread.sleep(1000);
//		} catch (InterruptedException e) {
//		    e.printStackTrace();
//		}
//		docNo.sendKeys("123");
		
		Thread.sleep(5000);
		WebElement account = ds.findElement(By.id("react-select-3-input"));
		account.sendKeys("PRIYA");
		account.sendKeys(Keys.ENTER);
		
		
		WebDriverWait wait13 = new WebDriverWait(ds, Duration.ofSeconds(10));

		WebElement partyNo = wait13.until(
		        ExpectedConditions.visibilityOfElementLocated(By.id("partyNo"))
		);

		partyNo.sendKeys("12345");
//		
//		ENABLE ONLY IF NEW CUSTOMER ADD
//		WebElement yesButton = wait.until(ExpectedConditions.visibilityOfElementLocated(
//			    By.xpath("//button[normalize-space()='Yes']")
//			));
//
//			wait.until(ExpectedConditions.elementToBeClickable(yesButton)).click();
//			
//		
//			WebDriverWait wait3 = new WebDriverWait(ds, Duration.ofSeconds(15));
//
//		
//			WebElement saveFinish = wait3.until(ExpectedConditions.elementToBeClickable(
//			        By.xpath("//button[.//text()[normalize-space()='Save & Finish']]")
//			));
//
//			saveFinish.click();
			
			WebElement item = ds.findElement(By.id("react-select-6-input"));
			item.sendKeys("Core X");
			item.sendKeys(Keys.ENTER);
			
			
			ds.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			ds.findElement(By.name("serialNo")).sendKeys("49785612032");
//			ds.findElement(By.name("serialNo")).sendKeys("49785612032");
			ds.findElement(By.name("serialNo2")).sendKeys("49785612030");
			ds.findElement(By.name("note1")).sendKeys("Test note BY TESTER");
	

			
			WebDriverWait wait6 = new WebDriverWait(ds, Duration.ofSeconds(10));

			// click Box switch
			wait6.until(ExpectedConditions.elementToBeClickable(
			    By.cssSelector("label[for='Box-0']")
			)).click();

			// click Bill switch
			wait6.until(ExpectedConditions.elementToBeClickable(
			    By.cssSelector("label[for='bill-0']")
			)).click();
			
			WebDriverWait wait7 = new WebDriverWait(ds, Duration.ofSeconds(20));

			// Wait for Save button clickable
			WebElement saveBtn = wait7.until(
			    ExpectedConditions.elementToBeClickable(
			        By.xpath("//button[contains(text(),'Save (1)')]")
			    )
			);

			// Scroll into view
			((JavascriptExecutor) ds).executeScript(
			    "arguments[0].scrollIntoView({block:'center'});", saveBtn
			);

			// Try normal click
			try {
			    saveBtn.click();
			} catch (Exception e) {
			    // Fallback → JS click
			    ((JavascriptExecutor) ds).executeScript(
			        "arguments[0].click();", saveBtn
			    );
			}
			
			ds.findElement(By.id("itemRate-0")).sendKeys("18000");
			ds.findElement(By.id("percentage")).sendKeys("5");
			
			WebElement notesField = ds.findElement(By.id("notes"));
			notesField.sendKeys("This is test note");
			
			WebElement cashField = ds.findElement(
				    By.xpath("//div[text()='CASH BOOK AMOUNT']/ancestor::div[@role='group']/following::input[1]")
				);
				cashField.sendKeys("1000");
					
					WebElement saveBtn1 = wait.until(
			                ExpectedConditions.elementToBeClickable(
			                    By.cssSelector("button.chakra-button.css-16cbcx1")
			                )
			            );
			            saveBtn1.click();
	}

}
