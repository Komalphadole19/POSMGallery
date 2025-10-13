package New_Package;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Appuser extends UploadContent {
	@Test
	public void PosmAppuser() throws Exception{
		adminDriver.findElement(By.xpath("//span[normalize-space()='AppUser']")).click();
		Thread.sleep(3000);
		adminDriver.findElement(By.xpath("//button[i[contains(@class, 'ri-add-line text-xl')]]")).click();
      Map<String, String>inputData = new HashMap<>();
      inputData.put("firstName", "komal");
      inputData.put("lastName", " hadole");
      inputData.put("mobile", "6789675434");
      inputData.put("emailId", "komal@gmail.com");
      inputData.put("password", "1234567");
     // inputData.put("Password", "1234567");
      BiConsumer<String, String> fillField = (id, value) ->
      adminDriver.findElement(By.xpath("//input[@id='" + id + "']")).sendKeys(value);
      inputData.forEach(fillField);
//      WebElement WA = adminDriver.findElement(By.xpath("//input[@name='isActive']"));
//      WA.click();
//      WebElement WQ = adminDriver.findElement(By.xpath("//input[@name='isAdmin']"));
//      WA.click();
//      WebElement Wc = adminDriver.findElement(By.xpath("//input[@name='mobileVerified']"));
//      WA.click();
      
      Map<String, WebElement> checkboxMap = new HashMap<>();
      checkboxMap.put("isActive", adminDriver.findElement(By.xpath("//input[@name='isActive']")));
      checkboxMap.put("isAdmin", adminDriver.findElement(By.xpath("//input[@name='isAdmin']")));
      checkboxMap.put("mobileVerified", adminDriver.findElement(By.xpath("//input[@name='mobileVerified']")));
      checkboxMap.put("emailVerified", adminDriver.findElement(By.xpath("//input[@name='emailVerified']")));
      for (String key : checkboxMap.keySet()) {
          WebElement checkbox = checkboxMap.get(key);
          if (!checkbox.isSelected()) {
              checkbox.click();
              System.out.println("Clicked checkbox: " + key);
          } else {
              System.out.println("Checkbox already selected: " + key);
          }
      }
      adminDriver.findElement(By.xpath("//span[@aria-label='Role']")).click();
       WebElement Wp = adminDriver.findElement(By.xpath("//span[normalize-space()='User']"));
        Wp.click();
        adminDriver.findElement(By.xpath("//span[@aria-label='Publish']")).click();
        WebElement Wf = adminDriver.findElement(By.xpath("//span[normalize-space()='Submit']"));
          Wf.click();
          Thread.sleep(3000);
          adminDriver.findElement(By.xpath("//button[i[contains(@class,  'ri-save-line')]]")).click();
          Thread.sleep(3000);
          adminDriver.findElement(By.xpath("//i[@class='ri-close-fill text-xl']")).click();
	}

}
