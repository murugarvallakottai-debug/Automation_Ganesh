package Com.DemoWebShop_POM;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkout_Page {             //8th page
	public Checkout_Page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
    @FindBy(xpath="//input[@value='Continue']")
    private List<WebElement> ContinueBtn;
    
    @FindBy(xpath="//input[@value='Confirm']")
    private WebElement confirmationBtn;
    
    @FindBy(partialLinkText = "Click here for order details")
    private WebElement orderDetailsLink;

	public List<WebElement> getContinueBtn() {
		return ContinueBtn;
	}

	public WebElement getConfirmationBtn() {
		return confirmationBtn;
	}

	public WebElement getOrderDetailsLink() {
		return orderDetailsLink;
	}
    
}
    
