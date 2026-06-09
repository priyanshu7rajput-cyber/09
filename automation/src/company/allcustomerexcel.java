package company;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class allcustomerexcel {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver ds = new ChromeDriver();
        ds.manage().window().maximize();
        ds.get("https://zeronine.ai/");
        
        ds.findElement(By.xpath("//button[text()='Login']")).click();
        ds.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("priyanshu7rajput@gmail.com");
        ds.findElement(By.xpath("//input[@type='password']")).sendKeys("priyanshu7rajput@gmail.com");
        ds.findElement(By.xpath("//button[text()='Sign In']")).click();

        Thread.sleep(3000);
        Actions act = new Actions(ds);
        act.sendKeys(Keys.ESCAPE).perform();
        
        WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(10));
        WebElement mastersLink = wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//a[@href='/admin/masters/customers']")));
		((JavascriptExecutor) ds).executeScript("arguments[0].click();", mastersLink);
		
		
		// ================= All Account =================
		WebElement allAccountTab = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[contains(.,'All Account')]")));
		allAccountTab.click();
				


	}

}
