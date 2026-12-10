package Com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;   //we can give private , public based on company changes..private - read only cant modify
import org.openqa.selenium.support.PageFactory;

public class Welcome_Page {  //1st page
	public Welcome_Page(WebDriver driver) {  //create a constructor
		PageFactory.initElements(driver, this); //import class - pagefactory ,to access driver - diver ,this class
		
	}
	@FindBy(partialLinkText = "Log in")
	private WebElement loginBtn; //to access properties within the class, loginbtn our own name for understanding , webelement(import) we are accessing
	
	public WebElement getLoginBtn() {   //right click--> source-->get getters and setters...we need to give getters for read only
		return loginBtn;
	}
}
	
