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

public class purchaseserial {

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

        // ─── Item Data List ───────────────────────────────────────────────────
        // {itemName, typeOfSupply, qty1, gstWithRate, itemRate}
        List<String[]> items = Arrays.asList(
            new String[]{"CORE X", "Goods", "10", "", "100"},
            new String[]{"CORE X", "Goods", "5",  "", "200"},
            new String[]{"CORE X", "Goods", "2",  "", "500"}
        );

        // ─── Serial Item Data List ────────────────────────────────────────────
        // {serialNo, serialNo2, note1, isBox, isBill, isKit, isOld}
        List<List<String[]>> allSerialItems = new ArrayList<>();

        // ─── Item 1 ke serials ────────────────────────────────────────────────
        List<String[]> item1Serials = new ArrayList<>();
        item1Serials.add(new String[]{"SN0017894546546", "SN001B7894546546", "Note 1", "false", "true",  "false", "false"});
        item1Serials.add(new String[]{"SN0027894546546", "SN002B7894546546", "Note 2", "false", "false", "false", "false"});
        allSerialItems.add(item1Serials);

        // ─── Item 2 ke serials ────────────────────────────────────────────────
        List<String[]> item2Serials = new ArrayList<>();
        item2Serials.add(new String[]{"SN0037894546546", "SN003B7894546546", "Note 3", "true",  "false", "false", "false"});
        allSerialItems.add(item2Serials);

        // ─── Item 3 ke serials ────────────────────────────────────────────────
        List<String[]> item3Serials = new ArrayList<>();
        item3Serials.add(new String[]{"SN0047894546546", "SN004B7894546546", "Note 4", "false", "false", "true",  "true"});
        item3Serials.add(new String[]{"SN0057894546546", "SN005B7894546546", "Note 5", "false", "false", "false", "false"});
        allSerialItems.add(item3Serials);

        // ─── Header Fields ────────────────────────────────────────────────────
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[@id='daybookId']//input[@role='combobox']")
        )).sendKeys("PURCHASE INVOICE (GST)");
        ds.findElement(By.xpath("//div[@id='daybookId']//input[@role='combobox']")).sendKeys(Keys.ENTER);

        WebElement transactionDate = wait.until(ExpectedConditions.elementToBeClickable(By.id("transactionAt")));
        { transactionDate.click(); transactionDate.clear(); transactionDate.sendKeys("05/31/2026"); }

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
            Thread.sleep(1500);

            // ─── Serial Modal Opens - Fill Serial Items First ─────────────────
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class,'chakra-modal__body')]")
                ));
                System.out.println("Serial modal opened - filling serials...");
                Thread.sleep(500);

                // ─── Fill Serial Items ────────────────────────────────────────
                List<String[]> serialItems = allSerialItems.get(i);

                for (int j = 0; j < serialItems.size(); j++) {
                    String[] serial = serialItems.get(j);
                    System.out.println("  Adding serial " + (j + 1) + ": " + serial[0]);

                    // ─── Click + Button for new row (skip first) ──────────────
                    if (j > 0) {
                        WebElement addRowBtn = wait.until(ExpectedConditions.elementToBeClickable(
                            By.xpath("(//button[normalize-space(text())='+'])[last()]")
                        ));
                        { addRowBtn.click(); }
                        Thread.sleep(500);
                    }

                    // ─── Serial No ────────────────────────────────────────────
                    WebElement serialNo = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("(//input[@name='serialNo'])[" + (j + 1) + "]")
                    ));
                    { serialNo.click(); serialNo.clear(); serialNo.sendKeys(serial[0]); }

                    // ─── Serial No 2 ──────────────────────────────────────────
                    WebElement serialNo2 = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("(//input[@name='serialNo2'])[" + (j + 1) + "]")
                    ));
                    { serialNo2.click(); serialNo2.clear(); serialNo2.sendKeys(serial[1]); }

                    // ─── Note ─────────────────────────────────────────────────
                    WebElement note1 = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("(//input[@name='note1'])[" + (j + 1) + "]")
                    ));
                    { note1.click(); note1.clear(); note1.sendKeys(serial[2]); }

                    // ─── Box Toggle ───────────────────────────────────────────
                    if (serial[3].equals("true")) {
                        WebElement boxToggle = wait.until(ExpectedConditions.presenceOfElementLocated(
                            By.id("Box-" + j)
                        ));
                        { ((JavascriptExecutor) ds).executeScript("arguments[0].click();", boxToggle); }
                    }

                    // ─── Bill Toggle ──────────────────────────────────────────
                    if (serial[4].equals("true")) {
                        WebElement billToggle = wait.until(ExpectedConditions.presenceOfElementLocated(
                            By.id("bill-" + j)
                        ));
                        { ((JavascriptExecutor) ds).executeScript("arguments[0].click();", billToggle); }
                    }

                    // ─── Kit Toggle ───────────────────────────────────────────
                    if (serial[5].equals("true")) {
                        WebElement kitToggle = wait.until(ExpectedConditions.presenceOfElementLocated(
                            By.id("kit-" + j)
                        ));
                        { ((JavascriptExecutor) ds).executeScript("arguments[0].click();", kitToggle); }
                    }

                    // ─── Is Old Toggle ────────────────────────────────────────
                    if (serial[6].equals("true")) {
                        WebElement isOldToggle = wait.until(ExpectedConditions.presenceOfElementLocated(
                            By.id("idOld-" + j)
                        ));
                        { ((JavascriptExecutor) ds).executeScript("arguments[0].click();", isOldToggle); }
                    }

                    Thread.sleep(300);
                }

                // ─── Save Serial Modal ────────────────────────────────────────
                WebElement saveSerialBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(@class,'chakra-button') and contains(.,'Save')]")
                ));
                { ((JavascriptExecutor) ds).executeScript("arguments[0].click();", saveSerialBtn); }

                // ─── Wait for Modal to Close ──────────────────────────────────
                wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.xpath("//div[contains(@class,'chakra-modal__body')]")
                ));
                Thread.sleep(1000);
                System.out.println("Item " + (i + 1) + " serials saved!");

            } catch (Exception e) {
                System.out.println("No serial modal opened: " + e.getMessage());
            }

            // ─── Type of Supply (after modal closed) ──────────────────────────
            WebElement typeOfSupply = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//div[@id='typeOfSupply']//input[@role='combobox'])[" + (i + 1) + "]")
            ));
            {
                ((JavascriptExecutor) ds).executeScript("arguments[0].scrollIntoView(true);", typeOfSupply);
                Thread.sleep(500);
                ((JavascriptExecutor) ds).executeScript("arguments[0].click();", typeOfSupply);
                Thread.sleep(300);
                typeOfSupply.sendKeys(item[1]);
                typeOfSupply.sendKeys(Keys.ENTER);
            }
            Thread.sleep(500);

            // ─── Qty 1 ────────────────────────────────────────────────────────
            WebElement qty1 = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//input[@name='qty1'])[" + (i + 1) + "]")
            ));
            { qty1.click(); qty1.clear(); qty1.sendKeys(item[2]); }

            // ─── GST With Rate ────────────────────────────────────────────────
            if (!item[3].isEmpty()) {
                WebElement gstWithRate = wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("gstWithRate-" + i)
                ));
                { gstWithRate.click(); gstWithRate.clear(); gstWithRate.sendKeys(item[3]); }
            }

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