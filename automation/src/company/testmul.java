package company;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

public class testmul {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver ds = new ChromeDriver();
		ds.manage().window().maximize();
		ds.get("https://zeronine.ai/");

		ds.findElement(By.xpath("//button[text()='Login']")).click();
		ds.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("priyanshu7rajput@gmail.com");
		ds.findElement(By.xpath("//input[@type='password']")).sendKeys("priyanshu7rajput@gmail.com");
		ds.findElement(By.xpath("//button[text()='Sign In']")).click();

		Thread.sleep(2000);
		new Actions(ds).sendKeys(Keys.ESCAPE).perform();

		WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(10));

		WebElement mastersLink = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//a[@href='/admin/masters/customers']")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", mastersLink);

		// ================= Customers =================
		WebElement checkbox1 = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//input[@type='checkbox' and contains(@class,'rounded-md')]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox1);

		WebElement countSpan1 = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//span[contains(@class,'bg-blue-600')]")));
		System.out.println("Customers Count: " + countSpan1.getText());

		WebElement deleteBtn1 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[contains(.,'Delete') and contains(.,'items')]")));
		deleteBtn1.click();
		Thread.sleep(6000);

		// ================= Vendors =================
		WebElement vendorsTab = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[contains(.,'Vendors')]")));
		vendorsTab.click();

		WebElement checkbox2 = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//input[@type='checkbox' and contains(@class,'rounded-md')]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox2);

		WebElement countSpan2 = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//span[contains(@class,'bg-blue-600')]")));
		System.out.println("Vendors Count: " + countSpan2.getText());

		WebElement deleteBtn2 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[contains(.,'Delete') and contains(.,'items')]")));
		deleteBtn2.click();
		Thread.sleep(6000);

		// ================= All Account =================
		WebElement allAccountTab = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[contains(.,'All Account')]")));
		allAccountTab.click();

		WebElement checkbox3 = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//input[@type='checkbox' and contains(@class,'rounded-md')]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox3);

		WebElement countSpan3 = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//span[contains(@class,'bg-blue-600')]")));
		System.out.println("All Account Count: " + countSpan3.getText());

		WebElement deleteBtn3 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[contains(.,'Delete') and contains(.,'items')]")));
		deleteBtn3.click();
		Thread.sleep(6000);

		// ================= ITEMS =================
		WebElement itemsTab = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[contains(.,'Items')]")));
		itemsTab.click();
		
		WebElement checkbox77 = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//input[@type='checkbox']")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox77);

		WebElement countSpan77 = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//span[contains(@class,'bg-blue-600')]")));
		System.out.println("items: " + countSpan77.getText());

		WebElement deleteBtn77 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[contains(.,'Delete')]")));
		deleteBtn77.click();
		Thread.sleep(6000);

		// -------- Category --------
		WebElement categoryTab = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//button[.//span[text()='Category']]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", categoryTab);

		WebElement checkbox4 = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//input[@type='checkbox']")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox4);

		WebElement countSpan4 = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//span[contains(@class,'bg-blue-600')]")));
		System.out.println("Category Count: " + countSpan4.getText());

		WebElement deleteBtn4 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[contains(.,'Delete')]")));
		deleteBtn4.click();
		Thread.sleep(6000);
		// -------- Series --------
		WebElement seriesTab = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//button[.//span[text()='Series']]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", seriesTab);

		WebElement checkbox6 = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//input[@type='checkbox']")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox6);

		WebElement countSpan6 = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//span[contains(@class,'bg-blue-600')]")));
		System.out.println("Series Count: " + countSpan6.getText());

		WebElement deleteBtn6 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[contains(.,'Delete')]")));
		deleteBtn6.click();
		Thread.sleep(6000);
		
		// -------- Brand --------
		WebElement brandTab = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//button[.//span[text()='Brand']]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", brandTab);

		WebElement checkbox5 = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//input[@type='checkbox']")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox5);

		WebElement countSpan5 = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//span[contains(@class,'bg-blue-600')]")));
		System.out.println("Brand Count: " + countSpan5.getText());

		WebElement deleteBtn5 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[contains(.,'Delete')]")));
		deleteBtn5.click();
		Thread.sleep(6000);

		// -------- Item Group --------
		WebElement itemGroupTab = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//button[.//span[text()='Item Group']]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", itemGroupTab);

		WebElement checkbox7 = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//input[@type='checkbox']")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox7);

		WebElement countSpan7 = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//span[contains(@class,'bg-blue-600')]")));
		System.out.println("Item Group Count: " + countSpan7.getText());

		WebElement deleteBtn7 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[contains(.,'Delete')]")));
		deleteBtn7.click();
		Thread.sleep(6000);

		// -------- Warehouse --------
		WebElement warehouseTab = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//button[.//span[text()='Warehouse']]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", warehouseTab);

		WebElement checkbox8 = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//input[@type='checkbox']")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox8);

		WebElement countSpan8 = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//span[contains(@class,'bg-blue-600')]")));
		System.out.println("Warehouse Count: " + countSpan8.getText());

		WebElement deleteBtn8 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[contains(.,'Delete')]")));
		deleteBtn8.click();
		Thread.sleep(6000);

		// -------- HSN --------
		WebElement hsnTab = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//button[.//span[text()='HSN']]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", hsnTab);

		WebElement checkbox9 = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//input[@type='checkbox']")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox9);

		WebElement countSpan9 = wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//span[contains(@class,'bg-blue-600')]")));
		System.out.println("HSN Count: " + countSpan9.getText());

		WebElement deleteBtn9 = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[contains(.,'Delete')]")));
		deleteBtn9.click();
		Thread.sleep(6000);

		// -------- Unit --------
