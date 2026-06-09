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

public class transation {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver ds = new ChromeDriver();
		ds.manage().window().maximize();
		ds.get("http://localhost:3000/");

		ds.findElement(By.xpath("//button[text()='Login']")).click();
		ds.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("09mobiledata@gmail.com");
		ds.findElement(By.xpath("//input[@type='password']")).sendKeys("7203090909");
		ds.findElement(By.xpath("//button[text()='Sign In']")).click();

		Thread.sleep(2000);
		new Actions(ds).sendKeys(Keys.ESCAPE).perform();
		new Actions(ds).sendKeys(Keys.ESCAPE).perform();
		new Actions(ds).sendKeys(Keys.ESCAPE).perform();
		new Actions(ds).sendKeys(Keys.ESCAPE).perform();

		WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(15));
		Actions act = new Actions(ds);
		act.keyDown(Keys.ALT)
        .sendKeys("r")
        .keyUp(Keys.ALT)
        .perform();
			
		WebElement allTransaction = wait.until(ExpectedConditions.elementToBeClickable(
			    By.id("report-card-all-transaction")
			));
			((JavascriptExecutor) ds).executeScript("arguments[0].scrollIntoView({block:'center'});", allTransaction);
			((JavascriptExecutor) ds).executeScript("arguments[0].click();", allTransaction);
			// Wait
