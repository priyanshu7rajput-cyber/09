package company.master;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class purchaseserial {

    public static void main(String[] args) throws InterruptedException {

        ChromeDriver ds = new ChromeDriver();

        ds.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(20));

        // ─── OPEN WEBSITE ─────────────────────────────────────────────
        ds.get("https://zeronine.ai/");

        // ─── LOGIN ───────────────────────────────────────────────────
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[text()='Login']")
        )).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//input[@placeholder='Email']")
        )).sendKeys("priyanshu7rajput@gmail.com");

        ds.findElement(By.xpath("//input[@type='password']"))
            .sendKeys("priyanshu7rajput@gmail.com");

        ds.findElement(By.xpath("//button[text()='Sign In']")).click();

        Thread.sleep(4000);

        // ─── PURCHASE MENU ───────────────────────────────────────────
        WebElement purchaseBtn = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.xpath("//span[normalize-space()='Purchase']/ancestor::button")
            )
        );

        ((JavascriptExecutor) ds).executeScript(
            "arguments[0].scrollIntoView(true);",
            purchaseBtn
        );

        ((JavascriptExecutor) ds).executeScript(
            "arguments[0].click();",
            purchaseBtn
        );

        // ─── PURCHASE INVOICE ───────────────────────────────────────
        wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("a[href='/admin/purchase/invoice']")
        )).click();

        // ─── ADD NEW ────────────────────────────────────────────────
        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//span[normalize-space()='Add New']/ancestor::button")
        )).click();

        Thread.sleep(2000);

        // ─── ITEM DATA ──────────────────────────────────────────────
        // {itemName, typeOfSupply, qty1, gstWithRate, itemRate}
        List<String[]> items = Arrays.asList(

            new String[]{
                "CORE X",
                "Goods",
                "10",
                "",
                "100"
            },

            new String[]{
                "IPHONE 11 PRO 256GB GOLD COLOUR",
                "Goods",
                "5",
                "",
                "200"
            },

            new String[]{
                "redmi",
                "Goods",
                "2",
                "",
                "500"
            }
        );

        // ─── SERIAL DATA ────────────────────────────────────────────
        // {serialNo, serialNo2, note1, isBox, isBill, isKit, isOld}

        List<List<String[]>> allSerialItems = new ArrayList<>();

        // ─── ITEM 1 SERIALS ─────────────────────────────────────────
        List<String[]> item1Serials = new ArrayList<>();

        item1Serials.add(new String[]{
            "SN001054324",
            "",
            "Note 1",
            "false",
            "true",
            "false",
            "false"
        });

        item1Serials.add(new String[]{
            "SN002000000000",
            "",
            "Note 2",
            "false",
            "false",
            "false",
            "false"
        });

        allSerialItems.add(item1Serials);

        // ─── ITEM 2 SERIALS ─────────────────────────────────────────
        List<String[]> item2Serials = new ArrayList<>();

        item2Serials.add(new String[]{
            "SN00876554643",
            "SN003B78645368",
            "Note 3",
            "true",
            "false",
            "false",
            "false"
        });

        allSerialItems.add(item2Serials);

        // ─── ITEM 3 SERIALS ─────────────────────────────────────────
        List<String[]> item3Serials = new ArrayList<>();

        item3Serials.add(new String[]{
            "SN004875454546",
            "SN004B",
            "Note 4",
            "false",
            "false",
            "true",
            "true"
        });

        item3Serials.add(new String[]{
            "SN005546456456",
            "SN005B",
            "Note 5",
            "false",
            "false",
            "false",
            "false"
        });

        allSerialItems.add(item3Serials);

        // ─── HEADER FIELDS ──────────────────────────────────────────

        WebElement daybook = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@id='daybookId']//input[@role='combobox']")
            )
        );

        daybook.sendKeys("PURCHASE INVOICE (GST)");
        daybook.sendKeys(Keys.ENTER);

        WebElement transactionDate = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.id("transactionAt")
            )
        );

        transactionDate.click();
        transactionDate.sendKeys(Keys.CONTROL + "a");
        transactionDate.sendKeys(Keys.DELETE);
        transactionDate.sendKeys("05/25/2026");

        WebElement accountDropdown = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@id='accountId']//input[@role='combobox']")
            )
        );

        accountDropdown.click();
        accountDropdown.sendKeys("PRIYA");
        accountDropdown.sendKeys(Keys.ENTER);

        WebElement partyNo = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.id("partyNo")
            )
        );

        partyNo.click();
        partyNo.sendKeys(Keys.CONTROL + "a");
        partyNo.sendKeys(Keys.DELETE);
        partyNo.sendKeys("987");

        // ─── ADD MULTIPLE ITEMS ─────────────────────────────────────
        for (int i = 0; i < items.size(); i++) {

            String[] item = items.get(i);

            System.out.println(
                "Adding item " + (i + 1) + ": " + item[0]
            );

            // ─── ADD ITEM BUTTON ────────────────────────────────────
            if (i > 0) {

                WebElement addItemBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[normalize-space(text())='Add Item']")
                    )
                );

                addItemBtn.click();

                wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                    By.xpath("//div[@id='itemId']//input[@role='combobox']"),
                    i
                ));
            }

            // ─── ITEM DROPDOWN ──────────────────────────────────────
            WebElement itemDropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("(//div[@id='itemId']//input[@role='combobox'])[" + (i + 1) + "]")
                )
            );

            itemDropdown.click();
            itemDropdown.sendKeys(item[0]);
            itemDropdown.sendKeys(Keys.ENTER);

            Thread.sleep(1000);

            // ─── SERIAL MODAL ───────────────────────────────────────
            try {

                wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[@role='dialog']")
                ));

                System.out.println(
                    "Serial modal opened - filling serials..."
                );

                Thread.sleep(500);

                List<String[]> serialItems = allSerialItems.get(i);

                for (int j = 0; j < serialItems.size(); j++) {

                    String[] serial = serialItems.get(j);

                    System.out.println(
                        "Adding serial " + (j + 1)
                    );

                    // ─── ADD ROW BUTTON ──────────────────────────────
                    if (j > 0) {

                        WebElement addRowBtn = wait.until(
                            ExpectedConditions.elementToBeClickable(
                                By.xpath("(//div[@role='dialog']//button[normalize-space(text())='+'])[last()]")
                            )
                        );

                        addRowBtn.click();

                        Thread.sleep(500);
                    }

                    // ─── SERIAL NO ──────────────────────────────────
                    WebElement serialNo = wait.until(
                        ExpectedConditions.elementToBeClickable(
                            By.xpath("(//div[@role='dialog']//input[@name='serialNo'])[" + (j + 1) + "]")
                        )
                    );

                    serialNo.click();
                    serialNo.sendKeys(Keys.CONTROL + "a");
                    serialNo.sendKeys(Keys.DELETE);
                    serialNo.sendKeys(serial[0]);

                    // ─── SERIAL NO 2 ───────────────────────────────
                    WebElement serialNo2 = wait.until(
                        ExpectedConditions.elementToBeClickable(
                            By.xpath("(//div[@role='dialog']//input[@name='serialNo2'])[" + (j + 1) + "]")
                        )
                    );

                    serialNo2.click();
                    serialNo2.sendKeys(Keys.CONTROL + "a");
                    serialNo2.sendKeys(Keys.DELETE);
                    serialNo2.sendKeys(serial[1]);

                    // ─── NOTE ──────────────────────────────────────
                    WebElement note1 = wait.until(
                        ExpectedConditions.elementToBeClickable(
                            By.xpath("(//div[@role='dialog']//input[@name='note1'])[" + (j + 1) + "]")
                        )
                    );

                    note1.click();
                    note1.sendKeys(Keys.CONTROL + "a");
                    note1.sendKeys(Keys.DELETE);
                    note1.sendKeys(serial[2]);

                    // ─── BOX TOGGLE ────────────────────────────────
                    if (serial[3].equals("true")) {

                        WebElement boxToggle = wait.until(
                            ExpectedConditions.presenceOfElementLocated(
                                By.id("Box-" + j)
                            )
                        );

                        ((JavascriptExecutor) ds).executeScript(
                            "arguments[0].click();",
                            boxToggle
                        );
                    }

                    // ─── BILL TOGGLE ───────────────────────────────
                    if (serial[4].equals("true")) {

                        WebElement billToggle = wait.until(
                            ExpectedConditions.presenceOfElementLocated(
                                By.id("bill-" + j)
                            )
                        );

                        ((JavascriptExecutor) ds).executeScript(
                            "arguments[0].click();",
                            billToggle
                        );
                    }

                    // ─── KIT TOGGLE ────────────────────────────────
                    if (serial[5].equals("true")) {

                        WebElement kitToggle = wait.until(
                            ExpectedConditions.presenceOfElementLocated(
                                By.id("kit-" + j)
                            )
                        );

                        ((JavascriptExecutor) ds).executeScript(
                            "arguments[0].click();",
                            kitToggle
                        );
                    }

                    // ─── OLD TOGGLE ────────────────────────────────
                    if (serial[6].equals("true")) {

                        WebElement oldToggle = wait.until(
                            ExpectedConditions.presenceOfElementLocated(
                                By.id("idOld-" + j)
                            )
                        );

                        ((JavascriptExecutor) ds).executeScript(
                            "arguments[0].click();",
                            oldToggle
                        );
                    }

                    Thread.sleep(300);
                }

                // ─── SAVE SERIAL MODAL ────────────────────────────
                WebElement saveSerialBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@role='dialog']//button[contains(.,'Save')]")
                    )
                );

                ((JavascriptExecutor) ds).executeScript(
                    "arguments[0].click();",
                    saveSerialBtn
                );

                wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.xpath("//div[@role='dialog']")
                ));

                System.out.println(
                    "Item " + (i + 1) + " serials saved!"
                );

            } catch (Exception e) {

                System.out.println(
                    "No serial modal opened"
                );
            }

            // ─── TYPE OF SUPPLY ────────────────────────────────────
            WebElement typeOfSupply = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    By.xpath("(//div[@id='typeOfSupply']//input[@role='combobox'])[" + (i + 1) + "]")
                )
            );

            ((JavascriptExecutor) ds).executeScript(
                "arguments[0].scrollIntoView(true);",
                typeOfSupply
            );

            Thread.sleep(500);

            ((JavascriptExecutor) ds).executeScript(
                "arguments[0].click();",
                typeOfSupply
            );

            typeOfSupply.sendKeys(item[1]);
            typeOfSupply.sendKeys(Keys.ENTER);

            // ─── QTY ───────────────────────────────────────────────
            WebElement qty1 = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("(//input[@name='qty1'])[" + (i + 1) + "]")
                )
            );

            qty1.click();
            qty1.sendKeys(Keys.CONTROL + "a");
            qty1.sendKeys(Keys.DELETE);
            qty1.sendKeys(item[2]);

            // ─── GST WITH RATE ────────────────────────────────────
            WebElement gstWithRate = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("(//input[contains(@id,'gstWithRate')])[" + (i + 1) + "]")
                )
            );

            gstWithRate.click();
            gstWithRate.sendKeys(Keys.CONTROL + "a");
            gstWithRate.sendKeys(Keys.DELETE);
            gstWithRate.sendKeys(item[3]);

            // ─── ITEM RATE ────────────────────────────────────────
            WebElement itemRate = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("(//input[contains(@id,'itemRate')])[" + (i + 1) + "]")
                )
            );

            itemRate.click();
            itemRate.sendKeys(Keys.CONTROL + "a");
            itemRate.sendKeys(Keys.DELETE);
            itemRate.sendKeys(item[4]);

            Thread.sleep(500);

            System.out.println(
                "Item " + (i + 1) + " added successfully!"
            );
        }

        // ─── NOTES ─────────────────────────────────────────────────
        WebElement notes = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.id("notes")
            )
        );

        notes.click();
        notes.sendKeys("Multiple records");

        // ─── HDFC AMOUNT ───────────────────────────────────────────
        WebElement hdfcAmount = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//div[normalize-space(text())='hdfc AMOUNT']/ancestor::div[@role='group']//input")
            )
        );

        hdfcAmount.click();
        hdfcAmount.sendKeys(Keys.CONTROL + "a");
        hdfcAmount.sendKeys(Keys.DELETE);
        hdfcAmount.sendKeys("1000");

        // ─── SBI AMOUNT ────────────────────────────────────────────
        WebElement sbiAmount = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//div[normalize-space(text())='SBI AMOUNT']/ancestor::div[@role='group']//input")
            )
        );

        sbiAmount.click();
        sbiAmount.sendKeys(Keys.CONTROL + "a");
        sbiAmount.sendKeys(Keys.DELETE);
        sbiAmount.sendKeys("2000");

        // ─── SAVE INVOICE ──────────────────────────────────────────
        WebElement saveBtn = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector("button.css-16cbcx1")
            )
        );

        ((JavascriptExecutor) ds).executeScript(
            "arguments[0].click();",
            saveBtn
        );

        System.out.println("Invoice saved successfully!");

        Thread.sleep(5000);

    }
}