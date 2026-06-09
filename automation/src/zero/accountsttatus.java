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

public class accountsttatus {

    public static void main(String[] args) throws InterruptedException {

        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://zeronine.ai/");

        // ── Login ─────────────────────────────────────────────
        driver.findElement(By.xpath("//button[text()='Login']")).click();
        driver.findElement(By.xpath("//input[@placeholder='Email']"))
                .sendKeys("priyanshu7rajput@gmail.com");
        driver.findElement(By.xpath("//input[@type='password']"))
                .sendKeys("priyanshu7rajput@gmail.com");
        driver.findElement(By.xpath("//button[text()='Sign In']")).click();

        Thread.sleep(2000);

        // Close popup (ESC)
        new Actions(driver).sendKeys(Keys.ESCAPE).perform();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // ── Go to Customers ───────────────────────────────────
        WebElement mastersLink = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[@href='/admin/masters/customers']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", mastersLink);

    	WebElement allAccountTab = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[contains(.,'All Account')]")));
		allAccountTab.click();


        // ── Click Eye (Column Visibility) Button ──────────────
        WebElement eyeButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[.//svg[@viewBox='0 0 16 16']]")));
        eyeButton.click();

        // ── Wait for Modal / Panel to Open ────────────────────
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[text()='name']")));

        // ── Enable some columns ───────────────────────────────
        enableColumn(driver, wait, "address");
        enableColumn(driver, wait, "city");
        enableColumn(driver, wait, "state");
        enableColumn(driver, wait, "country");
        enableColumn(driver, wait, "email");

        // ── Disable example ───────────────────────────────────
        disableColumn(driver, wait, "amt");

        // ── Print all column statuses ─────────────────────────
        printAllColumnStatuses(driver);

        Thread.sleep(2000);
        driver.quit();
    }

    // ── Click toggle using label ─────────────────────────────
    public static void clickToggleByLabel(WebDriver driver, WebDriverWait wait, String columnName) {
        WebElement toggle = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[translate(normalize-space(text())," +
                        "'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='" +
                        columnName.toLowerCase() + "']" +
                        "/ancestor::div[contains(@class,'group')]" +
                        "//div[contains(@class,'inline-flex')]")
        ));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", toggle);
    }

    // ── Check Visible/Hidden ─────────────────────────────────
    public static boolean isColumnVisible(WebDriver driver, String columnName) {
        try {
            WebElement statusEl = driver.findElement(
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

    // ── Enable column ────────────────────────────────────────
    public static void enableColumn(WebDriver driver, WebDriverWait wait, String columnName) {
        if (!isColumnVisible(driver, columnName)) {
            System.out.println("Enabling: " + columnName);
            clickToggleByLabel(driver, wait, columnName);
        } else {
            System.out.println("Already Visible: " + columnName);
        }
    }

    // ── Disable column ───────────────────────────────────────
    public static void disableColumn(WebDriver driver, WebDriverWait wait, String columnName) {
        if (isColumnVisible(driver, columnName)) {
            System.out.println("Disabling: " + columnName);
            clickToggleByLabel(driver, wait, columnName);
        } else {
            System.out.println("Already Hidden: " + columnName);
        }
    }

    // ── Enable all hidden columns ────────────────────────────
    public static void enableAllColumns(WebDriver driver, WebDriverWait wait) {
        List<WebElement> hiddenToggles = driver.findElements(
                By.xpath("//div[contains(@class,'text-xs') and text()='Hidden']" +
                        "/ancestor::div[contains(@class,'group')]" +
                        "//div[contains(@class,'inline-flex')]")
        );

        System.out.println("Enabling " + hiddenToggles.size() + " hidden columns...");

        for (WebElement toggle : hiddenToggles) {
            wait.until(ExpectedConditions.elementToBeClickable(toggle));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", toggle);
        }
    }

    // ── Print all statuses ───────────────────────────────────
    public static void printAllColumnStatuses(WebDriver driver) {
        List<WebElement> cards = driver.findElements(
                By.xpath("//div[contains(@class,'grid')]//div[contains(@class,'group')]")
        );

        System.out.println("\n── Column Status ─────────────");

        for (WebElement card : cards) {
            try {
                String label = card.findElement(By.tagName("label")).getText().trim();
                String status = card.findElement(
                        By.xpath(".//div[contains(@class,'text-xs')]"))
                        .getText().trim();

                System.out.printf("%-20s : %s%n", label, status);

            } catch (Exception ignored) {
            }
        }

        System.out.println("─────────────────────────────\n");
    }
}