//		WebElement unitTab = wait.until(ExpectedConditions.presenceOfElementLocated(
//				By.xpath("//button[.//span[text()='Unit']]")));
//		((JavascriptExecutor) ds).executeScript("arguments[0].click();", unitTab);
//
//		WebElement checkbox10 = wait.until(ExpectedConditions.presenceOfElementLocated(
//				By.xpath("//input[@type='checkbox']")));
//		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox10);
//
//		WebElement countSpan10 = wait.until(ExpectedConditions.visibilityOfElementLocated(
//				By.xpath("//span[contains(@class,'bg-blue-600')]")));
//		System.out.println("Unit Count: " + countSpan10.getText());
//
//		WebElement deleteBtn10 = wait.until(ExpectedConditions.elementToBeClickable(
//				By.xpath("//button[contains(.,'Delete')]")));
//		deleteBtn10.click();
//		Thread.sleep(4000);
//
//		System.out.println("✅ All Master Delete Operations Completed");
		
		// ================= Ledger =================
		WebElement ledgerTab = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//button[contains(.,'Ledger')]")));
		ledgerTab.click();

		WebElement checkbox11 = wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//input[@type='checkbox' and contains(@class,'rounded-md')]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox11);

		WebElement countSpan11 = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//span[contains(@class,'bg-blue-600')]")));
		System.out.println("Ledger Count: " + countSpan11.getText());

		WebElement deleteBtn11 = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//button[contains(.,'Delete') and contains(.,'items')]")));
		deleteBtn11.click();
		Thread.sleep(6000);


		// ================= Daybook =================
		WebElement daybookTab = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//button[contains(.,'Daybook')]")));
		daybookTab.click();

		WebElement checkbox12 = wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//input[@type='checkbox' and contains(@class,'rounded-md')]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox12);

		WebElement countSpan12 = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//span[contains(@class,'bg-blue-600')]")));
		System.out.println("Daybook Count: " + countSpan12.getText());

		WebElement deleteBtn12 = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//button[contains(.,'Delete') and contains(.,'items')]")));
		deleteBtn12.click();
		Thread.sleep(6000);


		// ================= Bill-Term =================
		WebElement billTermTab = wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//button[.//span[text()='Bill-Term']]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", billTermTab);

		WebElement checkbox13 = wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//input[@type='checkbox' and contains(@class,'rounded-md')]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox13);

		WebElement countSpan13 = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//span[contains(@class,'bg-blue-600')]")));
		System.out.println("Bill-Term Count: " + countSpan13.getText());

		WebElement deleteBtn13 = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//button[contains(.,'Delete') and contains(.,'items')]")));
		deleteBtn13.click();
		Thread.sleep(6000);


		// ================= Bank Branch =================
		WebElement bankBranchTab = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//button[contains(.,'Bank Branch')]")));
		bankBranchTab.click();

		WebElement checkbox14 = wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//input[@type='checkbox' and contains(@class,'rounded-md')]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox14);

		WebElement countSpan14 = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//span[contains(@class,'bg-blue-600')]")));
		System.out.println("Bank Branch Count: " + countSpan14.getText());

		WebElement deleteBtn14 = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//button[contains(.,'Delete') and contains(.,'items')]")));
		deleteBtn14.click();
		Thread.sleep(6000);


		// ================= Transport =================
		WebElement transportTab = wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//button[contains(.,'Transport')]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", transportTab);

		WebElement checkbox15 = wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//input[@type='checkbox' and contains(@class,'rounded-md')]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox15);

		WebElement countSpan15 = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//span[contains(@class,'bg-blue-600')]")));
		System.out.println("Transport Count: " + countSpan15.getText());

		WebElement deleteBtn15 = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//button[contains(.,'Delete') and contains(.,'items')]")));
		deleteBtn15.click();
		Thread.sleep(6000);


		// ================= Driver =================
		WebElement driverTab = wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//button[.//span[text()='Driver']]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", driverTab);

		WebElement checkbox16 = wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//input[@type='checkbox' and contains(@class,'rounded-md')]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox16);

		WebElement countSpan16 = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//span[contains(@class,'bg-blue-600')]")));
		System.out.println("Driver Count: " + countSpan16.getText());

		WebElement deleteBtn16 = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//button[contains(.,'Delete') and contains(.,'items')]")));
		deleteBtn16.click();
		Thread.sleep(6000);


		// ================= Vehicle =================
		WebElement vehicleTab = wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//button[.//span[text()='Vehicle']]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", vehicleTab);

		WebElement checkbox17 = wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//input[@type='checkbox' and contains(@class,'rounded-md')]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox17);

		WebElement countSpan17 = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//span[contains(@class,'bg-blue-600')]")));
		System.out.println("Vehicle Count: " + countSpan17.getText());

		WebElement deleteBtn17 = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//button[contains(.,'Delete') and contains(.,'items')]")));
		deleteBtn17.click();
		Thread.sleep(6000);


		// ================= Other =================
		WebElement otherTab = wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//button[.//span[text()='Other']]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", otherTab);

		WebElement checkbox18 = wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//input[@type='checkbox' and contains(@class,'rounded-md')]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox18);

		WebElement countSpan18 = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//span[contains(@class,'bg-blue-600')]")));
		System.out.println("Other Count: " + countSpan18.getText());

		WebElement deleteBtn18 = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//button[contains(.,'Delete') and contains(.,'items')]")));
		deleteBtn18.click();
		Thread.sleep(6000);


		// ================= Area =================
		WebElement areaTab = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//button[.//span[text()='Area']]")));
		areaTab.click();
		WebElement checkbox19 = wait.until(ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//input[@type='checkbox' and contains(@class,'rounded-md')]")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", checkbox19);

		WebElement countSpan19 = wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//span[contains(@class,'bg-blue-600')]")));
		System.out.println("Other Count: " + countSpan19.getText());

		WebElement deleteBtn19 = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//button[contains(.,'Delete') and contains(.,'items')]")));
		deleteBtn19.click();
		Thread.sleep(6000);
	}
}

