package New_Package;

import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.google.common.io.Files;

public class NewScreenshot {
	public WebDriver driver;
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
	}
	@Test
	 public void captureScreenshot(String testName) {
	        try {
	            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	            String path = "test-output/screenshots/" + testName + ".png";
	            Files.copy(src, new File(path));
	            Reporter.log("<br><img src='" + path + "' height='300' width='500'/><br>");
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    
	}
