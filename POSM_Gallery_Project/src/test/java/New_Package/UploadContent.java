package New_Package;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UploadContent extends POSMSetup {
	
	@Test
	public void PosmUploadContent() throws Exception{
		adminDriver.findElement(By.xpath("//span[normalize-space()='Upload Content']")).click();
		Thread.sleep(3000);
		adminDriver.findElement(By.xpath("//button[i[contains(@class, 'ri-add-line text-xl')]]")).click();
		  Thread.sleep(3000);
//			 WebElement WA = driver.findElement(By.xpath("//input[@id='name']"));
//			 WA.sendKeys("Mound_Gay _Eclipse");
//			 WebElement WB = driver.findElement(By.xpath("//textarea[@id='about']"));
//			 WB.sendKeys("Marlboro, Benson & Hedges, Dunhill, and Lucky Strike, along with Indian brands like Gold Flake, Charminar, and Stellar.");
//			 WebElement WC = driver.findElement(By.xpath("//input[@id='material']"));
//			 WC.sendKeys("Mound_Gay _Eclipse");
//			 WebElement WD = driver.findElement(By.xpath("//input[@id='size']"));
//			 WD.sendKeys("small");
	
	
		  Map<String, String> inputData = new HashMap<>();
		  inputData.put("name", "Mound_Gay _Eclipse");
		 // inputData.put("about", "Marlboro, Benson & Hedges, Dunhill, and Lucky Strike, along with Indian brands like Gold Flake, Charminar, and Stellar.");
		  inputData.put("material", "Mound_Gay _Eclipse");
		  inputData.put("size", "small");
		  inputData.put("type", "small");
		  inputData.put("rating", "3");

		  BiConsumer<String, String> fillField = (id, value) ->
		  adminDriver.findElement(By.xpath("//input[@id='" + id + "']")).sendKeys(value);
            inputData.forEach(fillField);
            
            WebElement WA = adminDriver.findElement(By.xpath("//input[@name='isActive']"));
            WA.click();
          adminDriver.findElement(By.cssSelector("span[aria-label='Brand']")).click();
          Thread.sleep(3000);
            WebElement WS = adminDriver.findElement(By.xpath("//span[normalize-space()='Gold Flake NEO']"));
            WS.click();
            adminDriver.findElement(By.xpath("//button[i[contains(@class,  'ri-save-line')]]")).click();
            adminDriver.findElement(By.xpath("//i[@class='ri-close-fill text-xl']")).click();
          
//	  Select dropdown = new Select(WS);
//		  dropdown.selectByVisibleText("Gold Flake Blue");
//		  String selectedOption = dropdown.getFirstSelectedOption().getText();
//		  Assert.assertEquals(selectedOption, "Option 1", "Dropdown selection failed!");
//		  WebElement WD = adminDriver.findElement(By.xpath("//span[@aria-label='Brand']"));
//			 WD.sendKeys("Gold Flake Social 2-POD");
//			WD.sendKeys(Keys.ENTER);

	}

}
