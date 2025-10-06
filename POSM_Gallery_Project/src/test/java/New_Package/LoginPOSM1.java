package New_Package;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class LoginPOSM1 {

 public static void captureScreenshot(WebDriver driver,String screenshotname) throws IOException{
		
			 File screenshotfile =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			 FileUtils.copyFile(screenshotfile, new File("./screenshots/"+screenshotname+ ".png"));
			// FileUtils.copyFile(screenshotfile, new File("C:\\Users\\a\\Pictures\\Camera Roll\\failure1.png"));
		}
}

