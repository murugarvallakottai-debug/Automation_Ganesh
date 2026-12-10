package TestScripts;

import java.io.IOException;

import org.testng.annotations.Test;

import Com.DemoWebShop_POM.Addressess_Page;
import GenericUtility.Basetest_ConfigClass;

public class TC_002_Verify_User_Is_Able_To_Delete_Address_or_Not_Test extends Basetest_ConfigClass{   //1st-->extends BaseTest_Cong
	
	@Test
	public void deleteAddress() throws InterruptedException, IOException {
		
		webDriverUtil.javaSriptclick(driver, homepage.getAddressesBtn()); //Click Address link
		
		Addressess_Page addressesPage=new Addressess_Page(driver);   //click delete btn --->from created address(edit/delete)
		addressesPage.getDeleteBtn().get(0).click();
		
		webDriverUtil.javascriptConfirmPopup(driver);     
		Thread.sleep(3000);
		driver.navigate().refresh();
		
		webDriverUtil.captureWebPageScreenshot(driver);	//take screenshot
	}
}
