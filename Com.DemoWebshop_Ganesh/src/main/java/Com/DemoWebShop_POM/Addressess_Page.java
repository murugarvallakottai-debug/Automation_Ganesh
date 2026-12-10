package Com.DemoWebShop_POM;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Addressess_Page {             //4th page
	
	public Addressess_Page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//input[@value='Add new']")           //1st Matching so findElement - WebElement
	private WebElement addNewBtn;
	
	@FindBy(xpath="//input[@value='Delete']")           //12 Matching so List<Elements>findElements
	private List<WebElement> deleteBtn;

	//Right click-->Source-->Getters and setters...generate getters only 
	
	public WebElement getAddNewBtn() {                 
		return addNewBtn;
	}

	public List<WebElement> getDeleteBtn() {
		return deleteBtn;
	}
	
	
}
