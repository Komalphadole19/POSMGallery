package New_Package;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.*;

public class LoginPOSM {
	public WebDriver driver;
	
	LoginPOSM1 PS =  new LoginPOSM1();
	@BeforeClass
	 public void openURL()   throws Exception{
		 System.setProperty("webdriver.chrome.driver",  "F:\\Webappzap_Auto_Setup\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		 driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://posmadmin.wazl.in/login");
		 driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		 driver.findElement(By.id("email")).sendKeys("admin@gmail.com");
		 driver.findElement(By.id("password")).sendKeys("123456");
		 Thread.sleep(3000);
	      driver.findElement(By.xpath("//button[@type='submit']")).click();
        // wb.sendKeys("wrong");
	    
	}    
	    @Test
	     public void VerifyHomeTitle() throws Exception{
	    	 WebElement SuccessMessage = driver.findElement(By.xpath("/html/body/app-root/div/div[2]/div[2]/app-sidebar/div[1]/div/ul/li[1]/span"));
		     String suceesMessageText = SuccessMessage.getText();
		     String ExepctedMessageText = "Upload Content";
		     Assert.assertEquals(suceesMessageText, ExepctedMessageText);
//	    if(suceesMessageText.equals(ExepctedMessageText)){
//		    	 System.out.println("test is passed");
//		     } else{
//		    	 System.out.println("given test is failed");
//		     }
		    Reporter.log("Home page open successfully", true);
		    Thread.sleep(4000);
		    }
	    
		 @Test
         public void CreateBrand() throws Exception  {
	    driver.findElement(By.xpath("//*[@id='sidebar']/div/ul/li[2]")).click();
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("//button[i[contains(@class, 'ri-add-line text-xl')]]")).click();
	    Thread.sleep(3000);

		 WebElement WB = driver.findElement(By.xpath("//input[@id='name']"));//name
		 WB.sendKeys("goldflake");
		 WebElement WA = driver.findElement(By.xpath("//input[@id='slug']"));//slug
		 WA.sendKeys("glod-flake");
		 WebElement uploadInput =driver.findElement(By.xpath("//input[@type='file']"));
		 uploadInput.sendKeys("C:\\Users\\a\\Pictures\\Screenshots\\hall.jpg");	 //upload img
	     WebElement SS = driver.findElement(By.xpath("//button[i[contains(@class,  'ri-save-line')]]"));
	     SS.sendKeys("wrong");
	     driver.findElement(By.xpath("//i[@class='ri-close-fill text-xl']")).click();// cancel button
	     
	     WebElement successMsg = driver.findElement(By.id("imgContainer899hfhdh")); 
	     Assert.assertTrue(successMsg.isDisplayed(), "Success message display");
	     Reporter.log("Brand data added successfully", true); //assertion
	     
	     
	     }
//	@AfterMethod
//	 public void AfterMethod(ITestResult result) throws IOException{
//		if(ITestResult.FAILURE== result.getStatus()){
//		 File screenshotfile =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//		 FileUtils.copyFile(screenshotfile, new File("C:\\Users\\a\\Pictures\\Camera Roll\\failure1.png"));
//		 }
//	}   
		 
		 
//		 @Test
//		 public void Exportfunc() throws Exception  {
//			 driver.findElement(By.xpath("(//button[@class='cursor-pointer border-none bg-[var(--color-success)] text-white p-1 rounded hover:opacity-80 hidden md:flex ng-star-inserted'])[1]")).click();
//		 }
//		 
		 
		 
		 
		 @AfterMethod
		 public void AfterMethod(ITestResult result) throws IOException{
		 if(ITestResult.FAILURE== result.getStatus()){
			 LoginPOSM1.captureScreenshot(driver, result.getName());
		 }
		 }

 }	




