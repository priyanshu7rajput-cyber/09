package zero;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class status1 {

    static ChromeDriver driver;
    static WebDriverWait wait;

    public static void main(String[] args) throws InterruptedException {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://zeronine.ai/");

        driver.findElement(By.xpath("//button[text()='Login']")).click();
        driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("priyanshu7rajput@gmail.com");
        driver.findElement(By.xpath("//input[@type='password']")).sendKeys("priyanshu7rajput@gmail.com");
        driver.findElement(By.xpath("//button[text()='Sign In']")).click();

        Thread.sleep(2000);
        Actions act = new Actions(driver);
        act.sendKeys(Keys.ESCAPE).perform();

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement mastersLink = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[@href='/admin/masters/customers']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", mastersLink);

        WebElement vendorsBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[.//span[normalize-space(text())='Vendors']]")
                )
        );
        vendorsBtn.click();

        // View Button
        WebElement viewBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button.chakra-button svg")
        ));
        viewBtn.click();

        // Wait for modal
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'chakra-modal__body')]")
        ));

        Thread.sleep(1000);

        // Toggle clicks
        clickToggle("name");
        clickToggle("address");
        clickToggle("city");
        clickToggle("state");
        clickToggle("country");
        clickToggle("pincode");
        clickToggle("mobile");
        clickToggle("pan no");
        clickToggle("email");
        clickToggle("gst reg no");
        clickToggle("created at");
        clickToggle("glgroupname");
        clickToggle("amt");
        clickToggle("status");
    }

    // ✅ Method OUTSIDE main
    public static void clickToggle(String fieldName) {
        WebElement toggle = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[.//label[text()='" + fieldName + "']]//div[contains(@class,'inline-flex')]")
                )
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", toggle);
    }
}