package Com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home_Page {             //2ndPage    //6th page 2nd phase
	public Home_Page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	//1st Phase -->Logout and click Address
	
	@FindBy(partialLinkText = "Log out")
	private WebElement logoutBtn;
	
	@FindBy(partialLinkText = "Addresses")
	private WebElement addressesBtn;
	
	//2nd phase --> search box -->Book
	
	@FindBy(id="small-searchterms")
	private WebElement SearchTextField;
	
	@FindBy(xpath="//input[@value='Search']")
	private WebElement clickSearchBtn;
	
	//4 Getters

	public WebElement getSearchTextField() {
		return SearchTextField;
	}

	public WebElement getClickSearchBtn() {
		return clickSearchBtn;
	}

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}

	public WebElement getAddressesBtn() {
		return addressesBtn;
	}
}
