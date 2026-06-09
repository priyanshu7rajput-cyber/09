package zero;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class customeradd {

	public static void main(String[] args) {
		ChromeDriver ds=new ChromeDriver();
		ds.manage().window().maximize();
		ds.get("https://zeronine.ai/");
		ds.findElement(By.xpath("//button[text()='Login']")).click();
		ds.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("meetfateparaa@gmail.com");
		ds.findElement(By.xpath("//input[@type='password']")).sendKeys("meetfateparaa@gmail.com");
		ds.findElement(By.xpath("//button[text()='Sign In']")).click();

		 WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(20));
	        wait.until(ExpectedConditions.invisibilityOfElementLocated(
	                By.cssSelector(".chakra-modal__content-container")
	        ));
	        WebElement mastersLink = wait.until(
	                ExpectedConditions.presenceOfElementLocated(
	                        By.xpath("//a[@href='/admin/masters/customers']")
	                )
	        );

	        ((JavascriptExecutor) ds).executeScript("arguments[0].scrollIntoView(true);", mastersLink);

	        ((JavascriptExecutor) ds).executeScript("arguments[0].click();", mastersLink);
	        
	        
	        
	        ds.findElement(By.xpath("//button[.//span[text()='Add New']]")).click();
//	        WebElement closeBtn = ds.findElement(By.className("chakra-modal__close-btn"));
//	        closeBtn.click();
	        
	        
		       ds.findElement(By.id("name")).sendKeys("TESTER 1");
		       ds.findElement(By.id("mobile")).sendKeys("1234567890");
		       ds.findElement(By.id("panNo")).sendKeys("ABCDE1234F");
		       ds.findElement(By.id("email")).sendKeys("john.doe@example.com");
		       ds.findElement(By.name("address1")).sendKeys("Address Line 1");
		       ds.findElement(By.name("address2")).sendKeys("Address Line 1");
		       ds.findElement(By.name("pincode")).sendKeys("395007");            
		       WebElement cityInput = ds.findElement(By.id("react-select-2-input"));
		       cityInput.sendKeys("Surat");
		       cityInput.sendKeys(Keys.ENTER);
		       WebElement stateInput = ds.findElement(By.id("react-select-3-input"));
		       stateInput.sendKeys("Gujarat");
		       stateInput.sendKeys(Keys.ENTER);
		       WebElement countryInput = ds.findElement(By.id("react-select-4-input"));
		       countryInput.sendKeys("India");
		       countryInput.sendKeys(Keys.ENTER);
		       WebElement companyType = ds.findElement(By.id("react-select-5-input"));
		       companyType.sendKeys("Private");
		       companyType.sendKeys(Keys.ENTER);
		       WebElement companyInput = ds.findElement(By.id("react-select-7-input"));
		       companyInput.sendKeys("BMW");
		       companyInput.sendKeys(Keys.ENTER);
		       ds.findElement(By.xpath("//label[.//input[@value='payable']]")).click();
		       ds.findElement(By.name("shippingAddress1")).sendKeys("Shipping Address 1");
		       ds.findElement(By.name("shippingPincode")).sendKeys("395007");
		       
		       ds.findElement( By.xpath("//button[normalize-space()='Next →']")).click();
		        WebElement serviceTaxNo = ds.findElement(By.id("serviceTaxNo"));
		        serviceTaxNo.sendKeys("ST123456");

//		       
//		        JavascriptExecutor ps = (JavascriptExecutor) ds;
//		        ps.executeScript(
//		            "document.getElementById('serviceTaxDate').value='2001-01-02';"
//		        );;


		        WebElement msmeDropdown = wait.until(
		                ExpectedConditions.elementToBeClickable(By.id("msmeType")));
		        msmeDropdown.click();

		        WebElement msmeInput = ds.findElement(By.id("react-select-11-input"));
		        msmeInput.sendKeys("Micro");
		        msmeInput.sendKeys(Keys.ENTER);

		    
		        WebElement businessDropdown = ds.findElement(By.id("businessType"));
		        businessDropdown.click();

		        WebElement businessInput = ds.findElement(By.id("react-select-12-input"));
		        businessInput.sendKeys("Proprietorship");
		        businessInput.sendKeys(Keys.ENTER);


		        WebElement interestRate = ds.findElement(By.id("interestRate"));
		        interestRate.sendKeys("10");

		 
		        WebElement compoundDropdown = ds.findElement(By.id("compoundMethod"));
		        compoundDropdown.click();

		        WebElement compoundInput = ds.findElement(By.id("react-select-13-input"));
		        compoundInput.sendKeys("Monthly");
		        compoundInput.sendKeys(Keys.ENTER);

		        WebElement compoundDays = ds.findElement(By.id("compoundDays"));
		        compoundDays.sendKeys("30");
		        
		        ds.findElement( By.xpath("//button[normalize-space()='Next →']")).click();
		        WebElement dropdown = wait.until(
		        	    ExpectedConditions.elementToBeClickable(By.id("react-select-22-input"))
		        	);

		        	// Click + type + select
		        	dropdown.click();
		        	dropdown.sendKeys("Option Name");  // change this
		        	dropdown.sendKeys(Keys.ENTER);
		        
		        JavascriptExecutor js = (JavascriptExecutor) ds;

		        js.executeScript(
		            "let el = document.getElementById('birthDate');" +
		            "el.value = '1995-06-15';" +
		            "el.dispatchEvent(new Event('input', { bubbles: true }));" +
		            "el.dispatchEvent(new Event('change', { bubbles: true }));"
		        );
		        
		        
		        WebElement element = ds.findElement(By.cssSelector("label[for='maritalStatus']"));

		        ((JavascriptExecutor) ds).executeScript("arguments[0].scrollIntoView(true);", element);
		        element.click();


	}

}
