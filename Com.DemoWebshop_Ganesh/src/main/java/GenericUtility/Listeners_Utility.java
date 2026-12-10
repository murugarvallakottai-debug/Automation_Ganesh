package GenericUtility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners_Utility implements ITestListener {                 // type--->implements ITestLister --->then cntrl+Space
	

	@Override
	public void onTestFailure(ITestResult result) {                    // cntl+space-->ontestFailure
		TakesScreenshot ts = (TakesScreenshot) Basetest_ConfigClass.sDriver;
		File temp = ts.getScreenshotAs(OutputType.FILE);                  //File Local Varaible
		File dest = new File(FrameWorkConstants.screenshotPath);                                          //File Local Varaible
		try {
			FileHandler.copy(temp, dest);                        //type FileHandler.copy(temp,dest)--->keep the cusor and give try catch automatically added
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
