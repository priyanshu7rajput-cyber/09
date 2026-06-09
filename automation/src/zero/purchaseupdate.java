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

public class purchaseupdate {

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
		
		
		// ─── Edit Button Click ──────────────────────────────────────────────
		WebElement editBtn = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//button[@aria-label='Edit']")
		));

		((JavascriptExecutor) ds).executeScript("arguments[0].click();", editBtn);
		
		
		WebDriverWait wait2 = new WebDriverWait(ds, Duration.ofSeconds(20));

		WebElement prefix = wait2.until(ExpectedConditions.visibilityOfElementLocated(
		        By.id("prefix")
		));
		prefix.sendKeys(Keys.CLEAR);
		prefix.sendKeys("PR");
		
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
		WebElement account = ds.findElement(By.id("react-select-3-input"));
		account.sendKeys(Keys.CLEAR);
		account.sendKeys("RAJPUT");
		account.sendKeys(Keys.ENTER);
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
			
			
			// ─── Party No Input Field ──────────────────────────────────────────────
			// ─── Party Bill No ────────────────────────────────────────────────────────────
			WebElement partyNo = wait.until(ExpectedConditions.elementToBeClickable(
			    By.id("partyNo")
			));
			{ partyNo.click(); partyNo.sendKeys("11"); }
			
			WebElement item = ds.findElement(By.id("react-select-6-input"));
			item.sendKeys("REDMI");
			item.sendKeys(Keys.ENTER);
			
			
			ds.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			ds.findElement(By.name("serialNo")).sendKeys("497856789456");
//			ds.findElement(By.name("serialNo")).sendKeys("49785612032");
			ds.findElement(By.name("serialNo2")).sendKeys("98754612365");
			ds.findElement(By.name("note1")).sendKeys("Test note BY TESTER");
			
			
//			WebDriverWait wait4 = new WebDriverWait(ds, Duration.ofSeconds(10));
//
//			// step 1: wait for modal
//			WebElement modal = wait4.until(ExpectedConditions.visibilityOfElementLocated(
//			    By.cssSelector(".chakra-modal__content")
//			));
//
//			// step 2: find input inside modal
//			WebElement input = modal.findElement(
//			    By.cssSelector("input[id*='react-select']")
//			);
//
//			// step 3: type instead of click
//			input.sendKeys("D");
//
//			// step 4: wait for options
//			List<WebElement> options = wait4.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
//			    By.xpath("//div[@role='option']")
//			));
//
//			// step 5: click desired option
//			for (WebElement opt : options) {
//			    if (opt.getText().contains("DEFAULT")) {
//			        opt.click();
//			        break;
//			    }
//			}
			
//			
//			WebDriverWait wait5 = new WebDriverWait(ds, Duration.ofSeconds(10));
//
//			WebElement boxSwitch = wait5.until(ExpectedConditions.elementToBeClickable(
//			    By.cssSelector("label[for='Box-0']")
//			));
//
//			boxSwitch.click();
			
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
			

//				cashField.sendKeys("1000");
//				WebElement hdfcField = ds.findElement(
//					    By.xpath("//div[text()='HDFC BANK AMOUNT']/ancestor::div[@role='group']//input")
//					);
//
//					hdfcField.sendKeys("500");
					
					WebDriverWait wait8 = new WebDriverWait(ds, Duration.ofSeconds(20));
					
					

					WebElement saveBtn2 = wait8.until(
					    ExpectedConditions.elementToBeClickable(
					        By.xpath("//button[contains(@class,'chakra-button') and contains(.,'Save')]")
					    )
					);

					// Scroll to avoid overlay issue
					((JavascriptExecutor) ds).executeScript(
					    "arguments[0].scrollIntoView({block:'center'});", saveBtn2
					);

					// Click with fallback
					try {
					    saveBtn2.click();
					} catch (Exception e) {
					    ((JavascriptExecutor) ds).executeScript(
					        "arguments[0].click();", saveBtn2
					    );
					}
					
					
					// ─── No, Only This Bill Button ────────────────────────────────────────────────
					WebElement onlyThisBillBtn = wait.until(ExpectedConditions.elementToBeClickable(
					    By.cssSelector("button.swal2-cancel")
					));
					{ onlyThisBillBtn.click(); }
					
					
					
	}

}
