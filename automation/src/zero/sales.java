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

public class sales {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver ds=new ChromeDriver();
		ds.manage().window().maximize();
		ds.get("https://zeronine.ai/");
		ds.getCurrentUrl();
		ds.findElement(By.xpath("//button[text()='Login']")).click();
		ds.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("priyanshu7rajput@gmail.com");
		ds.findElement(By.xpath("//input[@type='password']")).sendKeys("priyanshu7rajput@gmail.com");
		ds.findElement(By.xpath("//button[text()='Sign In']")).click();
		
		Thread.sleep(2000);
		Actions act = new Actions(ds);
		act.sendKeys(Keys.ESCAPE).perform();
		
		WebDriverWait wait = new WebDriverWait(ds, Duration.ofSeconds(10));
		WebElement salesBtn = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//span[normalize-space(text())='Sales']/ancestor::button")
		    ));
		
		WebDriverWait wait2 = new WebDriverWait(ds, Duration.ofSeconds(10));
		    salesBtn.click();
		    WebElement invoiceLink = wait2.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//a[@href='/admin/sales/invoice']")
		        ));
		        invoiceLink.click();		
		
        WebElement addNewBtn = wait.until(ExpectedConditions.elementToBeClickable(
        	    By.xpath("//span[normalize-space(text())='Add New']/ancestor::button")
        	));
        	addNewBtn.click();
		        	
		  WebElement daybookDropdown = wait.until(ExpectedConditions.elementToBeClickable(
				  By.id("react-select-2-input")
		        	));
		        { daybookDropdown.click(); daybookDropdown.sendKeys("SALES INVOICE (GST)"); }
		        
		       
		  WebElement docNo = wait.until(ExpectedConditions.elementToBeClickable(
		                By.id("docno")
		            ));
		            { docNo.click(); docNo.sendKeys("7"); }
        WebElement transactionDate = wait.until(ExpectedConditions.elementToBeClickable(
                By.id("transactionAt")
            ));
            { transactionDate.click(); transactionDate.sendKeys("05/21/2026"); }
            
            WebElement accountDropdown = wait.until(ExpectedConditions.elementToBeClickable(
            	    By.id("react-select-3-input")
            	));
            	{ accountDropdown.click(); accountDropdown.sendKeys("ROYAL"); accountDropdown.sendKeys(Keys.ENTER); }
            	
           // 	ADD NEW ACCOUNT
//            	WebElement yesButton = wait.until(ExpectedConditions.elementToBeClickable(
//            		    By.xpath("//button[normalize-space()='Yes']")
//            		));
//
//            		((JavascriptExecutor) ds).executeScript("arguments[0].click();", yesButton);
//            		
//            		// ─── Save & Finish Button Click ──────────────────────────────────────────────
//            		WebElement saveFinishBtn = wait.until(ExpectedConditions.elementToBeClickable(
//            		    By.xpath("//button[.//div[contains(normalize-space(),'Save & Finish')]]")
//            		));
//
//            		((JavascriptExecutor) ds).executeScript("arguments[0].click();", saveFinishBtn);
            WebElement itemDropdown = wait.until(ExpectedConditions.elementToBeClickable(
            	    By.id("react-select-7-input")
            	));
            	{ 
            	    itemDropdown.click(); 
            	    itemDropdown.sendKeys("Core X");
            	    itemDropdown.sendKeys(Keys.ENTER);
            	}
            
            	Thread.sleep(2000);

            	WebElement rowCheckbox = wait.until(ExpectedConditions.elementToBeClickable(
            	    By.xpath("//td[text()='Core X']/preceding-sibling::td//span[@class='chakra-checkbox__control css-lvrc8x']")
            	));
            	{ rowCheckbox.click(); }

            	Thread.sleep(2000);

            	String pageSource = ds.getPageSource();
            	System.out.println("Serial found: " + pageSource.contains("Serial"));
            	System.out.println("Add found: "    + pageSource.contains("Add"));

            	WebElement addSerialBtn = wait.until(ExpectedConditions.elementToBeClickable(
            	    By.xpath("//button[contains(@class,'chakra-button') and contains(.,'Serial')]")
            	));
            	{ addSerialBtn.click(); }
            	
            	Thread.sleep(500);
	        WebElement itemRate = wait.until(ExpectedConditions.elementToBeClickable(
	                By.id("itemRate-0")
	            ));
	            { itemRate.click(); itemRate.sendKeys("20000"); }
	            
//            WebElement transportDropdown = wait.until(ExpectedConditions.elementToBeClickable(
//                    By.id("react-select-8-input")
//                ));
//                { transportDropdown.click(); transportDropdown.sendKeys("SUPER FAST"); }
//                WebElement vehicleDropdown = wait.until(ExpectedConditions.elementToBeClickable(
//                        By.id("react-select-9-input")
//                    ));
//                    { vehicleDropdown.click(); vehicleDropdown.sendKeys("SP 125"); }
                    WebElement notes = wait.until(ExpectedConditions.elementToBeClickable(
                            By.id("notes")
                        ));
                        { notes.click(); notes.sendKeys("HELLO I AM NEW USER FOR TEST SALES RECORDS "); }
                        
                        
//                        WebElement discountPerc = wait.until(ExpectedConditions.elementToBeClickable(
//                                By.xpath("(//td[text()='(-)Discount']/following-sibling::td//input[@name='percentage'])[1]")
//                            ));
//                            { discountPerc.click(); discountPerc.sendKeys("5"); }
//                            WebElement cashBookAmount = wait.until(ExpectedConditions.elementToBeClickable(
//                                    By.xpath("//div[normalize-space(text())='CASH BOOK AMOUNT']/ancestor::div[@role='group']//input")
//                                ));
//                                { cashBookAmount.click(); cashBookAmount.sendKeys("10000"); }
                                
                                
                                WebElement exchangeBtn = wait.until(ExpectedConditions.elementToBeClickable(
                                        By.xpath("//button[normalize-space(text())='Exchange']")
                                    ));
                                    { exchangeBtn.click(); }
                                    

                                 // ─── Debug: Check page source ─────────────────────────────────────────────────
                                    Thread.sleep(3000);
                                 // ─── React Select 10 Dropdown ─────────────────────────────────────────────────
                                    WebElement select10 = wait.until(ExpectedConditions.elementToBeClickable(
                                        By.id("react-select-10-input")
                                    ));
                                    { select10.click(); select10.sendKeys("REDMI"); select10.sendKeys(Keys.ENTER); }
                                    
                                    
	                         	WebElement modalRate = wait.until(ExpectedConditions.elementToBeClickable(
	                            		    By.id("itemRate")
	                            		));
	                            		{ modalRate.click(); modalRate.sendKeys("18000"); }
                                		
             
                    			WebElement serialNo1 = wait.until(ExpectedConditions.elementToBeClickable(
                    				    By.id("serialNo")
                    				));
                    				{ serialNo1.click(); serialNo1.sendKeys("497856120955"); }
                				WebElement modalSaveBtn = wait.until(ExpectedConditions.elementToBeClickable(
                					    By.xpath("//footer[contains(@class,'chakra-modal__footer')]//button[normalize-space(text())='Save']")
                					));
                					{ ((JavascriptExecutor) ds).executeScript("arguments[0].click();", modalSaveBtn); }
                					
                					
// ----------------------------------------------------------------------------------------------------------------------------------------------------
         
				
                					
	}

}
