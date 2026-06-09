package zero;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class status {

    public static void main(String[] args) throws InterruptedException {

        ChromeDriver ds = new ChromeDriver();
        ds.manage().window().maximize();
        ds.get("https://zeronine.ai/");
        ds.findElement(By.xpath("//button[text()='Login']")).click();
        ds.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("priyanshu7rajput@gmail.com");
        ds.findElement(By.xpath("//input[@type='password']")).sendKeys("priyanshu7rajput@gmail.com");
        ds.findElement(By.xpath("//button[text()='Sign In']")).click();

        Thread.sleep(2000);
        Actions act = new Actions(ds);
        act.sendKeys(Keys.ESCAPE).perform();

        WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(15));

        WebElement mastersLink = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[@href='/admin/masters/customers']")));
        ((JavascriptExecutor) ds).executeScript("arguments[0].click();", mastersLink);

        // ── Click the Eye (column visibility) button ──────────────────────
        WebElement eyeButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("button.chakra-button.css-18xpkbw")
                )
        );
        eyeButton.click();

        Thread.sleep(1000); // wait for panel to open

        // ── Enable specific hidden columns ────────────────────────────────
        enableColumn(ds, wait, "address");
        enableColumn(ds, wait, "city");
        enableColumn(ds, wait, "state");
        enableColumn(ds, wait, "country");
        enableColumn(ds, wait, "email");

        // ── Disable specific visible columns ──────────────────────────────
        // disableColumn(ds, wait, "amt");

        // ── Print status of all columns ───────────────────────────────────
        printAllColumnStatuses(ds);

        Thread.sleep(2000);
        ds.quit();
    }

    // ── Click toggle for a column by label name ───────────────────────────
    public static void clickToggleByLabel(WebDriver ds, WebDriverWait wait, String columnName) {
        WebElement toggle = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[translate(normalize-space(text())," +
                         "'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='" +
                         columnName.toLowerCase() + "']" +
                         "/ancestor::div[contains(@class,'group')]" +
                         "//div[contains(@class,'rounded-full') and contains(@class,'inline-flex')]")
        ));
        ((JavascriptExecutor) ds).executeScript("arguments[0].click();", toggle);
    }

    // ── Check if a column is currently Visible ────────────────────────────
    public static boolean isColumnVisible(WebDriver ds, String columnName) {
        try {
            WebElement statusEl = ds.findElement(
                    By.xpath("//label[translate(normalize-space(text())," +
                             "'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='" +
                             columnName.toLowerCase() + "']" +
                             "/ancestor::div[contains(@class,'group')]" +
                             "//div[contains(@class,'text-xs')]")
            );
            return statusEl.getText().trim().equalsIgnoreCase("Visible");
        } catch (Exception e) {
            System.out.println("Column not found: " + columnName);
            return false;
        }
    }

    // ── Enable a column only if it's currently Hidden ─────────────────────
    public static void enableColumn(WebDriver ds, WebDriverWait wait, String columnName) {
        if (!isColumnVisible(ds, columnName)) {
            System.out.println("Enabling column: " + columnName);
            clickToggleByLabel(ds, wait, columnName);
        } else {
            System.out.println("Column already visible: " + columnName);
        }
    }

    // ── Disable a column only if it's currently Visible ───────────────────
    public static void disableColumn(WebDriver ds, WebDriverWait wait, String columnName) {
        if (isColumnVisible(ds, columnName)) {
            System.out.println("Disabling column: " + columnName);
            clickToggleByLabel(ds, wait, columnName);
        } else {
            System.out.println("Column already hidden: " + columnName);
        }
    }

    // ── Enable ALL hidden columns at once ─────────────────────────────────
    public static void enableAllColumns(WebDriver ds, WebDriverWait wait) {
        List<WebElement> hiddenToggles = ds.findElements(
                By.xpath("//div[contains(@class,'text-xs') and normalize-space(text())='Hidden']" +
                         "/ancestor::div[contains(@class,'group')]" +
                         "//div[contains(@class,'rounded-full') and contains(@class,'inline-flex')]")
        );
        System.out.println("Enabling " + hiddenToggles.size() + " hidden columns...");
        for (WebElement toggle : hiddenToggles) {
            wait.until(ExpectedConditions.elementToBeClickable(toggle));
            ((JavascriptExecutor) ds).executeScript("arguments[0].click();", toggle);
        }
    }

    // ── Print Visible/Hidden status of all columns ────────────────────────
    public static void printAllColumnStatuses(WebDriver ds) {
        List<WebElement> allCards = ds.findElements(
                By.xpath("//div[contains(@class,'grid')]//div[contains(@class,'group')]")
        );
        System.out.println("\n── Column Visibility Status ──────────────");
        for (WebElement card : allCards) {
            try {
                String label = card.findElement(By.tagName("label")).getText().trim();
                String status = card.findElement(
                        By.xpath(".//div[contains(@class,'text-xs')]")).getText().trim();
                System.out.printf("%-20s : %s%n", label, status);
            } catch (Exception ignored) {}
        }
        System.out.println("──────────────────────────────────────────\n");
        
        
        
 

    }
}