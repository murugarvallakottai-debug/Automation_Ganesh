package Com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Book_Page {             //7th page
	public Book_Page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@value='Add to cart']")     //add to cart and clicking shopping cart link or button
    private WebElement addToCartBtn;
	
	@FindBy(xpath="//span[text()='Shopping cart']")
	private WebElement ShoppingcartBtn;

	public WebElement getAddToCartBtn() {
		return addToCartBtn;
	}

	public WebElement getShoppingcartBtn() {
		return ShoppingcartBtn;
	}
	
	
}