//			WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(15));
			
			
			
			  WebElement dropdownBtn = wait.until(
		                ExpectedConditions.elementToBeClickable(
		                        By.xpath("//button[.//span[text()='Yesterday']]")
		                )
		        );
		        dropdownBtn.click();


			// Get values
			String totalText = wait.until(ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//p[.//span and contains(.,'Total -')]/span"))).getText();

			String paidText = wait.until(ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//p[.//span and contains(.,'Paid -')]/span"))).getText();

			String balanceText = wait.until(ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//p[.//span and contains(.,'Balance -')]/span"))).getText();

			// 🟡 PRINT RAW VALUES
			System.out.println("===== PURCHASE TRANSACTION =====");
			System.out.println("Total (UI): " + totalText);
			System.out.println("Paid (UI): " + paidText);
			System.out.println("Balance (UI): " + balanceText);

			// Convert ₹ → number
			long total = Long.parseLong(totalText.replaceAll("[^0-9]", ""));
			long paid = Long.parseLong(paidText.replaceAll("[^0-9]", ""));
			long balance = Long.parseLong(balanceText.replaceAll("[^0-9]", ""));
			System.out.println("Total: " + total);
			System.out.println("Paid: " + paid);
			System.out.println("Balance: " + balance);

			// Validation
			long expected = total - paid;


			System.out.println("Expected Balance (Total - Paid): " + expected);

			if (expected == balance) {
			    System.out.println("✅ PASS: Balance is correct");
			} else {
			    System.out.println("❌ FAIL: Balance mismatch");
			}
			
			
			// Parent card (Purchase Return)
			WebElement purchaseReturnCard = wait.until(ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//h2[text()='Purchase Return Transaction']/ancestor::div[contains(@class,'grid')]")
			));

			// Get values
			String purchaseReturnTotalText = purchaseReturnCard
			        .findElement(By.xpath(".//p[contains(.,'Total -')]/span")).getText();

			String purchaseReturnPaidText = purchaseReturnCard
			        .findElement(By.xpath(".//p[contains(.,'Paid -')]/span")).getText();

			String purchaseReturnBalanceText = purchaseReturnCard
			        .findElement(By.xpath(".//p[contains(.,'Balance -')]/span")).getText();

			// Print UI values
			System.out.println("===== PURCHASE RETURN TRANSACTION =====");
			System.out.println("Total (UI): " + purchaseReturnTotalText);
			System.out.println("Paid (UI): " + purchaseReturnPaidText);
			System.out.println("Balance (UI): " + purchaseReturnBalanceText);

			// Convert ₹ → number
			long purchaseReturnTotalAmount = Long.parseLong(purchaseReturnTotalText.replaceAll("[^0-9]", ""));
			long purchaseReturnPaidAmount = Long.parseLong(purchaseReturnPaidText.replaceAll("[^0-9]", ""));
			long purchaseReturnBalanceAmount = Long.parseLong(purchaseReturnBalanceText.replaceAll("[^0-9]", ""));

			// Validation
			long expectedPurchaseReturnBalance = purchaseReturnTotalAmount - purchaseReturnPaidAmount;

			// Print result
			System.out.println("Total: " + purchaseReturnTotalAmount);
			System.out.println("Paid: " + purchaseReturnPaidAmount);
			System.out.println("Expected Balance: " + expectedPurchaseReturnBalance);
			System.out.println("Actual Balance: " + purchaseReturnBalanceAmount);

			if (expectedPurchaseReturnBalance == purchaseReturnBalanceAmount) {
			    System.out.println("✅ PASS: Purchase Return Balance correct");
			} else {
			    System.out.println("❌ FAIL: Purchase Return Balance mismatch");
			}
			
			


			// Parent card (Sales Transaction)
			WebElement salesTransactionCard = wait.until(ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//h2[text()='Sales Transaction']/ancestor::div[contains(@class,'grid')]")
			));

			// Get values
			String salesTotalText = salesTransactionCard
			        .findElement(By.xpath(".//p[contains(.,'Total -')]/span")).getText();

			String salesPaidText = salesTransactionCard
			        .findElement(By.xpath(".//p[contains(.,'Paid -')]/span")).getText();

			String salesBalanceText = salesTransactionCard
			        .findElement(By.xpath(".//p[contains(.,'Balance -')]/span")).getText();

			// Print UI values
			System.out.println("===== SALES TRANSACTION =====");
			System.out.println("Total (UI): " + salesTotalText);
			System.out.println("Paid (UI): " + salesPaidText);
			System.out.println("Balance (UI): " + salesBalanceText);

			// Convert ₹ → number
			long salesTotalAmount = Long.parseLong(salesTotalText.replaceAll("[^0-9]", ""));
			long salesPaidAmount = Long.parseLong(salesPaidText.replaceAll("[^0-9]", ""));
			long salesBalanceAmount = Long.parseLong(salesBalanceText.replaceAll("[^0-9]", ""));

			// Validation
			long expectedSalesBalance = salesTotalAmount - salesPaidAmount;

			// Print converted values
			System.out.println("Total: " + salesTotalAmount);
			System.out.println("Paid: " + salesPaidAmount);
			System.out.println("Expected Balance: " + expectedSalesBalance);
			System.out.println("Actual Balance: " + salesBalanceAmount);

			// Result
			if (expectedSalesBalance == salesBalanceAmount) {
			    System.out.println("✅ PASS: Sales Balance correct");
			} else {
			    System.out.println("❌ FAIL: Sales Balance mismatch");
			}
			

			// Parent card (Sales Return Transaction)
			WebElement salesReturnCard = wait.until(ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//h2[text()='Sales Return Transaction']/ancestor::div[contains(@class,'grid')]")
			));

			// Get values
			String salesReturnTotalText = salesReturnCard
			        .findElement(By.xpath(".//p[contains(.,'Total -')]/span")).getText();

			String salesReturnPaidText = salesReturnCard
			        .findElement(By.xpath(".//p[contains(.,'Paid -')]/span")).getText();

			String salesReturnBalanceText = salesReturnCard
			        .findElement(By.xpath(".//p[contains(.,'Balance -')]/span")).getText();

			// Print UI values
			System.out.println("===== SALES RETURN TRANSACTION =====");
			System.out.println("Total (UI): " + salesReturnTotalText);
			System.out.println("Paid (UI): " + salesReturnPaidText);
			System.out.println("Balance (UI): " + salesReturnBalanceText);

			// Convert ₹ → number
			long salesReturnTotalAmount = Long.parseLong(salesReturnTotalText.replaceAll("[^0-9]", ""));
			long salesReturnPaidAmount = Long.parseLong(salesReturnPaidText.replaceAll("[^0-9]", ""));
			long salesReturnBalanceAmount = Long.parseLong(salesReturnBalanceText.replaceAll("[^0-9]", ""));

			// Validation
			long expectedSalesReturnBalance = salesReturnTotalAmount - salesReturnPaidAmount;

			// Print converted values
			System.out.println("Total: " + salesReturnTotalAmount);
			System.out.println("Paid: " + salesReturnPaidAmount);
			System.out.println("Expected Balance: " + expectedSalesReturnBalance);
			System.out.println("Actual Balance: " + salesReturnBalanceAmount);

			// Result
			if (expectedSalesReturnBalance == salesReturnBalanceAmount) {
			    System.out.println("✅ PASS: Sales Return Balance correct");
			} else {
			    System.out.println("❌ FAIL: Sales Return Balance mismatch");
			}
			

			// Parent card (Receive Transaction)
			WebElement receiveTransactionCard = wait.until(ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//h2[text()='Receive Transaction']/ancestor::div[contains(@class,'grid')]")
			));

			// Get values
			String receiveTotalText = receiveTransactionCard
			        .findElement(By.xpath(".//p[contains(.,'Total -')]/span")).getText();

			String receivePaidText = receiveTransactionCard
			        .findElement(By.xpath(".//p[contains(.,'Paid -')]/span")).getText();

			String receiveBalanceText = receiveTransactionCard
			        .findElement(By.xpath(".//p[contains(.,'Balance -')]/span")).getText();

			// Print UI values
			System.out.println("===== RECEIVE TRANSACTION =====");
			System.out.println("Total (UI): " + receiveTotalText);
			System.out.println("Paid (UI): " + receivePaidText);
			System.out.println("Balance (UI): " + receiveBalanceText);

			// Convert ₹ → number
			long receiveTotalAmount = Long.parseLong(receiveTotalText.replaceAll("[^0-9]", ""));
			long receivePaidAmount = Long.parseLong(receivePaidText.replaceAll("[^0-9]", ""));
			long receiveBalanceAmount = Long.parseLong(receiveBalanceText.replaceAll("[^0-9]", ""));

			// Validation
			long expectedReceiveBalance = receiveTotalAmount - receivePaidAmount;

			// Print converted values
			System.out.println("Total: " + receiveTotalAmount);
			System.out.println("Paid: " + receivePaidAmount);
			System.out.println("Expected Balance: " + expectedReceiveBalance);
			System.out.println("Actual Balance: " + receiveBalanceAmount);

			// Result
			if (expectedReceiveBalance == receiveBalanceAmount) {
			    System.out.println("✅ PASS: Receive Balance correct");
			} else {
			    System.out.println("❌ FAIL: Receive Balance mismatch");
			}
			


			// Parent card (Issue Transaction)
			WebElement issueTransactionCard = wait.until(ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//h2[text()='Issue Transaction']/ancestor::div[contains(@class,'grid')]")
			));

			// Get values
			String issueTotalText = issueTransactionCard
			        .findElement(By.xpath(".//p[contains(.,'Total -')]/span")).getText();

			String issuePaidText = issueTransactionCard
			        .findElement(By.xpath(".//p[contains(.,'Paid -')]/span")).getText();

			String issueBalanceText = issueTransactionCard
			        .findElement(By.xpath(".//p[contains(.,'Balance -')]/span")).getText();

			// Print UI values
			System.out.println("===== ISSUE TRANSACTION =====");
			System.out.println("Total (UI): " + issueTotalText);
			System.out.println("Paid (UI): " + issuePaidText);
			System.out.println("Balance (UI): " + issueBalanceText);

			// Convert ₹ → number
			long issueTotalAmount = Long.parseLong(issueTotalText.replaceAll("[^0-9]", ""));
			long issuePaidAmount = Long.parseLong(issuePaidText.replaceAll("[^0-9]", ""));
			long issueBalanceAmount = Long.parseLong(issueBalanceText.replaceAll("[^0-9]", ""));

			// Validation
			long expectedIssueBalance = issueTotalAmount - issuePaidAmount;

			// Print converted values
			System.out.println("Total: " + issueTotalAmount);
			System.out.println("Paid: " + issuePaidAmount);
			System.out.println("Expected Balance: " + expectedIssueBalance);
			System.out.println("Actual Balance: " + issueBalanceAmount);

			// Result
			if (expectedIssueBalance == issueBalanceAmount) {
			    System.out.println("✅ PASS: Issue Balance correct");
			} else {
			    System.out.println("❌ FAIL: Issue Balance mismatch");
			}
			
			
			// Parent card (Cash Receive Transaction)
			WebElement cashReceiveCard = wait.until(ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//h2[text()='Cash Receive Transaction']/ancestor::div[contains(@class,'grid')]")
			));

			// Get values
			String cashReceiveTotalText = cashReceiveCard
			        .findElement(By.xpath(".//p[contains(.,'Total -')]/span")).getText();

			String cashReceivePaidText = cashReceiveCard
			        .findElement(By.xpath(".//p[contains(.,'Paid -')]/span")).getText();

			String cashReceiveBalanceText = cashReceiveCard
			        .findElement(By.xpath(".//p[contains(.,'Balance -')]/span")).getText();

			// Print UI values
			System.out.println("===== CASH RECEIVE TRANSACTION =====");
			System.out.println("Total (UI): " + cashReceiveTotalText);
			System.out.println("Paid (UI): " + cashReceivePaidText);
			System.out.println("Balance (UI): " + cashReceiveBalanceText);

			// Convert ₹ → number
			long cashReceiveTotalAmount = Long.parseLong(cashReceiveTotalText.replaceAll("[^0-9]", ""));
			long cashReceivePaidAmount = Long.parseLong(cashReceivePaidText.replaceAll("[^0-9]", ""));
			long cashReceiveBalanceAmount = Long.parseLong(cashReceiveBalanceText.replaceAll("[^0-9]", ""));

			// Validation
			long expectedCashReceiveBalance = cashReceiveTotalAmount - cashReceivePaidAmount;

			// Print converted values
			System.out.println("Total: " + cashReceiveTotalAmount);
			System.out.println("Paid: " + cashReceivePaidAmount);
			System.out.println("Expected Balance: " + expectedCashReceiveBalance);
			System.out.println("Actual Balance: " + cashReceiveBalanceAmount);

			// Result
			if (expectedCashReceiveBalance == cashReceiveBalanceAmount) {
			    System.out.println("✅ PASS: Cash Receive Balance correct");
			} else {
			    System.out.println("❌ FAIL: Cash Receive Balance mismatch");
			}
			
			
			// Parent card (Cash Payment Transaction)
			WebElement cashPaymentCard = wait.until(ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//h2[text()='Cash Payment Transaction']/ancestor::div[contains(@class,'grid')]")
			));

			// Get values
			String cashPaymentTotalText = cashPaymentCard
			        .findElement(By.xpath(".//p[contains(.,'Total -')]/span")).getText();

			String cashPaymentPaidText = cashPaymentCard
			        .findElement(By.xpath(".//p[contains(.,'Paid -')]/span")).getText();

			String cashPaymentBalanceText = cashPaymentCard
			        .findElement(By.xpath(".//p[contains(.,'Balance -')]/span")).getText();

			// Print UI values
			System.out.println("===== CASH PAYMENT TRANSACTION =====");
			System.out.println("Total (UI): " + cashPaymentTotalText);
			System.out.println("Paid (UI): " + cashPaymentPaidText);
			System.out.println("Balance (UI): " + cashPaymentBalanceText);

			// Convert ₹ → number
			long cashPaymentTotalAmount = Long.parseLong(cashPaymentTotalText.replaceAll("[^0-9]", ""));
			long cashPaymentPaidAmount = Long.parseLong(cashPaymentPaidText.replaceAll("[^0-9]", ""));
			long cashPaymentBalanceAmount = Long.parseLong(cashPaymentBalanceText.replaceAll("[^0-9]", ""));

			// Validation
			long expectedCashPaymentBalance = cashPaymentTotalAmount - cashPaymentPaidAmount;

			// Print converted values
			System.out.println("Total: " + cashPaymentTotalAmount);
			System.out.println("Paid: " + cashPaymentPaidAmount);
			System.out.println("Expected Balance: " + expectedCashPaymentBalance);
			System.out.println("Actual Balance: " + cashPaymentBalanceAmount);

			// Result
			if (expectedCashPaymentBalance == cashPaymentBalanceAmount) {
			    System.out.println("✅ PASS: Cash Payment Balance correct");
			} else {
			    System.out.println("❌ FAIL: Cash Payment Balance mismatch");
			}
			
			// Wait
			// Parent card (Bank Receive Transaction)
			WebElement bankReceiveCard = wait.until(ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//h2[text()='Bank Receive Transaction']/ancestor::div[contains(@class,'grid')]")
			));

			// Get values
			String bankReceiveTotalText = bankReceiveCard
			        .findElement(By.xpath(".//p[contains(.,'Total -')]/span")).getText();

			String bankReceivePaidText = bankReceiveCard
			        .findElement(By.xpath(".//p[contains(.,'Paid -')]/span")).getText();

			String bankReceiveBalanceText = bankReceiveCard
			        .findElement(By.xpath(".//p[contains(.,'Balance -')]/span")).getText();

			// Print UI values
			System.out.println("===== BANK RECEIVE TRANSACTION =====");
			System.out.println("Total (UI): " + bankReceiveTotalText);
			System.out.println("Paid (UI): " + bankReceivePaidText);
			System.out.println("Balance (UI): " + bankReceiveBalanceText);

			// Convert ₹ → number
			long bankReceiveTotalAmount = Long.parseLong(bankReceiveTotalText.replaceAll("[^0-9]", ""));
			long bankReceivePaidAmount = Long.parseLong(bankReceivePaidText.replaceAll("[^0-9]", ""));
			long bankReceiveBalanceAmount = Long.parseLong(bankReceiveBalanceText.replaceAll("[^0-9]", ""));

			// Validation
			long expectedBankReceiveBalance = bankReceiveTotalAmount - bankReceivePaidAmount;

			// Print converted values
			System.out.println("Total: " + bankReceiveTotalAmount);
			System.out.println("Paid: " + bankReceivePaidAmount);
			System.out.println("Expected Balance: " + expectedBankReceiveBalance);
			System.out.println("Actual Balance: " + bankReceiveBalanceAmount);

			// Result
			if (expectedBankReceiveBalance == bankReceiveBalanceAmount) {
			    System.out.println("✅ PASS: Bank Receive Balance correct");
			} else {
			    System.out.println("❌ FAIL: Bank Receive Balance mismatch");
			}
			
			// Wait

			// Parent card (Bank Payment Transaction)
			WebElement bankPaymentCard = wait.until(ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//h2[text()='Bank Payment Transaction']/ancestor::div[contains(@class,'grid')]")
			));

			// Get values
			String bankPaymentTotalText = bankPaymentCard
			        .findElement(By.xpath(".//p[contains(.,'Total -')]/span")).getText();

			String bankPaymentPaidText = bankPaymentCard
			        .findElement(By.xpath(".//p[contains(.,'Paid -')]/span")).getText();

			String bankPaymentBalanceText = bankPaymentCard
			        .findElement(By.xpath(".//p[contains(.,'Balance -')]/span")).getText();

			// Print UI values
			System.out.println("===== BANK PAYMENT TRANSACTION =====");
			System.out.println("Total (UI): " + bankPaymentTotalText);
			System.out.println("Paid (UI): " + bankPaymentPaidText);
			System.out.println("Balance (UI): " + bankPaymentBalanceText);

			// Convert ₹ → number
			long bankPaymentTotalAmount = Long.parseLong(bankPaymentTotalText.replaceAll("[^0-9]", ""));
			long bankPaymentPaidAmount = Long.parseLong(bankPaymentPaidText.replaceAll("[^0-9]", ""));
			long bankPaymentBalanceAmount = Long.parseLong(bankPaymentBalanceText.replaceAll("[^0-9]", ""));

			// Validation
			long expectedBankPaymentBalance = bankPaymentTotalAmount - bankPaymentPaidAmount;

			// Print converted values
			System.out.println("Total: " + bankPaymentTotalAmount);
			System.out.println("Paid: " + bankPaymentPaidAmount);
			System.out.println("Expected Balance: " + expectedBankPaymentBalance);
			System.out.println("Actual Balance: " + bankPaymentBalanceAmount);

			// Result
			if (expectedBankPaymentBalance == bankPaymentBalanceAmount) {
			    System.out.println("✅ PASS: Bank Payment Balance correct");
			} else {
			    System.out.println("❌ FAIL: Bank Payment Balance mismatch");
			}
			
			// Wait

			// Parent card (Transaction Summary)
			WebElement transactionSummaryCard = wait.until(ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//h2[text()='Transaction Summary']/ancestor::div[contains(@class,'grid')]")
			));

			// Get values
			String summaryTotalText = transactionSummaryCard
			        .findElement(By.xpath(".//p[contains(.,'Total -')]/span")).getText();

			String summaryPaidText = transactionSummaryCard
			        .findElement(By.xpath(".//p[contains(.,'Paid -')]/span")).getText();

			String summaryBalanceText = transactionSummaryCard
			        .findElement(By.xpath(".//p[contains(.,'Balance -')]/span")).getText();

			// Print UI values
			System.out.println("===== TRANSACTION SUMMARY =====");
			System.out.println("Total (UI): " + summaryTotalText);
			System.out.println("Paid (UI): " + summaryPaidText);
			System.out.println("Balance (UI): " + summaryBalanceText);

			// Convert ₹ → number
			long summaryTotalAmount = Long.parseLong(summaryTotalText.replaceAll("[^0-9]", ""));
			long summaryPaidAmount = Long.parseLong(summaryPaidText.replaceAll("[^0-9]", ""));
			long summaryBalanceAmount = Long.parseLong(summaryBalanceText.replaceAll("[^0-9]", ""));

			// Validation
			long expectedSummaryBalance = summaryTotalAmount - summaryPaidAmount;

			// Print converted values
			System.out.println("Total: " + summaryTotalAmount);
			System.out.println("Paid: " + summaryPaidAmount);
			System.out.println("Expected Balance: " + expectedSummaryBalance);
			System.out.println("Actual Balance: " + summaryBalanceAmount);

			// Result
			if (expectedSummaryBalance == summaryBalanceAmount) {
			    System.out.println("✅ PASS: Transaction Summary Balance correct");
			} else {
			    System.out.println("❌ FAIL: Transaction Summary Balance mismatch");
			}
			
			
			// Wait
		

			// Parent card (Daily Summary)
			WebElement dailySummaryCard = wait.until(ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//h2[text()='Daily Summary']/ancestor::div[contains(@class,'grid')]")
			));

			// Get values
			String dailyTotalText = dailySummaryCard
			        .findElement(By.xpath(".//p[contains(.,'Total -')]/span")).getText();

			String dailyPaidText = dailySummaryCard
			        .findElement(By.xpath(".//p[contains(.,'Paid -')]/span")).getText();

			String dailyBalanceText = dailySummaryCard
			        .findElement(By.xpath(".//p[contains(.,'Balance -')]/span")).getText();

			// Print UI values
			System.out.println("===== DAILY SUMMARY =====");
			System.out.println("Total (UI): " + dailyTotalText);
			System.out.println("Paid (UI): " + dailyPaidText);
			System.out.println("Balance (UI): " + dailyBalanceText);

			// Convert ₹ → number
			long dailyTotalAmount = Long.parseLong(dailyTotalText.replaceAll("[^0-9]", ""));
			long dailyPaidAmount = Long.parseLong(dailyPaidText.replaceAll("[^0-9]", ""));
			long dailyBalanceAmount = Long.parseLong(dailyBalanceText.replaceAll("[^0-9]", ""));

			// Validation
			long expectedDailyBalance = dailyTotalAmount - dailyPaidAmount;

			// Print converted values
			System.out.println("Total: " + dailyTotalAmount);
			System.out.println("Paid: " + dailyPaidAmount);
			System.out.println("Expected Balance: " + expectedDailyBalance);
			System.out.println("Actual Balance: " + dailyBalanceAmount);

			// Result
			if (expectedDailyBalance == dailyBalanceAmount) {
			    System.out.println("✅ PASS: Daily Summary Balance correct");
			} else {
			    System.out.println("❌ FAIL: Daily Summary Balance mismatch");
			}
	}

}
