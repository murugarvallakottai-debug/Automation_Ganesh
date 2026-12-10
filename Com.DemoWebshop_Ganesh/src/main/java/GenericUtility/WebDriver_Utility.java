package GenericUtility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class WebDriver_Utility {                                                    
	public void captureWebPageScreenshot(WebDriver driver) throws IOException {

		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(FrameWorkConstants.screenshotPath);
		FileHandler.copy(temp, dest);

	}

	public void javaSriptclick(WebDriver driver, WebElement element) {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", element);

	}

	public void javascriptScroll(WebDriver driver, WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);

	}
	
	public void selectByVisibleText(WebElement element,String text) {         //Dropdown - Select Class
	
	Select sel=new Select(element);
	sel.selectByVisibleText(text);
	}

	public void javascriptConfirmPopup(WebDriver driver) {                   //alertpopup-Deleting Address
		driver.switchTo().alert().accept();
	}
}
	
	
	
