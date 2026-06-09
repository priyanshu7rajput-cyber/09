package company;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;  // ✅ Correct List

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;  // ✅ Selenium's
import org.openqa.selenium.TimeoutException;        // ✅ Selenium's
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class newcompanys {

    public static void main(String[] args) throws InterruptedException {
        ChromeDriver ds = new ChromeDriver();
        ds.manage().window().maximize();
        ds.get("http://localhost:3000/");
        ds.findElement(By.xpath("//button[text()='Login']")).click();
        ds.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("priyanshu7rajput@gmail.com");
        ds.findElement(By.xpath("//input[@type='password']")).sendKeys("priyanshu7rajput@gmail.com");
        ds.findElement(By.xpath("//button[text()='Sign In']")).click();

        Thread.sleep(2000);
        Actions act = new Actions(ds);
        act.sendKeys(Keys.ESCAPE).perform();

        WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(10));

        // ✅ Correct List usage
        List<String> profileNames = Arrays.asList(
                "Rajput",
                "PRIYANSHU RAJPUT",
                "SSWEB CREATION",
                "STRYKER CREATION"
        );

        WebElement profileCard = null;

        for (String name : profileNames) {
            try {
                System.out.println("Trying to find profile: " + name);

                WebDriverWait shortWait = new WebDriverWait(ds, Duration.ofSeconds(5));
                profileCard = shortWait.until(ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//p[text()='" + name + "']/ancestor::div[contains(@class,'cursor-pointer')]")
                ));

                System.out.println("✅ Profile found: " + name);
                break;

            } catch (TimeoutException | NoSuchElementException e) {
                System.out.println("❌ Profile not found: " + name + ", trying next...");
            }
        }

        // Click if found
        if (profileCard != null) {
            ((JavascriptExecutor) ds).executeScript("arguments[0].click();", profileCard);
            System.out.println("✅ Profile clicked successfully");
        } else {
            throw new RuntimeException("❌ None of the profiles found: " + profileNames);
        }
        
        WebElement company = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//p[text()='PRIYANSHU RAJPUT']")
        ));

        company.click();
        
        System.out.println("🚀 Script completed");
        
        
 
        
    }
}