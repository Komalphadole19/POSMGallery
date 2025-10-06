package New_Package;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class Appuser extends UploadContent {
	@Test
	public void PosmAppuser() throws Exception{
		adminDriver.findElement(By.xpath("//span[normalize-space()='AppUser']")).click();
		Thread.sleep(3000);
		adminDriver.findElement(By.xpath("//button[i[contains(@class, 'ri-add-line text-xl')]]")).click();

		
	}

}
