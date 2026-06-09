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

public class zero {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver ds=new ChromeDriver();
		ds.manage().window().maximize();
		ds.get("https://zeronine.ai/");
		ds.findElement(By.xpath("//button[text()='Login']")).click();
		ds.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("priyanshu7rajput@gmail.com");
		ds.findElement(By.xpath("//input[@type='password']")).sendKeys("priyanshu7rajput@gmail.com");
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
	        
	        
	       ds.findElement(By.xpath("//button[.//span[text()='Vendors']]")).click();
	       ds.findElement(By.xpath("//button[.//span[text()='All Account']]")).click();
	       ds.findElement(By.xpath("//button[.//span[text()='Items']]")).click();
	       ds.findElement(By.xpath("//button[.//span[text()='Group']]")).click();
	       ds.findElement(By.xpath("//button[.//span[text()='Daybook']]")).click();
	       ds.findElement(By.xpath("//button[.//span[text()='Bank Branch']]")).click();
	       ds.findElement(By.xpath("//button[.//span[text()='Transport']]")).click();
	       ds.findElement(By.xpath("//button[.//span[text()='Other']]")).click();
	       
//	       ADD NEW DATA FOR CUSTOMER
	       ds.findElement(By.xpath("//button[.//span[text()='Customers']]")).click();
	       ds.findElement(By.xpath("//button[.//span[text()='Add New']]")).click();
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

	       
	        WebElement serviceTaxDate = ds.findElement(By.id("serviceTaxDate"));
	        serviceTaxDate.sendKeys("2024-01-01");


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
	        
	        WebElement bloodGroupInput = ds.findElement(By.id("react-select-14-input"));
	        bloodGroupInput.sendKeys("A+"); // Example value
////	        bloodGroupInput.submit(); // Or press Enter if needed
//
////	        ds.findElement(By.id("openFormBtn")).click(); // VERY IMPORTANT
////
////	        Thread.sleep(2000); // give time to render
////
////	        ds.findElement(By.id("birthDate")).sendKeys("2026-04-01");
//	        // 3. Toggle Marital Status
////	        WebElement maritalStatus = ds.findElement(By.id("maritalStatus"));
////	        if(!maritalStatus.isSelected()) {
////	            maritalStatus.click();
////	        }
//
////	        // 4. Fill Anniversary Date
////	        ds.findElement(By.id("anniversaryDate")).sendKeys("2026-04-01");

	        // 5. Select Broker Id (react-select)
	        WebElement brokerIdInput = ds.findElement(By.id("react-select-15-input"));
	        brokerIdInput.sendKeys("BR123");
	        brokerIdInput.submit();

	        // 6. Select Transport
	        WebElement transportInput = ds.findElement(By.id("react-select-16-input"));
	        transportInput.sendKeys("Transport1");
	        transportInput.submit();

	        // 7. Select Bank
	        WebElement bankInput = ds.findElement(By.id("react-select-17-input"));
	        bankInput.sendKeys("BankName");
	        bankInput.submit();

	        // 8. Select Sales Representative
	        WebElement salesRepInput = ds.findElement(By.id("react-select-18-input"));
	        salesRepInput.sendKeys("John Doe");
	        salesRepInput.submit();

	        // 9. Select Haste Id
	        WebElement hasteIdInput = ds.findElement(By.id("react-select-19-input"));
	        hasteIdInput.sendKeys("HASTE001");
	        hasteIdInput.submit();

	        // 10. Fill Notes
	        ds.findElement(By.id("notes")).sendKeys("Note 1");
	        ds.findElement(By.id("notes1")).sendKeys("Note 2");
	        ds.findElement(By.id("notes2")).sendKeys("Note 3");

	        // 11. Toggle Status (already checked by default)
	        WebElement statusSwitch = ds.findElement(By.id("status"));
	        if(!statusSwitch.isSelected()) {
	            statusSwitch.click();
	        }

	        // 12. Toggle Blacklisted
	        WebElement blacklistSwitch = ds.findElement(By.id("isBlacklisted"));
	        if(!blacklistSwitch.isSelected()) {
	            blacklistSwitch.click();
	        }

	        // 13. Fill Sync Code
	        ds.findElement(By.id("syncCode")).sendKeys("SYNC123");
	        
	        ds.findElement( By.xpath("//button[normalize-space()='Next →']")).click();
	        
	        ds.findElement(By.id("code")).sendKeys("C001");
	        ds.findElement(By.id("shortName")).sendKeys("ShortName");
	        ds.findElement(By.id("aliasName")).sendKeys("Alias");
	        ds.findElement(By.id("printName")).sendKeys("Print Name");
	        ds.findElement(By.id("ownerName")).sendKeys("Owner Name");
	        ds.findElement(By.id("contactPerson")).sendKeys("Contact Person");
	        ds.findElement(By.id("originalValue")).sendKeys("1000");

	        ds.findElement(By.id("defaultDueDays")).sendKeys("10");
	        ds.findElement(By.id("extraDueDays")).sendKeys("5");
	        ds.findElement(By.id("discForSale")).sendKeys("2");
	        ds.findElement(By.id("discForPurchase")).sendKeys("3");

	        // ----------- GROUP ID -----------

	        ds.findElement(By.id("groupId")).click();
	        

	        ds.findElement(By.xpath("(//input[@aria-autocomplete='list'])[1]"))
	          .sendKeys("Your Group Name");

	        
	        ds.findElement(By.xpath("//div[contains(@class,'option')]")).click();

	        // ----------- REFERRED BY -----------

	        ds.findElement(By.id("referredById")).click();
	       
	        ds.findElement(By.xpath("(//input[@aria-autocomplete='list'])[2]"))
	          .sendKeys("Reference Name");



	        ds.findElement(By.xpath("//div[contains(@class,'option')]")).click();
//	        ds.quit();
	}

}
