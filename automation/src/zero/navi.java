package zero;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class navi {

	public static void main(String[] args) {
		ChromeDriver ds=new ChromeDriver();
		ds.manage().window().maximize();
		ds.get("https://zeronine.ai/");
		ds.findElement(By.xpath("//button[text()='Login']")).click();
		ds.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("priyanshu7rajput@gmail.com");
		ds.findElement(By.xpath("//input[@type='password']")).sendKeys("priyanshu7rajput@gmail.com");
		ds.findElement(By.xpath("//button[text()='Sign In']")).click();
		
		WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(35));

		WebElement closeBtn = wait.until(
		    ExpectedConditions.elementToBeClickable(
		        By.cssSelector("button[aria-label='Close']")
		    )
		);

		closeBtn.click();
		
		
		WebDriverWait wait1 = new WebDriverWait(ds, Duration.ofSeconds(20));

		// wait until ANY sidebar item appears
		wait1.until(ExpectedConditions.presenceOfElementLocated(
		    By.cssSelector("a[href*='/admin']")
		));

		// then click Bank
		WebElement bankMenu = wait1.until(
		    ExpectedConditions.presenceOfElementLocated(
		        By.cssSelector("a[href='/admin/bank']")
		    )
		);

		((JavascriptExecutor) ds).executeScript("arguments[0].click();", bankMenu);
		
		
		WebDriverWait wait2 = new WebDriverWait(ds, Duration.ofSeconds(15));

		WebElement receiveBtn = wait2.until(
		    ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//button[.//span[text()='Receive']]")
		    )
		);

		receiveBtn.click();
		
		
		
		
	       wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.className("chakra-modal__body")
	        ));

	        // ===============================
	        // 5. DATE
	        // ===============================
	        WebElement date = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("txnDate")));
	        date.clear();
	        date.sendKeys("2026-04-13");

	        // ===============================
	        // 6. DAYBOOK (React Select)
	        // ===============================
	        WebElement daybookInput = wait.until(
	                ExpectedConditions.elementToBeClickable(By.id("react-select-2-input"))
	        );
	        daybookInput.click();
	        daybookInput.sendKeys("DEFAULT");

	        wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//div[text()='DEFAULT']")
	        )).click();

	        // ===============================
	        // 7. ACCOUNT (React Select)
	        // ===============================
	        WebElement accountInput = wait.until(
	                ExpectedConditions.elementToBeClickable(By.id("react-select-3-input"))
	        );
	        accountInput.click();
	        accountInput.sendKeys("Cash");

	        wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//div[text()='Cash']")
	        )).click();

	        // ===============================
	        // 8. DOC NUMBER
	        // ===============================
	        WebElement docNo = ds.findElement(By.id("docNumber"));
	        docNo.clear();
	        docNo.sendKeys("5");

	        // ===============================
	        // 9. RECEIVED AMOUNT
	        // ===============================
	        WebElement amount = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.id("receivedAmount"))
	        );
	        amount.clear();
	        amount.sendKeys("1000");

	        // ===============================
	        // 10. CHEQUE NUMBER
	        // ===============================
	        ds.findElement(By.id("chequeNo")).sendKeys("123456");

	        // ===============================
	        // 11. CHEQUE DATE
	        // ===============================
	        WebElement chequeDate = ds.findElement(By.id("chequeDate"));
	        chequeDate.clear();
	        chequeDate.sendKeys("2026-04-13");

	        // ===============================
//	        // 12. TOGGLE PDF (optional)
//	        // ===============================
//	        WebElement pdf = ds.findElement(By.id("pdf"));
//	        jsClick(pdf);
//
//	        // ===============================
//	        // 13. NOTES
//	        // ===============================
//	        ds.findElement(By.id("userNote")).sendKeys("Automation Test Entry");
//
//	        // ===============================
//	        // 14. CLICK SAVE
//	        // ===============================
//	        WebElement saveBtn = wait.until(
//	                ExpectedConditions.presenceOfElementLocated(
//	                        By.xpath("//button[.//span[text()='Save']]")
//	                )
//	        );
//
////	        jsClick(saveBtn);
//		
//		WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(15));
//
//		WebElement dashboard = wait.until(ExpectedConditions.visibilityOfElementLocated(
//		    By.xpath("//span[contains(text(),'Dashboard')]")
//		));
//
//		dashboard.click();
//		ds.findElement(By.xpath("//button[text()='Sign In']")).click();
//		ds.findElement(By.xpath("//span[text()='Dashboard']")).click();
//		ds.findElement(By.xpath("//span[text()='Masters']")).click();
//		ds.findElement(By.xpath("//span[text()='Reports']")).click();
//		ds.findElement(By.xpath("//span[text()='Cash']")).click();
//		ds.findElement(By.xpath("//span[text()='Bank']")).click();
//		ds.findElement(By.xpath("//span[text()='Settings']")).click();

	}

}
