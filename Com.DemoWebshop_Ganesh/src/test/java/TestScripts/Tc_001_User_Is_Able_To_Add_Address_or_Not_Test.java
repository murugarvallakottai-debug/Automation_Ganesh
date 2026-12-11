package TestScripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import Com.DemoWebShop_POM.Addressess_Page;
import Com.DemoWebShop_POM.NewAdressess_Page;
import GenericUtility.Basetest_ConfigClass;

public class Tc_001_User_Is_Able_To_Add_Address_or_Not_Test extends Basetest_ConfigClass {

	@Test
	public void addAddress() throws EncryptedDocumentException, IOException, InterruptedException { // type the method name -Run/Debug will show
		webDriverUtil.javaSriptclick(driver, homepage.getAddressesBtn());

		Addressess_Page addressesPage = new Addressess_Page(driver);
		webDriverUtil.javaSriptclick(driver,addressesPage.getAddNewBtn());
		
		NewAdressess_Page addAddressPage = new NewAdressess_Page(driver);
		addAddressPage.getFirstNameTextField().sendKeys(fileUtil.readDataFromExcelFile("Sheet1", 1, 0));
        addAddressPage.getLastNameTextField().sendKeys(fileUtil.readDataFromExcelFile("Sheet1", 1, 1));
        addAddressPage.getEmailTextField().sendKeys(fileUtil.readDataFromExcelFile("Sheet1", 1, 2));
        
        webDriverUtil.selectByVisibleText(addAddressPage.getCountryDropDown(), fileUtil.readDataFromExcelFile("Sheet1", 1, 3));
        
        
        addAddressPage.getCityTextField().sendKeys(fileUtil.readDataFromExcelFile("Sheet1", 1, 4));
        addAddressPage.getAddress1TextField().sendKeys(fileUtil.readDataFromExcelFile("Sheet1", 1, 5));
        addAddressPage.getZipCodeTextField().sendKeys(fileUtil.readDataFromExcelFile("Sheet1", 1, 6));
        addAddressPage.getPhoneNumberTextField().sendKeys(fileUtil.readDataFromExcelFile("Sheet1", 1, 7));
        addAddressPage.getSaveBtn().click();
        
        Thread.sleep(3000);
        
        
        webDriverUtil.captureWebPageScreenshot(driver);
	}

}
