package company.master;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class purchasemultiple {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stu
		ChromeDriver ds = new ChromeDriver();

		ds.manage().window().maximize();

		WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(20));

		Actions action = new Actions(ds);

		// OPEN WEBSITE

		ds.get("https://zeronine.ai/");

		// LOGIN

		ds.findElement(By.xpath("//button[text()='Login']")).click();

		ds.findElement(By.xpath("//input[@placeholder='Email']"))
				.sendKeys("priyanshu7rajput@gmail.com");

		ds.findElement(By.xpath("//input[@type='password']"))
				.sendKeys("priyanshu7rajput@gmail.com");

		ds.findElement(By.xpath("//button[text()='Sign In']")).click();

		Thread.sleep(4000);
		action.sendKeys(Keys.ESCAPE).perform();
		action.sendKeys(Keys.ESCAPE).perform();
		action.sendKeys(Keys.ESCAPE).perform();
		action.sendKeys(Keys.ESCAPE).perform();
		action.sendKeys(Keys.ESCAPE).perform();
		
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
		

		        // ─── Item Data List ───────────────────────────────────────────────────
		        List<String[]> items = Arrays.asList(
		            // {itemName, typeOfSupply, qty1, gstWithRate, itemRate}
		            new String[]{"60 GM PLAIN", "Goods", "10", "", "100"},
		            new String[]{"60 GM PLAIN", "Goods", "5",  "", "200"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"},
		            new String[]{"60 GM PLAIN", "Goods", "2",  "", "500"}
		            
		            
		        );

		        // ─── Header Fields ────────────────────────────────────────────────────
		        wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//div[@id='daybookId']//input[@role='combobox']")
		        )).sendKeys("PURCHASE INVOICE (GST)");
		        ds.findElement(By.xpath("//div[@id='daybookId']//input[@role='combobox']")).sendKeys(Keys.ENTER);

		        WebElement transactionDate = wait.until(ExpectedConditions.elementToBeClickable(By.id("transactionAt")));
		        { transactionDate.click(); transactionDate.clear(); transactionDate.sendKeys("05/25/2026"); }

		        WebElement accountDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//div[@id='accountId']//input[@role='combobox']")
		        ));
		        { accountDropdown.click(); accountDropdown.sendKeys("PRIYA"); accountDropdown.sendKeys(Keys.ENTER); }

		        WebElement partyNo = wait.until(ExpectedConditions.elementToBeClickable(By.id("partyNo")));
		        { partyNo.click(); partyNo.clear(); partyNo.sendKeys("987"); }

		        WebElement partyDate = wait.until(ExpectedConditions.elementToBeClickable(By.id("partyDate")));
		        { partyDate.click(); partyDate.clear(); partyDate.sendKeys(""); }

		        // ─── Add Multiple Items ───────────────────────────────────────────────
		        for (int i = 0; i < items.size(); i++) {
		            String[] item = items.get(i);
		            System.out.println("Adding item " + (i + 1) + ": " + item[0]);

		            // ─── Click Add Item Button ────────────────────────────────────────
		            if (i > 0) {
		                WebElement addItemBtn = wait.until(ExpectedConditions.elementToBeClickable(
		                    By.xpath("//button[normalize-space(text())='Add Item']")
		                ));
		                { addItemBtn.click(); }
		                Thread.sleep(1000);
		            }

		            // ─── Item Dropdown ────────────────────────────────────────────────
		            WebElement itemDropdown = wait.until(ExpectedConditions.elementToBeClickable(
		                By.xpath("(//div[@id='itemId']//input[@role='combobox'])[" + (i + 1) + "]")
		            ));
		            { itemDropdown.click(); itemDropdown.sendKeys(item[0]); itemDropdown.sendKeys(Keys.ENTER); }
		            Thread.sleep(500);

		            // ─── Type of Supply ───────────────────────────────────────────────
		            WebElement typeOfSupply = wait.until(ExpectedConditions.elementToBeClickable(
		                By.xpath("(//div[@id='typeOfSupply']//input[@role='combobox'])[" + (i + 1) + "]")
		            ));
		            { typeOfSupply.click(); typeOfSupply.sendKeys(item[1]); typeOfSupply.sendKeys(Keys.ENTER); }

		            // ─── Qty 1 ────────────────────────────────────────────────────────
		            WebElement qty1 = wait.until(ExpectedConditions.elementToBeClickable(
		                By.xpath("(//input[@name='qty1'])[" + (i + 1) + "]")
		            ));
		            { qty1.click(); qty1.clear(); qty1.sendKeys(item[2]); }

		            // ─── GST With Rate ────────────────────────────────────────────────
		            WebElement gstWithRate = wait.until(ExpectedConditions.elementToBeClickable(
		                By.id("gstWithRate-" + i)
		            ));
		            { gstWithRate.click(); gstWithRate.clear(); gstWithRate.sendKeys(item[3]); }

		            // ─── Item Rate ────────────────────────────────────────────────────
		            WebElement itemRate = wait.until(ExpectedConditions.elementToBeClickable(
		                By.id("itemRate-" + i)
		            ));
		            { itemRate.click(); itemRate.clear(); itemRate.sendKeys(item[4]); }

		            Thread.sleep(500);
		            System.out.println("Item " + (i + 1) + " added successfully!");
		        }

		        // ─── Due Days ─────────────────────────────────────────────────────────
		        WebElement dueDays = wait.until(ExpectedConditions.elementToBeClickable(By.id("dueDays")));
		        { dueDays.click(); dueDays.clear(); dueDays.sendKeys(""); }

		        // ─── Due Date ─────────────────────────────────────────────────────────
		        WebElement dueDate = wait.until(ExpectedConditions.elementToBeClickable(By.id("dueAt")));
		        { dueDate.click(); dueDate.clear(); dueDate.sendKeys(""); }

		        // ─── Notes ────────────────────────────────────────────────────────────
		        WebElement notes = wait.until(ExpectedConditions.elementToBeClickable(By.id("notes")));
		        { notes.click(); notes.sendKeys("Multiple records"); }

		        // ─── HDFC Amount ──────────────────────────────────────────────────────
		        WebElement hdfcAmount = wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//div[normalize-space(text())='hdfc AMOUNT']/ancestor::div[@role='group']//input")
		        ));
		        { hdfcAmount.click(); hdfcAmount.clear(); hdfcAmount.sendKeys("1000"); }

		        // ─── SBI Amount ───────────────────────────────────────────────────────
		        WebElement sbiAmount = wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//div[normalize-space(text())='SBI AMOUNT']/ancestor::div[@role='group']//input")
		        ));
		        { sbiAmount.click(); sbiAmount.clear(); sbiAmount.sendKeys("2000"); }

		        // ─── Save Button ──────────────────────────────────────────────────────
		        WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(
		            By.cssSelector("button.css-16cbcx1")
		        ));
		        { ((JavascriptExecutor) ds).executeScript("arguments[0].click();", saveBtn); }

		        System.out.println("Invoice saved successfully!");
		        
		        
		   

	}

}
