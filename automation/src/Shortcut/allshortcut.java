package Shortcut;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class allshortcut {

	public static void main(String[] args) throws AWTException, InterruptedException {
		ChromeDriver ds=new ChromeDriver();
		ds.manage().window().maximize();
		ds.get("https://zeronine.ai/");
		ds.getCurrentUrl();
		ds.findElement(By.xpath("//button[text()='Login']")).click();
		ds.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("priyanshu7rajput@gmail.com");
		ds.findElement(By.xpath("//input[@type='password']")).sendKeys("priyanshu7rajput@gmail.com");
		ds.findElement(By.xpath("//button[text()='Sign In']")).click();
		
		WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(30));
		
		Thread.sleep(3000);
		Actions act = new Actions(ds);
		act.sendKeys(Keys.ESCAPE).perform();
		act.sendKeys(Keys.ESCAPE).perform();
		act.sendKeys(Keys.ESCAPE).perform();
		act.sendKeys(Keys.ESCAPE).perform();
		act.sendKeys(Keys.ESCAPE).perform();
		

		// wait for modal to appear
		wait.until(ExpectedConditions.visibilityOfElementLocated(
		    By.cssSelector(".chakra-modal__content")
		));

		// wait for toast (if any) to disappear
		wait.until(ExpectedConditions.invisibilityOfElementLocated(
		    By.cssSelector(".Toastify__toast")
		));

		// wait until close button clickable
		WebElement close = wait.until(ExpectedConditions.elementToBeClickable(
		    By.cssSelector("button[aria-label='Close']")
		));

		close.click();
		
		 
		 
		
	        act.keyDown(Keys.ALT)
	           .sendKeys("m")
	           .keyUp(Keys.ALT)
	           .perform();
	        act.sendKeys("c").perform();
	        act.sendKeys("v").perform();
	        act.sendKeys("a").perform();
	        act.sendKeys("i").perform();
	        act.sendKeys("ll").perform();
	        act.sendKeys("g").perform();
	        act.sendKeys("d").perform();
	        act.sendKeys("b").perform();
	        act.sendKeys("t").perform();
	        act.sendKeys("o").perform();
	        
	        
	        
	        
	        act.keyDown(Keys.ALT)
	           .sendKeys("r")
	           .keyUp(Keys.ALT)
	           .perform();
	        act.keyDown(Keys.CONTROL)
	           .sendKeys("b")
	           .keyUp(Keys.CONTROL)
	           .perform();
	        act.keyDown(Keys.CONTROL)
	           .sendKeys("i")
	           .keyUp(Keys.CONTROL)
	           .perform();
	        act.keyDown(Keys.SHIFT)
	           .sendKeys("s")
	           .keyUp(Keys.SHIFT)
	           .perform();
	        act.keyDown(Keys.SHIFT)
	           .sendKeys("p")
	           .keyUp(Keys.SHIFT)
	           .perform();
	        
	        act.sendKeys(Keys.ESCAPE).perform();
	        act.sendKeys(Keys.ESCAPE).perform();
	        act.sendKeys(Keys.ESCAPE).perform();
	        act.sendKeys(Keys.ESCAPE).perform();

	        act.keyDown(Keys.ALT)
	           .sendKeys("s")
	           .keyUp(Keys.ALT)
	           .perform();
	        
	        act.sendKeys("i").perform();
	        act.sendKeys("+").perform();
	        act.sendKeys(Keys.ESCAPE).perform();
	        act.sendKeys(Keys.ESCAPE).perform();
	        
	        act.sendKeys("r").perform();
	        act.sendKeys("+").perform();
	        act.sendKeys(Keys.ESCAPE).perform();
	        act.sendKeys(Keys.ESCAPE).perform();
	        
	        act.keyDown(Keys.ALT)
	           .sendKeys("p")
	           .keyUp(Keys.ALT)
	           .perform();
	        act.sendKeys("i").perform();
	        act.sendKeys("+").perform();
	        act.sendKeys(Keys.ESCAPE).perform();
	        act.sendKeys(Keys.ESCAPE).perform();
	        
	        act.sendKeys("r").perform();
	        act.sendKeys("+").perform();
	        act.sendKeys(Keys.ESCAPE).perform();
	        act.sendKeys(Keys.ESCAPE).perform();
	        
	        act.keyDown(Keys.ALT)
	           .sendKeys("i")
	           .keyUp(Keys.ALT)
	           .perform();
	        act.sendKeys("i").perform();
	        act.sendKeys("r").perform();
	        act.sendKeys("s").perform();
	        
	        act.keyDown(Keys.ALT)
	           .sendKeys("c")
	           .keyUp(Keys.ALT)
	           .perform();
	        
	        act.keyDown(Keys.ALT)
	           .sendKeys("b")
	           .keyUp(Keys.ALT)
	           .perform();
	        
	        act.keyDown(Keys.ALT)
	           .sendKeys("j")
	           .keyUp(Keys.ALT)
	           .perform();
	        
	        act.sendKeys("os").perform();
	        act.sendKeys("ii").perform();
	        
	        
	        
	        act.keyDown(Keys.ALT)
	           .sendKeys("D")
	           .keyUp(Keys.ALT)
	           .perform();

//	        Thread.sleep(2000);

	        
	        Robot robot = new Robot();        
	        robot.keyPress(KeyEvent.VK_CONTROL);
	        robot.keyPress(KeyEvent.VK_SPACE);

	        robot.keyRelease(KeyEvent.VK_SPACE);
	        robot.keyRelease(KeyEvent.VK_CONTROL);
	  
//	        ds.close();
		
	}

}
