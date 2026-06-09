package zero;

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

public class purchase {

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
		

		Thread.sleep(3000);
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
		
		
		// ─── Daybook Dropdown ─────────────────────────────────────────────────────────
		WebElement daybookDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='daybookId']//input[@role='combobox']")
		));
		{ daybookDropdown.click(); daybookDropdown.sendKeys("PURCHASE INVOICE (GST)"); daybookDropdown.sendKeys(Keys.ENTER); }

		// ─── Prefix ───────────────────────────────────────────────────────────────────
		
		WebElement prefix = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("prefix")
		));
		{ prefix.click(); prefix.clear(); prefix.sendKeys("P"); }

		// ─── Doc No ───────────────────────────────────────────────────────────────────
		WebElement docNo = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("docno")
		));
		{ docNo.click(); docNo.clear(); docNo.sendKeys("1"); }

		// ─── Suffix ───────────────────────────────────────────────────────────────────
		WebElement suffix = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("postFix")
		));
		{ suffix.click(); suffix.clear(); suffix.sendKeys("R"); }

		// ─── Transaction Date ─────────────────────────────────────────────────────────
		WebElement transactionDate = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("transactionAt")
		));
		{ transactionDate.click(); transactionDate.clear(); transactionDate.sendKeys("05/21/2026"); }

		// ─── Account Dropdown ─────────────────────────────────────────────────────────
		WebElement accountDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='accountId']//input[@role='combobox']")
		));
		{ accountDropdown.click(); accountDropdown.sendKeys("PRIYA"); accountDropdown.sendKeys(Keys.ENTER); }
		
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

		// ─── Party Bill No ────────────────────────────────────────────────────────────
		WebElement partyNo = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("partyNo")
		));
		{ partyNo.click(); partyNo.clear(); partyNo.sendKeys("1"); }

		// ─── Party Bill Date ──────────────────────────────────────────────────────────
		WebElement partyDate = wait.until(ExpectedConditions.elementToBeClickable(
		    By.id("partyDate")
		));
		{ partyDate.click(); partyDate.clear(); partyDate.sendKeys("05/21/2026"); }

		// ─── Broker Dropdown ──────────────────────────────────────────────────────────
//		WebElement brokerDropdown = wait.until(ExpectedConditions.elementToBeClickable(
//		    By.xpath("//div[@id='brokerId']//input[@role='combobox']")
//		));
//		{ brokerDropdown.click(); brokerDropdown.sendKeys("your broker"); brokerDropdown.sendKeys(Keys.ENTER); }

		// ─── Salesman Dropdown ────────────────────────────────────────────────────────
		WebElement salesmanDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//div[@id='representativeId']//input[@role='combobox']")
		));
		{ salesmanDropdown.click(); salesmanDropdown.sendKeys("Priyanshu Rajput"); salesmanDropdown.sendKeys(Keys.ENTER); }
		WebElement account = ds.findElement(By.id("react-select-3-input"));
		account.sendKeys("PRIYA");
		account.sendKeys(Keys.ENTER);

			
		WebElement itemDropdown = wait.until(ExpectedConditions.elementToBeClickable(
			    By.xpath("//div[@id='itemId']//input[@role='combobox']")
			));
			{ itemDropdown.click(); itemDropdown.sendKeys("Core X"); itemDropdown.sendKeys(Keys.ENTER); }
			
			
			ds.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			ds.findElement(By.name("serialNo")).sendKeys("497856120392");
			ds.findElement(By.name("serialNo2")).sendKeys("497856120362");
			ds.findElement(By.name("note1")).sendKeys("Test note BY TESTER");
			
		WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(
			    By.cssSelector("button.css-135oabx")
			));
			{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", saveBtn); }
			
		
			
				
		WebElement typeOfSupply = wait.until(ExpectedConditions.elementToBeClickable(
			    By.xpath("//div[@id='typeOfSupply']//input[@role='combobox']")
			));
			{ typeOfSupply.click(); typeOfSupply.sendKeys("Goods"); typeOfSupply.sendKeys(Keys.ENTER); }
			
			
		WebElement itemRate = wait.until(ExpectedConditions.elementToBeClickable(
			    By.id("itemRate-0")
			));
			{ itemRate.click(); itemRate.clear(); itemRate.sendKeys("20000"); }
			
			WebElement discountPerc = wait.until(ExpectedConditions.elementToBeClickable(
				    By.xpath("(//input[@name='percentage'])[1]")
				));
				{ discountPerc.click(); discountPerc.clear(); discountPerc.sendKeys("5"); }
			
			WebElement amountXPerc = wait.until(ExpectedConditions.elementToBeClickable(
				    By.xpath("(//input[@name='percentage'])[2]")
				));
				{ amountXPerc.click(); amountXPerc.clear(); amountXPerc.sendKeys("8"); }
			WebElement amountYPerc = wait.until(ExpectedConditions.elementToBeClickable(
				    By.xpath("(//input[@name='percentage'])[3]")
				));
				{ amountYPerc.click(); amountYPerc.clear(); amountYPerc.sendKeys("18"); }
			WebElement amountZPerc = wait.until(ExpectedConditions.elementToBeClickable(
				    By.xpath("(//input[@name='percentage'])[4]")
				));
				{ amountZPerc.click(); amountZPerc.clear(); amountZPerc.sendKeys("your %"); }
				
//				DISCOUNT AMOUNT -------------------------------------------------------------------------
//				WebElement discountAmt = wait.until(ExpectedConditions.elementToBeClickable(
//					    By.xpath("(//input[@name='amount'])[1]")
//					));
//					{ discountAmt.click(); discountAmt.clear(); discountAmt.sendKeys("your amount"); }
//					WebElement amountXAmt = wait.until(ExpectedConditions.elementToBeClickable(
//						    By.xpath("(//input[@name='amount'])[2]")
//						));
//						{ amountXAmt.click(); amountXAmt.clear(); amountXAmt.sendKeys("your amount"); }
//						WebElement amountYAmt = wait.until(ExpectedConditions.elementToBeClickable(
//							    By.xpath("(//input[@name='amount'])[3]")
//							));
//							{ amountYAmt.click(); amountYAmt.clear(); amountYAmt.sendKeys("your amount"); }
//							WebElement amountZAmt = wait.until(ExpectedConditions.elementToBeClickable(
//								    By.xpath("(//input[@name='amount'])[4]")
//								));
//								{ amountZAmt.click(); amountZAmt.clear(); amountZAmt.sendKeys("your amount"); }
//				DISCOUNT AMOUNT -------------------------------------------------------------------------


		WebElement notes = wait.until(ExpectedConditions.elementToBeClickable(
			    By.id("notes")
			));
			{ notes.click(); notes.clear(); notes.sendKeys("TESTER"); }
			WebElement saveBtn2 = wait.until(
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
//				// ─── No, Only This Bill Button ────────────────────────────────────────────────
				WebElement onlyThisBillBtn = wait.until(ExpectedConditions.elementToBeClickable(
				    By.cssSelector("button.swal2-cancel")
				));
				{ onlyThisBillBtn.click(); }
		

	}

}