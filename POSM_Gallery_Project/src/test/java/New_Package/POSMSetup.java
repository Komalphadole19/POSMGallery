package New_Package;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class POSMSetup {	
	public static WebDriver adminDriver;
	public static WebDriver webDriver;
	
	@BeforeClass
	 public void openURL()   throws Exception{
		 System.setProperty("webdriver.chrome.driver",  "F:\\Webappzap_Auto_Setup\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		 adminDriver = new ChromeDriver();
		 adminDriver.manage().window().maximize();
		 adminDriver.get("https://posmadmin.wazl.in/login");
		 adminDriver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 adminDriver.findElement(By.id("email")).sendKeys("admin@gmail.com");
		 adminDriver.findElement(By.id("password")).sendKeys("123456");
	
		 adminDriver.findElement(By.xpath("//button[@type='submit']")).click();
		 Thread.sleep(3000);
	}
	@Test
     public void VerifyHomeTitle() throws Exception{
    	 WebElement SuccessMessage = adminDriver.findElement(By.xpath("/html/body/app-root/div/div[2]/div[2]/app-sidebar/div[1]/div/ul/li[1]/span"));
	     String suceesMessageText = SuccessMessage.getText();
	     String ExepctedMessageText = "Upload Content";
	     Assert.assertEquals(suceesMessageText, ExepctedMessageText);
	     Reporter.log("Home page open successfully", true);
		 Thread.sleep(2000);
	 }
	 
	 @Test(priority = 1)
//    public void CreateBrand() throws Exception  {
//    driver.findElement(By.xpath("//*[@id='sidebar']/div/ul/li[2]")).click();
//    Thread.sleep(3000);
//    driver.findElement(By.xpath("//button[i[contains(@class, 'ri-add-line text-xl')]]")).click();
//    Thread.sleep(3000);
//
//	 WebElement WB = driver.findElement(By.xpath("//input[@id='name']"));//name
//	 WB.sendKeys("gold-flake");
//	 WebElement WA = driver.findElement(By.xpath("//input[@id='slug']"));//slug
//	 WA.sendKeys("glod-flake");
//	 WebElement uploadInput =driver.findElement(By.xpath("//input[@type='file']"));
//	 uploadInput.sendKeys("C:\\Users\\a\\Pictures\\Screenshots\\hall.jpg");	 //upload img
//     driver.findElement(By.xpath("//button[i[contains(@class,  'ri-save-line')]]")).click();
//     
//     WebElement successMsg = driver.findElement(By.id("imgContainer")); 
//     Assert.assertTrue(successMsg.isDisplayed(), "Success message display");
//     driver.findElement(By.xpath("//i[@class='ri-close-fill text-xl']")).click();// cancel button
//     Reporter.log("Brand data added successfully", true); //assertion
//     Thread.sleep(3000);
//     
//	 }
	 
	 public void CreateBrand() throws Exception {
		    adminDriver.findElement(By.xpath("//*[@id='sidebar']/div/ul/li[2]")).click();
		    Thread.sleep(1000);
		    adminDriver.findElement(By.xpath("//button[i[contains(@class, 'ri-add-line text-xl')]]")).click();
		    //Thread.sleep(1000);

		    WebElement nameField = adminDriver.findElement(By.xpath("//input[@id='name']"));
		    WebElement slugField = adminDriver.findElement(By.xpath("//input[@id='slug']"));
		    WebElement uploadInput = adminDriver.findElement(By.xpath("//input[@type='file']"));

		    String brandName = "goldy-flake";
		    String slug = "gold-flake";
		    String imagePath = "C:\\Users\\a\\Pictures\\Screenshots\\hall.jpg";

		    if (!brandName.isEmpty() && !slug.isEmpty() && !imagePath.isEmpty()) {
		        nameField.sendKeys(brandName);
		        slugField.sendKeys(slug);
		        uploadInput.sendKeys(imagePath);
		        Thread.sleep(2000);
		        adminDriver.findElement(By.xpath("//button[i[contains(@class,  'ri-save-line')]]")).click();
		       

		        WebElement successMsg = adminDriver.findElement(By.id("imgContainer"));
		        if (successMsg.isDisplayed()) {
		            Reporter.log("Brand data added successfully", true);
		        } 
		    } 
		        else {
		        Reporter.log("Brand creation failed: One or more fields are empty", true);
		    }

		    adminDriver.findElement(By.xpath("//i[@class='ri-close-fill text-xl']")).click(); // cancel button
		    //driver.findElement(By.cssSelector("li[class='logout'] span")).click();
		    //driver.close();
		    Thread.sleep(4000);
		}
	 @Test(dependsOnMethods ="CreateBrand", priority=2)
	   public void ViewBrand() throws Exception{
//		  adminDriver.findElement(By.xpath("//tbody/tr[1]/td[2]/div[1]/a[1]/i[1]")).click();
//		  WebElement element1 = adminDriver.findElement(By.xpath("//span[normalize-space()='gold-flake']"));
//		    WebElement element2 = adminDriver.findElement(By.xpath("//span[normalize-space()='gold-flake']"));
//		    String text1 = element1.getText();
//		    String text2 = element2.getText();
//
//		    Assert.assertEquals(text1, text2, "Element texts do not match!");
//		  
		// adminDriver.findElement(By.xpath("//tbody/tr[1]/td[2]/div[1]/a[1]/i[1]")).click();
		 WebElement element1 = adminDriver.findElement(By.xpath("(//p[@tooltipposition='bottom'][normalize-space()='goldy-flake'])[1]"));
		 String brand1 = adminDriver.findElement(By.xpath("//tbody/tr[1]/td[3]/p[1]")).getText();
	       // String slug1 = adminDriver.findElement(By.xpath("//tbody/tr[1]/td[4]/p[1]")).getText();

	       
	        WebElement element2 = adminDriver.findElement(By.xpath("(//p[@tooltipposition='bottom'][normalize-space()='goldy-flake'])[2]"));
	        String brand2 = adminDriver.findElement(By.xpath("//tbody/tr[2]/td[3]/p[1]")).getText();
	       // String slug2 = adminDriver.findElement(By.xpath("//tbody/tr[2]/td[4]/p[1]")).getText();

	    
	        boolean isDuplicate = brand1.equalsIgnoreCase(brand2); 
	       
//                    && slug1.equalsIgnoreCase(slug2);

	        
	        Assert.assertFalse(isDuplicate, " Duplicate entry found in admin panel");
	        }

	 
	    
		 
		 
		
	 
	 
	 @Test(dependsOnMethods ="CreateBrand")
	  public void Edit(){
		  adminDriver.findElement(By.cssSelector(".btn-save.ng-star-inserted")).click();
	  }
	  
		 
	 @Test(groups = "login", priority = 3)
	 public void  LoginTest() throws Exception{
		
		 webDriver = new ChromeDriver();
		 webDriver.manage().window().maximize();
		 
		 webDriver.get("https://posm.wazl.in/login");
		  //  Thread.sleep(3000);
		    webDriver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("komal@gmail.com");
		    webDriver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("Shree@#0872$");
		    webDriver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
	       
		     String actualTitle = webDriver.getTitle();
	        if (actualTitle.contains("POSM Gallery")) {
	            Assert.assertEquals("POSM Gallery", actualTitle);
	        } else {
	            Assert.fail("Login failed: Expected POSM Gallery but found " + actualTitle);
	        }	         
	 }
	 
	 @Test(dependsOnGroups = "login")
	 public void CheckProductTest() throws Exception{
		 
		 //webDriver = new ChromeDriver();
		 WebDriverWait wait = new WebDriverWait(webDriver, 10);
		 WebElement productImage = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt=' GF_Test_Product']")));
		 productImage.click();
		 Thread.sleep(3000);
		 System.out.println("Clicked on product image successfully.");
		 WebElement messageElement = webDriver.findElement(By.xpath("//strong[normalize-space()='type-test']"));
	        String text = messageElement.getText();
	        System.out.println("Text from element: " + text);

	 }
	 @Test(dependsOnGroups = {"login"})
	 public void ClickCompare() throws Exception{
		 WebDriverWait wait = new WebDriverWait(webDriver, 10);
		 WebElement compare = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='compareCheckbox']")));
		 compare.click();
		 
		
//		 WebElement compare1 = wait.until(ExpectedConditions.visibilityOfElementLocated(
//           By.cssSelector(".compareCategoryBtn.active.ng-star-inserted")));
//				wait.until(ExpectedConditions.elementToBeClickable(compare1)).click();
//				((JavascriptExecutor) webDriver).executeScript("arguments[0].scrollIntoView(true);", compare1);
//				 compare1.click();
	 }
	 
	 
	 
	 
	 
	  @AfterMethod
	     public void ScreenshotBy(ITestResult result) {
		  
		  WebDriver activeDriver = null;
		  System.out.println("result.getName():"+result.getName());
		  //Determine which driver was used based on test name
		    if (result.getName().equals("LoginTest") || result.getName().equals("CheckProductTest")|| result.getName().equals("ClickCompare")||result.getName().equals("CompareElement")) {
		        activeDriver = webDriver;
		    } else {
		        activeDriver = adminDriver;
		    }
		  
	        if (result.getStatus() == ITestResult.SUCCESS) {
	            takeScreenshot(activeDriver, result.getName() + "_PASSED");
	        } else if (result.getStatus() == ITestResult.FAILURE) {
	            takeScreenshot(activeDriver, result.getName() + "_FAILED");
	        }
	        //activeDriver.quit();
	    }
	 
	 public void takeScreenshot(WebDriver driver, String fileName) {
        try {
	            //TakesScreenshot ts = (TakesScreenshot) driver;
	            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	            File dest = new File("test-output/screenshots/" + fileName + ".png");
//	            File dest = new File("test-output/emailable-report.html/" + fileName + ".png");
//	            dest.getParentFile().mkdirs();
	            FileUtils.copyFile(src, dest);
	            System.out.println("Screenshot saved: " + dest.getAbsolutePath());
	        } catch (IOException e) {
	            System.out.println("Screenshot failed: " + e.getMessage());
	        }
	    }
//		 try {
//		        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//
//		        // Ensure folder exists
//		        String folderPath = "test-output/screenshots";
//		        new File(folderPath).mkdirs();
//
//		        File dest = new File(folderPath + "/" + fileName + ".png");
//		        FileUtils.copyFile(src, dest);
//
//		        System.out.println("Screenshot saved: " + dest.getAbsolutePath());
//
//		        // Embed screenshot in emailable-report.html
//		        Reporter.setEscapeHtml(false);
//		        Reporter.log("<br><img src='screenshots/" + fileName + ".png' height='300' width='500'/><br>");
//                 // System.out.println("screenshot saved successfully");
//		    } catch (IOException e) {
//		        System.out.println("Screenshot failed: " + e.getMessage());
//		    }
//		}	
//	        	
//	        	

  

}



