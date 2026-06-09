package company;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class purchasenormal {

    public static void main(String[] args) throws InterruptedException {
        ChromeDriver ds = new ChromeDriver();
        ds.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(20));
        Actions action = new Actions(ds);

        // ─── OPEN WEBSITE ─────────────────────────────────────────────────────
        ds.get("https://zeronine.ai/");

        // ─── LOGIN ────────────────────────────────────────────────────────────
        ds.findElement(By.xpath("//button[text()='Login']")).click();
        ds.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("priyanshu7rajput@gmail.com");
        ds.findElement(By.xpath("//input[@type='password']")).sendKeys("priyanshu7rajput@gmail.com");
        ds.findElement(By.xpath("//button[text()='Sign In']")).click();

        Thread.sleep(4000);
        action.sendKeys(Keys.ESCAPE).perform();
        action.sendKeys(Keys.ESCAPE).perform();
        action.sendKeys(Keys.ESCAPE).perform();
        action.sendKeys(Keys.ESCAPE).perform();
        action.sendKeys(Keys.ESCAPE).perform();
        
        

        // ─── Navigate to Purchase Invoice ─────────────────────────────────────
        WebElement purchaseBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//span[normalize-space()='Purchase']/ancestor::button")
        ));
        ((JavascriptExecutor) ds).executeScript("arguments[0].scrollIntoView(true);", purchaseBtn);
        ((JavascriptExecutor) ds).executeScript("arguments[0].click();", purchaseBtn);

        ds.findElement(By.cssSelector("a[href='/admin/purchase/invoice']")).click();
        ds.findElement(By.xpath("//span[normalize-space()='Add New']/ancestor::button")).click();

        Thread.sleep(2000);
        
     // ─── Daybook Dropdown ─────────────────────────────────────────────────────────
        WebElement daybookDropdown = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[@id='daybookId']//input[@role='combobox']")
        ));
        { daybookDropdown.click(); daybookDropdown.sendKeys("PURCHASE INVOICE (GST)"); daybookDropdown.sendKeys(Keys.ENTER); }

        // ─── Prefix ───────────────────────────────────────────────────────────────────
        WebElement prefix = wait.until(ExpectedConditions.elementToBeClickable(By.id("prefix")));
        { prefix.click(); prefix.clear(); prefix.sendKeys("PR"); prefix.sendKeys(Keys.TAB); }

        // ─── Doc No ───────────────────────────────────────────────────────────────────
        WebElement docNo = wait.until(ExpectedConditions.elementToBeClickable(By.id("docno")));
        { docNo.click(); docNo.clear(); docNo.sendKeys("1001"); }

        // ─── Suffix ───────────────────────────────────────────────────────────────────
        WebElement suffix = wait.until(ExpectedConditions.elementToBeClickable(By.id("postFix")));
        { suffix.click(); suffix.clear(); suffix.sendKeys("OK"); }

        // ─── Transaction Date ─────────────────────────────────────────────────────────
        WebElement transactionDate = wait.until(ExpectedConditions.elementToBeClickable(By.id("transactionAt")));
        { transactionDate.click(); transactionDate.clear(); transactionDate.sendKeys("31-05-2026"); }

        // ─── Account Dropdown ─────────────────────────────────────────────────────────
        WebElement accountDropdown = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[@id='accountId']//input[@role='combobox']")
        ));
        { accountDropdown.click(); accountDropdown.sendKeys("dhara"); accountDropdown.sendKeys(Keys.ENTER); }

        // ─── Party Bill No ────────────────────────────────────────────────────────────
        WebElement partyNo = wait.until(ExpectedConditions.elementToBeClickable(By.id("partyNo")));
        { partyNo.click(); partyNo.clear(); partyNo.sendKeys("PR1001"); partyNo.sendKeys(Keys.TAB); }

        // ─── Party Bill Date ──────────────────────────────────────────────────────────
        WebElement partyDate = wait.until(ExpectedConditions.elementToBeClickable(By.id("partyDate")));
        { partyDate.click(); partyDate.clear(); partyDate.sendKeys("31-05-2026"); }

        // ─── Broker Dropdown ──────────────────────────────────────────────────────────
        WebElement brokerDropdown = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[@id='brokerId']//input[@role='combobox']")
        ));
        { brokerDropdown.click(); brokerDropdown.sendKeys(""); brokerDropdown.sendKeys(Keys.ENTER); }

        // ─── Salesman Dropdown ────────────────────────────────────────────────────────
        WebElement salesmanDropdown = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[@id='representativeId']//input[@role='combobox']")
        ));
        { salesmanDropdown.click(); salesmanDropdown.sendKeys("Priyanshu Rajput"); salesmanDropdown.sendKeys(Keys.ENTER); }
        
        
        
        long row1Start = System.currentTimeMillis();
        
     // ─── Item Dropdown ────────────────────────────────────────────────────────────
        WebElement itemDropdown = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[@id='itemId']//input[@role='combobox']")
        ));
        { itemDropdown.click(); itemDropdown.sendKeys("KAJU"); itemDropdown.sendKeys(Keys.ENTER); }

        // ─── Type of Supply Dropdown ──────────────────────────────────────────────────
        WebElement typeOfSupplyDropdown = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[@id='typeOfSupply']//input[@role='combobox']")
        ));
        { typeOfSupplyDropdown.click(); typeOfSupplyDropdown.sendKeys("Goods"); typeOfSupplyDropdown.sendKeys(Keys.ENTER); }

        // ─── Quantity 1 ───────────────────────────────────────────────────────────────
        WebElement qty1 = wait.until(ExpectedConditions.elementToBeClickable(By.name("qty1")));
        { qty1.click(); qty1.clear(); qty1.sendKeys("10"); }

        // ─── Item Rate ────────────────────────────────────────────────────────────────
        WebElement itemRate = wait.until(ExpectedConditions.elementToBeClickable(By.name("itemRate")));
        { itemRate.click(); itemRate.clear(); itemRate.sendKeys("100"); }
        
        WebElement discountPercent = wait.until(ExpectedConditions.elementToBeClickable(By.name("addLess1Percent")));
        { discountPercent.click(); discountPercent.clear(); discountPercent.sendKeys("5"); discountPercent.sendKeys(Keys.ENTER);}
        
        long row1End = System.currentTimeMillis();
        System.out.println("Row 1 Time Taken: " + (row1End - row1Start) + " ms");

        // ─────────────────────────────────────────────────────────────────────────────
        // ─── Row 2 Start Time ────────────────────────────────────────────────────────
        long row2Start = System.currentTimeMillis();
        
     // ─── Row 2 - Item Dropdown ────────────────────────────────────────────────────
        WebElement itemDropdownRow2 = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//input[@id='react-select-8-input']")
        ));
        { itemDropdownRow2.click(); itemDropdownRow2.sendKeys("KAJU"); itemDropdownRow2.sendKeys(Keys.ENTER); }

        // ─── Row 2 - Type of Supply Dropdown ──────────────────────────────────────────
        WebElement typeOfSupplyDropdownRow2 = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//input[@id='react-select-9-input']")
        ));
        { typeOfSupplyDropdownRow2.click(); typeOfSupplyDropdownRow2.sendKeys("Goods"); typeOfSupplyDropdownRow2.sendKeys(Keys.ENTER); }

        // ─── Row 2 - Quantity 1 ───────────────────────────────────────────────────────
        WebElement qty1Row2 = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//tr[td[text()='2']]//input[@name='qty1']")
        ));
        { qty1Row2.click(); qty1Row2.clear(); qty1Row2.sendKeys("15"); }

        // ─── Row 2 - GST Rate ─────────────────────────────────────────────────────────
        WebElement gstRateRow2 = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//input[@id='gstWithRate-1']")
        ));
        { gstRateRow2.click(); gstRateRow2.clear(); gstRateRow2.sendKeys("12"); }

        // ─── Row 2 - Item Rate ────────────────────────────────────────────────────────
        WebElement itemRateRow2 = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//input[@id='itemRate-1']")
        ));
        { itemRateRow2.click(); itemRateRow2.clear(); itemRateRow2.sendKeys("200"); }

        // ─── Row 2 - Discount Percentage ──────────────────────────────────────────────
        WebElement discountPercentRow2 = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//tr[td[text()='2']]//input[@name='addLess1Percent']")
        ));
        { discountPercentRow2.click(); discountPercentRow2.clear(); discountPercentRow2.sendKeys("10"); discountPercentRow2.sendKeys(Keys.ENTER); }
        
     // ─── Row 2 End Time ──────────────────────────────────────────────────────────
        long row2End = System.currentTimeMillis();
        System.out.println("Row 2 Time Taken: " + (row2End - row2Start) + " ms");

        // ─────────────────────────────────────────────────────────────────────────────
        // ─── Row 3 Start Time ────────────────────────────────────────────────────────
        long row3Start = System.currentTimeMillis();
     // ─── Row 3 - Item Dropdown ────────────────────────────────────────────────────
        WebElement itemDropdownRow3 = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//input[@id='react-select-10-input']")
        ));
        { itemDropdownRow3.click(); itemDropdownRow3.sendKeys("BADAAM"); itemDropdownRow3.sendKeys(Keys.ENTER); }

        // ─── Row 3 - Type of Supply Dropdown ──────────────────────────────────────────
        WebElement typeOfSupplyDropdownRow3 = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//input[@id='react-select-11-input']")
        ));
        { typeOfSupplyDropdownRow3.click(); typeOfSupplyDropdownRow3.sendKeys("Goods"); typeOfSupplyDropdownRow3.sendKeys(Keys.ENTER); }

        // ─── Row 3 - Quantity 1 ───────────────────────────────────────────────────────
        WebElement qty1Row3 = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//tr[td[text()='3']]//input[@name='qty1']")
        ));
        { qty1Row3.click(); qty1Row3.clear(); qty1Row3.sendKeys("15"); }

        // ─── Row 3 - GST Rate ─────────────────────────────────────────────────────────
        WebElement gstRateRow3 = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//input[@id='gstWithRate-2']")
        ));
        { gstRateRow3.click(); gstRateRow3.clear(); gstRateRow3.sendKeys("12"); }

        // ─── Row 3 - Item Rate ────────────────────────────────────────────────────────
        WebElement itemRateRow3 = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//input[@id='itemRate-2']")
        ));
        { itemRateRow3.click(); itemRateRow3.clear(); itemRateRow3.sendKeys("200"); }

        // ─── Row 3 - Discount Percentage ──────────────────────────────────────────────
        WebElement discountPercentRow3 = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//tr[td[text()='3']]//input[@name='addLess1Percent']")
        ));
        { discountPercentRow3.click(); discountPercentRow3.clear(); discountPercentRow3.sendKeys("10"); discountPercentRow3.sendKeys(Keys.ENTER); }
        
        long row3End = System.currentTimeMillis();
        System.out.println("Row 3 Time Taken: " + (row3End - row3Start) + " ms");
        
        long row4Start = System.currentTimeMillis();

     // ─── Row 4 - Item Dropdown ────────────────────────────────────────────────────
     WebElement itemDropdownRow4 = wait.until(ExpectedConditions.elementToBeClickable(
         By.xpath("//input[@id='react-select-12-input']")
     ));
     { itemDropdownRow4.click(); itemDropdownRow4.sendKeys("BADAAM"); itemDropdownRow4.sendKeys(Keys.ENTER); }

     // ─── Row 4 - Type of Supply Dropdown ──────────────────────────────────────────
     WebElement typeOfSupplyDropdownRow4 = wait.until(ExpectedConditions.elementToBeClickable(
         By.xpath("//input[@id='react-select-13-input']")
     ));
     { typeOfSupplyDropdownRow4.click(); typeOfSupplyDropdownRow4.sendKeys("Goods"); typeOfSupplyDropdownRow4.sendKeys(Keys.ENTER); }

     // ─── Row 4 - Quantity 1 ───────────────────────────────────────────────────────
     WebElement qty1Row4 = wait.until(ExpectedConditions.elementToBeClickable(
         By.xpath("//tr[td[text()='4']]//input[@name='qty1']")
     ));
     { qty1Row4.click(); qty1Row4.clear(); qty1Row4.sendKeys("15"); }

     // ─── Row 4 - GST Rate ─────────────────────────────────────────────────────────
     WebElement gstRateRow4 = wait.until(ExpectedConditions.elementToBeClickable(
         By.xpath("//input[@id='gstWithRate-3']")
     ));
     { gstRateRow4.click(); gstRateRow4.clear(); gstRateRow4.sendKeys("12"); }

     // ─── Row 4 - Item Rate ────────────────────────────────────────────────────────
     WebElement itemRateRow4 = wait.until(ExpectedConditions.elementToBeClickable(
         By.xpath("//input[@id='itemRate-3']")
     ));
     { itemRateRow4.click(); itemRateRow4.clear(); itemRateRow4.sendKeys("200"); }

     // ─── Row 4 - Discount Percentage ──────────────────────────────────────────────
     WebElement discountPercentRow4 = wait.until(ExpectedConditions.elementToBeClickable(
         By.xpath("//tr[td[text()='4']]//input[@name='addLess1Percent']")
     ));
     { discountPercentRow4.click(); discountPercentRow4.clear(); discountPercentRow4.sendKeys("10"); discountPercentRow4.sendKeys(Keys.ENTER); }

     long row4End = System.currentTimeMillis();
     System.out.println("Row 4 Time Taken: " + (row4End - row4Start) + " ms");

     // ─────────────────────────────────────────────────────────────────────────────

     long row5Start = System.currentTimeMillis();

     // ─── Row 5 - Item Dropdown ────────────────────────────────────────────────────
     WebElement itemDropdownRow5 = wait.until(ExpectedConditions.elementToBeClickable(
         By.xpath("//input[@id='react-select-14-input']")
     ));
     { itemDropdownRow5.click(); itemDropdownRow5.sendKeys("BADAAM"); itemDropdownRow5.sendKeys(Keys.ENTER); }

     // ─── Row 5 - Type of Supply Dropdown ──────────────────────────────────────────
     WebElement typeOfSupplyDropdownRow5 = wait.until(ExpectedConditions.elementToBeClickable(
         By.xpath("//input[@id='react-select-15-input']")
     ));
     { typeOfSupplyDropdownRow5.click(); typeOfSupplyDropdownRow5.sendKeys("Goods"); typeOfSupplyDropdownRow5.sendKeys(Keys.ENTER); }

     // ─── Row 5 - Quantity 1 ───────────────────────────────────────────────────────
     WebElement qty1Row5 = wait.until(ExpectedConditions.elementToBeClickable(
         By.xpath("//tr[td[text()='5']]//input[@name='qty1']")
     ));
     { qty1Row5.click(); qty1Row5.clear(); qty1Row5.sendKeys("15"); }

     // ─── Row 5 - GST Rate ─────────────────────────────────────────────────────────
     WebElement gstRateRow5 = wait.until(ExpectedConditions.elementToBeClickable(
         By.xpath("//input[@id='gstWithRate-4']")
     ));
     { gstRateRow5.click(); gstRateRow5.clear(); gstRateRow5.sendKeys("12"); }

     // ─── Row 5 - Item Rate ────────────────────────────────────────────────────────
     WebElement itemRateRow5 = wait.until(ExpectedConditions.elementToBeClickable(
         By.xpath("//input[@id='itemRate-4']")
     ));
     { itemRateRow5.click(); itemRateRow5.clear(); itemRateRow5.sendKeys("200"); }

     // ─── Row 5 - Discount Percentage ──────────────────────────────────────────────
     WebElement discountPercentRow5 = wait.until(ExpectedConditions.elementToBeClickable(
         By.xpath("//tr[td[text()='5']]//input[@name='addLess1Percent']")
     ));
     { discountPercentRow5.click(); discountPercentRow5.clear(); discountPercentRow5.sendKeys("10"); discountPercentRow5.sendKeys(Keys.ENTER); }

     long row5End = System.currentTimeMillis();
     System.out.println("Row 5 Time Taken: " + (row5End - row5Start) + " ms");

     // ─────────────────────────────────────────────────────────────────────────────

     long row6Start = System.currentTimeMillis();

     // ─── Row 6 - Item Dropdown ────────────────────────────────────────────────────
     WebElement itemDropdownRow6 = wait.until(ExpectedConditions.elementToBeClickable(
         By.xpath("//input[@id='react-select-16-input']")
     ));
     { itemDropdownRow6.click(); itemDropdownRow6.sendKeys("BADAAM"); itemDropdownRow6.sendKeys(Keys.ENTER); }

     // ─── Row 6 - Type of Supply Dropdown ──────────────────────────────────────────
     WebElement typeOfSupplyDropdownRow6 = wait.until(ExpectedConditions.elementToBeClickable(
         By.xpath("//input[@id='react-select-17-input']")
     ));
     { typeOfSupplyDropdownRow6.click(); typeOfSupplyDropdownRow6.sendKeys("Goods"); typeOfSupplyDropdownRow6.sendKeys(Keys.ENTER); }

     // ─── Row 6 - Quantity 1 ───────────────────────────────────────────────────────
     WebElement qty1Row6 = wait.until(ExpectedConditions.elementToBeClickable(
         By.xpath("//tr[td[text()='6']]//input[@name='qty1']")
     ));
     { qty1Row6.click(); qty1Row6.clear(); qty1Row6.sendKeys("15"); }

     // ─── Row 6 - GST Rate ─────────────────────────────────────────────────────────
     WebElement gstRateRow6 = wait.until(ExpectedConditions.elementToBeClickable(
         By.xpath("//input[@id='gstWithRate-5']")
     ));
     { gstRateRow6.click(); gstRateRow6.clear(); gstRateRow6.sendKeys("12"); }

     // ─── Row 6 - Item Rate ────────────────────────────────────────────────────────
     WebElement itemRateRow6 = wait.until(ExpectedConditions.elementToBeClickable(
         By.xpath("//input[@id='itemRate-5']")
     ));
     { itemRateRow6.click(); itemRateRow6.clear(); itemRateRow6.sendKeys("200"); }

     // ─── Row 6 - Discount Percentage ──────────────────────────────────────────────
     WebElement discountPercentRow6 = wait.until(ExpectedConditions.elementToBeClickable(
         By.xpath("//tr[td[text()='6']]//input[@name='addLess1Percent']")
     ));
     { discountPercentRow6.click(); discountPercentRow6.clear(); discountPercentRow6.sendKeys("10"); discountPercentRow6.sendKeys(Keys.ENTER); }

     long row6End = System.currentTimeMillis();
     System.out.println("Row 6 Time Taken: " + (row6End - row6Start) + " ms");
     
     long row7Start = System.currentTimeMillis();

	  // ─── Row 7 - Item Dropdown ────────────────────────────────────────────────────
	  WebElement itemDropdownRow7 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//input[@id='react-select-18-input']")
	  ));
	  { itemDropdownRow7.click(); itemDropdownRow7.sendKeys("BADAAM"); itemDropdownRow7.sendKeys(Keys.ENTER); }
	
	  // ─── Row 7 - Type of Supply Dropdown ──────────────────────────────────────────
	  WebElement typeOfSupplyDropdownRow7 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//input[@id='react-select-19-input']")
	  ));
	  { typeOfSupplyDropdownRow7.click(); typeOfSupplyDropdownRow7.sendKeys("Goods"); typeOfSupplyDropdownRow7.sendKeys(Keys.ENTER); }
	
	  // ─── Row 7 - Quantity 1 ───────────────────────────────────────────────────────
	  WebElement qty1Row7 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//tr[td[text()='7']]//input[@name='qty1']")
	  ));
	  { qty1Row7.click(); qty1Row7.clear(); qty1Row7.sendKeys("15"); }
	
	  // ─── Row 7 - GST Rate ─────────────────────────────────────────────────────────
	  WebElement gstRateRow7 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//input[@id='gstWithRate-6']")
	  ));
	  { gstRateRow7.click(); gstRateRow7.clear(); gstRateRow7.sendKeys("12"); }
	
	  // ─── Row 7 - Item Rate ────────────────────────────────────────────────────────
	  WebElement itemRateRow7 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//input[@id='itemRate-6']")
	  ));
	  { itemRateRow7.click(); itemRateRow7.clear(); itemRateRow7.sendKeys("200"); }
	
	  // ─── Row 7 - Discount Percentage ──────────────────────────────────────────────
	  WebElement discountPercentRow7 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//tr[td[text()='7']]//input[@name='addLess1Percent']")
	  ));
	  { discountPercentRow7.click(); discountPercentRow7.clear(); discountPercentRow7.sendKeys("10"); discountPercentRow7.sendKeys(Keys.ENTER); }
	
	  long row7End = System.currentTimeMillis();
	  System.out.println("Row 7 Time Taken: " + (row7End - row7Start) + " ms");
	
	  // ─────────────────────────────────────────────────────────────────────────────
	
	  long row8Start = System.currentTimeMillis();
	
	  // ─── Row 8 - Item Dropdown ────────────────────────────────────────────────────
	  WebElement itemDropdownRow8 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//input[@id='react-select-20-input']")
	  ));
	  { itemDropdownRow8.click(); itemDropdownRow8.sendKeys("BADAAM"); itemDropdownRow8.sendKeys(Keys.ENTER); }
	
	  // ─── Row 8 - Type of Supply Dropdown ──────────────────────────────────────────
	  WebElement typeOfSupplyDropdownRow8 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//input[@id='react-select-21-input']")
	  ));
	  { typeOfSupplyDropdownRow8.click(); typeOfSupplyDropdownRow8.sendKeys("Goods"); typeOfSupplyDropdownRow8.sendKeys(Keys.ENTER); }
	
	  // ─── Row 8 - Quantity 1 ───────────────────────────────────────────────────────
	  WebElement qty1Row8 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//tr[td[text()='8']]//input[@name='qty1']")
	  ));
	  { qty1Row8.click(); qty1Row8.clear(); qty1Row8.sendKeys("15"); }
	
	  // ─── Row 8 - GST Rate ─────────────────────────────────────────────────────────
	  WebElement gstRateRow8 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//input[@id='gstWithRate-7']")
	  ));
	  { gstRateRow8.click(); gstRateRow8.clear(); gstRateRow8.sendKeys("12"); }
	
	  // ─── Row 8 - Item Rate ────────────────────────────────────────────────────────
	  WebElement itemRateRow8 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//input[@id='itemRate-7']")
	  ));
	  { itemRateRow8.click(); itemRateRow8.clear(); itemRateRow8.sendKeys("200"); }
	
	  // ─── Row 8 - Discount Percentage ──────────────────────────────────────────────
	  WebElement discountPercentRow8 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//tr[td[text()='8']]//input[@name='addLess1Percent']")
	  ));
	  { discountPercentRow8.click(); discountPercentRow8.clear(); discountPercentRow8.sendKeys("10"); discountPercentRow8.sendKeys(Keys.ENTER); }
	
	  long row8End = System.currentTimeMillis();
	  System.out.println("Row 8 Time Taken: " + (row8End - row8Start) + " ms");
	
	  // ─────────────────────────────────────────────────────────────────────────────
	
	  long row9Start = System.currentTimeMillis();
	
	  // ─── Row 9 - Item Dropdown ────────────────────────────────────────────────────
	  WebElement itemDropdownRow9 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//input[@id='react-select-22-input']")
	  ));
	  { itemDropdownRow9.click(); itemDropdownRow9.sendKeys("BADAAM"); itemDropdownRow9.sendKeys(Keys.ENTER); }
	
	  // ─── Row 9 - Type of Supply Dropdown ──────────────────────────────────────────
	  WebElement typeOfSupplyDropdownRow9 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//input[@id='react-select-23-input']")
	  ));
	  { typeOfSupplyDropdownRow9.click(); typeOfSupplyDropdownRow9.sendKeys("Goods"); typeOfSupplyDropdownRow9.sendKeys(Keys.ENTER); }
	
	  // ─── Row 9 - Quantity 1 ───────────────────────────────────────────────────────
	  WebElement qty1Row9 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//tr[td[text()='9']]//input[@name='qty1']")
	  ));
	  { qty1Row9.click(); qty1Row9.clear(); qty1Row9.sendKeys("15"); }
	
	  // ─── Row 9 - GST Rate ─────────────────────────────────────────────────────────
	  WebElement gstRateRow9 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//input[@id='gstWithRate-8']")
	  ));
	  { gstRateRow9.click(); gstRateRow9.clear(); gstRateRow9.sendKeys("12"); }
	
	  // ─── Row 9 - Item Rate ────────────────────────────────────────────────────────
	  WebElement itemRateRow9 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//input[@id='itemRate-8']")
	  ));
	  { itemRateRow9.click(); itemRateRow9.clear(); itemRateRow9.sendKeys("200"); }
	
	  // ─── Row 9 - Discount Percentage ──────────────────────────────────────────────
	  WebElement discountPercentRow9 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//tr[td[text()='9']]//input[@name='addLess1Percent']")
	  ));
	  { discountPercentRow9.click(); discountPercentRow9.clear(); discountPercentRow9.sendKeys("10"); discountPercentRow9.sendKeys(Keys.ENTER); }
	
	  long row9End = System.currentTimeMillis();
	  System.out.println("Row 9 Time Taken: " + (row9End - row9Start) + " ms");
	
	  // ─────────────────────────────────────────────────────────────────────────────
	
	  long row10Start = System.currentTimeMillis();
	
	  // ─── Row 10 - Item Dropdown ────────────────────────────────────────────────────
	  WebElement itemDropdownRow10 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//input[@id='react-select-24-input']")
	  ));
	  { itemDropdownRow10.click(); itemDropdownRow10.sendKeys("BADAAM"); itemDropdownRow10.sendKeys(Keys.ENTER); }
	
	  // ─── Row 10 - Type of Supply Dropdown ──────────────────────────────────────────
	  WebElement typeOfSupplyDropdownRow10 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//input[@id='react-select-25-input']")
	  ));
	  { typeOfSupplyDropdownRow10.click(); typeOfSupplyDropdownRow10.sendKeys("Goods"); typeOfSupplyDropdownRow10.sendKeys(Keys.ENTER); }
	
	  // ─── Row 10 - Quantity 1 ───────────────────────────────────────────────────────
	  WebElement qty1Row10 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//tr[td[text()='10']]//input[@name='qty1']")
	  ));
	  { qty1Row10.click(); qty1Row10.clear(); qty1Row10.sendKeys("15"); }
	
	  // ─── Row 10 - GST Rate ─────────────────────────────────────────────────────────
	  WebElement gstRateRow10 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//input[@id='gstWithRate-9']")
	  ));
	  { gstRateRow10.click(); gstRateRow10.clear(); gstRateRow10.sendKeys("12"); }
	
	  // ─── Row 10 - Item Rate ────────────────────────────────────────────────────────
	  WebElement itemRateRow10 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//input[@id='itemRate-9']")
	  ));
	  { itemRateRow10.click(); itemRateRow10.clear(); itemRateRow10.sendKeys("200"); }
	
	  // ─── Row 10 - Discount Percentage ──────────────────────────────────────────────
	  WebElement discountPercentRow10 = wait.until(ExpectedConditions.elementToBeClickable(
	      By.xpath("//tr[td[text()='10']]//input[@name='addLess1Percent']")
	  ));
	  { discountPercentRow10.click(); discountPercentRow10.clear(); discountPercentRow10.sendKeys("10"); discountPercentRow10.sendKeys(Keys.ENTER); }
	
	  long row10End = System.currentTimeMillis();
	  System.out.println("Row 10 Time Taken: " + (row10End - row10Start) + " ms");
	  
	  long row11Start = System.currentTimeMillis();
	
	//─── Row 11 - Item Dropdown ────────────────────────────────────────────────────
	WebElement itemDropdownRow11 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='react-select-26-input']")
	));
	{ itemDropdownRow11.click(); itemDropdownRow11.sendKeys("BADAAM"); itemDropdownRow11.sendKeys(Keys.ENTER); }
	
	//─── Row 11 - Type of Supply Dropdown ──────────────────────────────────────────
	WebElement typeOfSupplyDropdownRow11 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='react-select-27-input']")
	));
	{ typeOfSupplyDropdownRow11.click(); typeOfSupplyDropdownRow11.sendKeys("Goods"); typeOfSupplyDropdownRow11.sendKeys(Keys.ENTER); }
	
	//─── Row 11 - Quantity 1 ───────────────────────────────────────────────────────
	WebElement qty1Row11 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//tr[td[text()='11']]//input[@name='qty1']")
	));
	{ qty1Row11.click(); qty1Row11.clear(); qty1Row11.sendKeys("15"); }
	
	//─── Row 11 - GST Rate ─────────────────────────────────────────────────────────
	WebElement gstRateRow11 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='gstWithRate-10']")
	));
	{ gstRateRow11.click(); gstRateRow11.clear(); gstRateRow11.sendKeys("12"); }
	
	//─── Row 11 - Item Rate ────────────────────────────────────────────────────────
	WebElement itemRateRow11 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='itemRate-10']")
	));
	{ itemRateRow11.click(); itemRateRow11.clear(); itemRateRow11.sendKeys("200"); }
	
	//─── Row 11 - Discount Percentage ──────────────────────────────────────────────
	WebElement discountPercentRow11 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//tr[td[text()='11']]//input[@name='addLess1Percent']")
	));
	{ discountPercentRow11.click(); discountPercentRow11.clear(); discountPercentRow11.sendKeys("10"); discountPercentRow11.sendKeys(Keys.ENTER); }
	
	long row11End = System.currentTimeMillis();
	System.out.println("Row 11 Time Taken: " + (row11End - row11Start) + " ms");
	
	//─────────────────────────────────────────────────────────────────────────────
	
	long row12Start = System.currentTimeMillis();
	
	//─── Row 12 - Item Dropdown ────────────────────────────────────────────────────
	WebElement itemDropdownRow12 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='react-select-28-input']")
	));
	{ itemDropdownRow12.click(); itemDropdownRow12.sendKeys("BADAAM"); itemDropdownRow12.sendKeys(Keys.ENTER); }
	
	//─── Row 12 - Type of Supply Dropdown ──────────────────────────────────────────
	WebElement typeOfSupplyDropdownRow12 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='react-select-29-input']")
	));
	{ typeOfSupplyDropdownRow12.click(); typeOfSupplyDropdownRow12.sendKeys("Goods"); typeOfSupplyDropdownRow12.sendKeys(Keys.ENTER); }
	
	//─── Row 12 - Quantity 1 ───────────────────────────────────────────────────────
	WebElement qty1Row12 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//tr[td[text()='12']]//input[@name='qty1']")
	));
	{ qty1Row12.click(); qty1Row12.clear(); qty1Row12.sendKeys("15"); }
	
	//─── Row 12 - GST Rate ─────────────────────────────────────────────────────────
	WebElement gstRateRow12 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='gstWithRate-11']")
	));
	{ gstRateRow12.click(); gstRateRow12.clear(); gstRateRow12.sendKeys("12"); }
	
	//─── Row 12 - Item Rate ────────────────────────────────────────────────────────
	WebElement itemRateRow12 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='itemRate-11']")
	));
	{ itemRateRow12.click(); itemRateRow12.clear(); itemRateRow12.sendKeys("200"); }
	
	//─── Row 12 - Discount Percentage ──────────────────────────────────────────────
	WebElement discountPercentRow12 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//tr[td[text()='12']]//input[@name='addLess1Percent']")
	));
	{ discountPercentRow12.click(); discountPercentRow12.clear(); discountPercentRow12.sendKeys("10"); discountPercentRow12.sendKeys(Keys.ENTER); }
	
	long row12End = System.currentTimeMillis();
	System.out.println("Row 12 Time Taken: " + (row12End - row12Start) + " ms");
	
	//─────────────────────────────────────────────────────────────────────────────
	
	long row13Start = System.currentTimeMillis();
	
	//─── Row 13 - Item Dropdown ────────────────────────────────────────────────────
	WebElement itemDropdownRow13 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='react-select-30-input']")
	));
	{ itemDropdownRow13.click(); itemDropdownRow13.sendKeys("BADAAM"); itemDropdownRow13.sendKeys(Keys.ENTER); }
	
	//─── Row 13 - Type of Supply Dropdown ──────────────────────────────────────────
	WebElement typeOfSupplyDropdownRow13 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='react-select-31-input']")
	));
	{ typeOfSupplyDropdownRow13.click(); typeOfSupplyDropdownRow13.sendKeys("Goods"); typeOfSupplyDropdownRow13.sendKeys(Keys.ENTER); }
	
	//─── Row 13 - Quantity 1 ───────────────────────────────────────────────────────
	WebElement qty1Row13 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//tr[td[text()='13']]//input[@name='qty1']")
	));
	{ qty1Row13.click(); qty1Row13.clear(); qty1Row13.sendKeys("15"); }
	
	//─── Row 13 - GST Rate ─────────────────────────────────────────────────────────
	WebElement gstRateRow13 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='gstWithRate-12']")
	));
	{ gstRateRow13.click(); gstRateRow13.clear(); gstRateRow13.sendKeys("12"); }
	
	//─── Row 13 - Item Rate ────────────────────────────────────────────────────────
	WebElement itemRateRow13 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='itemRate-12']")
	));
	{ itemRateRow13.click(); itemRateRow13.clear(); itemRateRow13.sendKeys("200"); }
	
	//─── Row 13 - Discount Percentage ──────────────────────────────────────────────
	WebElement discountPercentRow13 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//tr[td[text()='13']]//input[@name='addLess1Percent']")
	));
	{ discountPercentRow13.click(); discountPercentRow13.clear(); discountPercentRow13.sendKeys("10"); discountPercentRow13.sendKeys(Keys.ENTER); }
	
	long row13End = System.currentTimeMillis();
	System.out.println("Row 13 Time Taken: " + (row13End - row13Start) + " ms");
	
	//─────────────────────────────────────────────────────────────────────────────
	
	long row14Start = System.currentTimeMillis();
	
	//─── Row 14 - Item Dropdown ────────────────────────────────────────────────────
	WebElement itemDropdownRow14 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='react-select-32-input']")
	));
	{ itemDropdownRow14.click(); itemDropdownRow14.sendKeys("BADAAM"); itemDropdownRow14.sendKeys(Keys.ENTER); }
	
	//─── Row 14 - Type of Supply Dropdown ──────────────────────────────────────────
	WebElement typeOfSupplyDropdownRow14 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='react-select-33-input']")
	));
	{ typeOfSupplyDropdownRow14.click(); typeOfSupplyDropdownRow14.sendKeys("Goods"); typeOfSupplyDropdownRow14.sendKeys(Keys.ENTER); }
	
	//─── Row 14 - Quantity 1 ───────────────────────────────────────────────────────
	WebElement qty1Row14 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//tr[td[text()='14']]//input[@name='qty1']")
	));
	{ qty1Row14.click(); qty1Row14.clear(); qty1Row14.sendKeys("15"); }
	
	//─── Row 14 - GST Rate ─────────────────────────────────────────────────────────
	WebElement gstRateRow14 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='gstWithRate-13']")
	));
	{ gstRateRow14.click(); gstRateRow14.clear(); gstRateRow14.sendKeys("12"); }
	
	//─── Row 14 - Item Rate ────────────────────────────────────────────────────────
	WebElement itemRateRow14 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='itemRate-13']")
	));
	{ itemRateRow14.click(); itemRateRow14.clear(); itemRateRow14.sendKeys("200"); }
	
	//─── Row 14 - Discount Percentage ──────────────────────────────────────────────
	WebElement discountPercentRow14 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//tr[td[text()='14']]//input[@name='addLess1Percent']")
	));
	{ discountPercentRow14.click(); discountPercentRow14.clear(); discountPercentRow14.sendKeys("10"); discountPercentRow14.sendKeys(Keys.ENTER); }
	
	long row14End = System.currentTimeMillis();
	System.out.println("Row 14 Time Taken: " + (row14End - row14Start) + " ms");
	
	//─────────────────────────────────────────────────────────────────────────────
	
	long row15Start = System.currentTimeMillis();
	
	//─── Row 15 - Item Dropdown ────────────────────────────────────────────────────
	WebElement itemDropdownRow15 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='react-select-34-input']")
	));
	{ itemDropdownRow15.click(); itemDropdownRow15.sendKeys("BADAAM"); itemDropdownRow15.sendKeys(Keys.ENTER); }
	
	//─── Row 15 - Type of Supply Dropdown ──────────────────────────────────────────
	WebElement typeOfSupplyDropdownRow15 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='react-select-35-input']")
	));
	{ typeOfSupplyDropdownRow15.click(); typeOfSupplyDropdownRow15.sendKeys("Goods"); typeOfSupplyDropdownRow15.sendKeys(Keys.ENTER); }
	
	//─── Row 15 - Quantity 1 ───────────────────────────────────────────────────────
	WebElement qty1Row15 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//tr[td[text()='15']]//input[@name='qty1']")
	));
	{ qty1Row15.click(); qty1Row15.clear(); qty1Row15.sendKeys("15"); }
	
	//─── Row 15 - GST Rate ─────────────────────────────────────────────────────────
	WebElement gstRateRow15 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='gstWithRate-14']")
	));
	{ gstRateRow15.click(); gstRateRow15.clear(); gstRateRow15.sendKeys("12"); }
	
	//─── Row 15 - Item Rate ────────────────────────────────────────────────────────
	WebElement itemRateRow15 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//input[@id='itemRate-14']")
	));
	{ itemRateRow15.click(); itemRateRow15.clear(); itemRateRow15.sendKeys("200"); }
	
	//─── Row 15 - Discount Percentage ──────────────────────────────────────────────
	WebElement discountPercentRow15 = wait.until(ExpectedConditions.elementToBeClickable(
	   By.xpath("//tr[td[text()='15']]//input[@name='addLess1Percent']")
	));
	{ discountPercentRow15.click(); discountPercentRow15.clear(); discountPercentRow15.sendKeys("10"); }
	
	long row15End = System.currentTimeMillis();
	System.out.println("Row 15 Time Taken: " + (row15End - row15Start) + " ms");
	
	// ─── Due Days ─────────────────────────────────────────────────────────────────
	WebElement dueDays = wait.until(ExpectedConditions.elementToBeClickable(By.id("dueDays")));
	{ dueDays.click(); dueDays.clear(); dueDays.sendKeys("30"); }

	// ─── Due Date ─────────────────────────────────────────────────────────────────
	WebElement dueDate = wait.until(ExpectedConditions.elementToBeClickable(By.id("dueAt")));
	{ dueDate.click(); dueDate.clear(); dueDate.sendKeys("2026-06-30"); }

	// ─── Notes ────────────────────────────────────────────────────────────────────
	WebElement notes = wait.until(ExpectedConditions.elementToBeClickable(By.id("notes")));
	{ notes.click(); notes.clear(); notes.sendKeys("Your notes here"); }

	// ─── HDFC Amount ──────────────────────────────────────────────────────────────
	WebElement hdfcAmount = wait.until(ExpectedConditions.elementToBeClickable(
	    By.xpath("//input[@id='amount' and following-sibling::label[@id='field-:r3qd:-label']]")
	));
	{ hdfcAmount.click(); hdfcAmount.clear(); hdfcAmount.sendKeys("10000"); }

	// ─── JF Amount ────────────────────────────────────────────────────────────────
	WebElement jfAmount = wait.until(ExpectedConditions.elementToBeClickable(
	    By.xpath("//input[@id='amount' and following-sibling::label[@id='field-:r3qe:-label']]")
	));
	{ jfAmount.click(); jfAmount.clear(); jfAmount.sendKeys("5000"); }

	// ─── SBI Amount ───────────────────────────────────────────────────────────────
	WebElement sbiAmount = wait.until(ExpectedConditions.elementToBeClickable(
	    By.xpath("//input[@id='amount' and following-sibling::label[@id='field-:r3qf:-label']]")
	));
	{ sbiAmount.click(); sbiAmount.clear(); sbiAmount.sendKeys("8000"); }

	// ─── Test Amount ──────────────────────────────────────────────────────────────
	WebElement testAmount = wait.until(ExpectedConditions.elementToBeClickable(
	    By.xpath("//input[@id='amount' and following-sibling::label[@id='field-:r3qg:-label']]")
	));
	{ testAmount.click(); testAmount.clear(); testAmount.sendKeys("2000"); }

	// ─── Alternative Approach using Label Text ────────────────────────────────────

	// ─── HDFC Amount (Alternative) ────────────────────────────────────────────────
	WebElement hdfcAmountAlt = wait.until(ExpectedConditions.elementToBeClickable(
	    By.xpath("//div[text()='hdfc AMOUNT']/../..//input[@name='amount']")
	));
	{ hdfcAmountAlt.click(); hdfcAmountAlt.clear(); hdfcAmountAlt.sendKeys("10000"); }

	// ─── JF Amount (Alternative) ──────────────────────────────────────────────────
	WebElement jfAmountAlt = wait.until(ExpectedConditions.elementToBeClickable(
	    By.xpath("//div[text()='jf AMOUNT']/../..//input[@name='amount']")
	));
	{ jfAmountAlt.click(); jfAmountAlt.clear(); jfAmountAlt.sendKeys("5000"); }

	// ─── SBI Amount (Alternative) ─────────────────────────────────────────────────
	WebElement sbiAmountAlt = wait.until(ExpectedConditions.elementToBeClickable(
	    By.xpath("//div[text()='SBI AMOUNT']/../..//input[@name='amount']")
	));
	{ sbiAmountAlt.click(); sbiAmountAlt.clear(); sbiAmountAlt.sendKeys("8000"); }

	// ─── Test Amount (Alternative) ────────────────────────────────────────────────
	WebElement testAmountAlt = wait.until(ExpectedConditions.elementToBeClickable(
	    By.xpath("//div[text()='test AMOUNT']/../..//input[@name='amount']")
	));
	{ testAmountAlt.click(); testAmountAlt.clear();  testAmount.sendKeys("1"); }
	
	WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//button[contains(@class, 'chakra-button') and text()='Save']")
		));
		{ saveButton.click(); }


    }
}