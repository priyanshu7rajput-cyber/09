package company;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

public class amountcheck {

    public static void main(String[] args) {

        WebDriver ds = new ChromeDriver();
        ds.manage().window().maximize();
        ds.get("https://zeronine.ai/");

        WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(20));

        // ================================
        // 🔐 LOGIN
        // ================================
        ds.findElement(By.xpath("//button[text()='Login']")).click();
        ds.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("09mobiledata@gmail.com");
        ds.findElement(By.xpath("//input[@type='password']")).sendKeys("7203090909");
        ds.findElement(By.xpath("//button[text()='Sign In']")).click();

        // ================================
        // ❌ POPUP HANDLE
        // ================================
        try {
            WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[@aria-label='Close']")));
            closeBtn.click();
        } catch (Exception e) {
            System.out.println("No popup found");
        }

        Actions act = new Actions(ds);

        // ================================
        // 📊 OPEN REPORT (ALT + R)
        // ================================
        act.keyDown(Keys.ALT).sendKeys("r").keyUp(Keys.ALT).perform();

        WebElement balanceSheet = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("report-card-balance-sheet")));

        ((JavascriptExecutor) ds).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", balanceSheet);

        ((JavascriptExecutor) ds).executeScript(
                "arguments[0].click();", balanceSheet);

        // ================================
        // ⏳ WAIT FOR TABLE
        // ================================
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table")));

        // ================================
        // 💰 GET TOTAL ROW
        // ================================
        List<WebElement> totalRow = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//tr[td[normalize-space()='Total:']]/td")
                ));

        String liabilityText = totalRow.get(1).getText();
        String assetText = totalRow.get(4).getText();

        double liabilityTotal = parseAmount(liabilityText);
        double assetTotal = parseAmount(assetText);

        // ================================
        // ⚠️ GET DIFFERENCE
        // ================================
        WebElement diffElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//td[contains(text(),'Difference')]/following-sibling::td")
                ));

        double difference = parseAmount(diffElement.getText());

        // ================================
        // 🖥️ PRINT OUTPUT
        // ================================
        System.out.println("\n========= BALANCE SHEET VALIDATION =========");

        System.out.printf("Liability Total  : %,.2f%n", liabilityTotal);
        System.out.printf("Assets Total     : %,.2f%n", assetTotal);

        if (Math.abs(liabilityTotal - assetTotal) < 0.01) {
            System.out.println("STATUS           : ✅ MATCHED");
        } else {
            System.out.println("STATUS           : ❌ MISMATCH");
        }

        System.out.println("--------------------------------------------");

        System.out.printf("Difference Value : %,.2f%n", difference);

        if (Math.abs(difference) < 0.01) {
            System.out.println("DIFFERENCE STATUS: ✅ CORRECT (0)");
        } else {
            System.out.println("DIFFERENCE STATUS: ❌ ERROR (NOT ZERO)");
        }

        System.out.println("============================================\n");

        // ================================
        // 🛑 TEST RESULT (NO AUTO CLOSE)
        // ================================
        if (Math.abs(liabilityTotal - assetTotal) >= 0.01 || Math.abs(difference) >= 0.01) {
            System.out.println("❌ TEST FAILED (Browser will stay open)");
        } else {
            System.out.println("✅ TEST PASSED");
        }

        // ================================
        // ⏸ OPTIONAL MANUAL CLOSE
        // ================================
        System.out.println("\nPress ENTER to close browser...");
        try {
            System.in.read();   // wait for user input
        } catch (Exception e) {
        }

        ds.quit(); // close only after ENTER
    }

    // ================================
    // 🔧 SAFE PARSE METHOD
    // ================================
    public static double parseAmount(String text) {
        if (text == null) return 0;

        String cleaned = text.replaceAll("[^0-9.]", "").trim();

        if (cleaned.isEmpty()) return 0;

        return Double.parseDouble(cleaned);
    }
}