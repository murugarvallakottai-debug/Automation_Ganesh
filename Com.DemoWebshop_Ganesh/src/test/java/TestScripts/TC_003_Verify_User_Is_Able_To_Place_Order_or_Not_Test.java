package TestScripts;

import java.io.IOException;

import org.testng.annotations.Test;

import Com.DemoWebShop_POM.Book_Page;
import Com.DemoWebShop_POM.Checkout_Page;
import Com.DemoWebShop_POM.Shopping_CartPage;
import GenericUtility.Basetest_ConfigClass;

public class TC_003_Verify_User_Is_Able_To_Place_Order_or_Not_Test extends Basetest_ConfigClass {
	
	@Test
	public void placeorder() throws IOException, InterruptedException {
		homepage.getSearchTextField().sendKeys(fileUtil.readDataFromPropertyFile("productName"));
		homepage.getClickSearchBtn().click();
		
		Book_Page bookPage = new Book_Page(driver);
		webDriverUtil.javaSriptclick(driver,bookPage.getAddToCartBtn());
		bookPage.getShoppingcartBtn().click();
		
		Shopping_CartPage cartPage = new Shopping_CartPage(driver);
		cartPage.getTermsandservicesbtn().click();
		cartPage.getCheckoutBtn().click();
		
		Checkout_Page checkOutPage = new Checkout_Page(driver);
		checkOutPage.getContinueBtn().get(0).click();
		checkOutPage.getContinueBtn().get(1).click();
		checkOutPage.getContinueBtn().get(2).click();
		checkOutPage.getContinueBtn().get(3).click();
		checkOutPage.getContinueBtn().get(4).click();
		checkOutPage.getConfirmationBtn().click();
		checkOutPage.getOrderDetailsLink().click();
		Thread.sleep(3000);
		webDriverUtil.captureWebPageScreenshot(driver);
	}
}
