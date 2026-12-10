package Com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Shopping_CartPage {             //8th page
	public Shopping_CartPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="termsofservice")
	private WebElement termsandservicesbtn;
	
	@FindBy(id="checkout")
	private WebElement checkoutBtn;

	public WebElement getTermsandservicesbtn() {
		return termsandservicesbtn;
	}

	public WebElement getCheckoutBtn() {
		return checkoutBtn;
	}	
	
}
