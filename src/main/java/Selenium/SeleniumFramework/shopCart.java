package Selenium.SeleniumFramework;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class shopCart 
{
	WebDriver driver;
	public static JavascriptExecutor js;
	shopCart(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy (xpath="//i[contains(@class,'fa-sign-out')]/..")
	WebElement signOutBtn;
	@FindBy (css="#toast-container")
	WebElement confirmationMsgBox;
	@FindBy (css="[role='alert']")
	WebElement confirmationMsg;
	
	@FindBy (css=".card-body")
	List<WebElement> itemList;
	@FindBy (css="[routerlink='/dashboard/cart'] label")
	WebElement ItemAddedToCart;
	@FindBy (css="[routerlink='/dashboard/cart']")
	WebElement cartButton;
	@FindBy (css=".cart ul")
	List<WebElement> cartList;
	@FindBy (css="[class*='subtotal'] .btn-primary")
	WebElement checkOutBtn;
	
	@FindBy (css="[class='form-group'] input")
	WebElement country;
	@FindBy (css="[class*='a-results'] button")
	List<WebElement> countryList;
	@FindBy (css="[class*='action__submit']")
	WebElement orderSubmit;
	@FindBy (css=".hero-primary")
	WebElement orderConfirmation;
	
	
	
	By shopItems=By.cssSelector("b");
	By addToCartBtn=By.cssSelector("button:last-of-type");
	By itemAdded=By.cssSelector(".infoWrap h3");
	public int numItemsAddedToCart()
	{
		return Integer.parseInt(ItemAddedToCart.getText());
	}
	public void openCart()
	{
		cartButton.click();
	}
	public void checkOut()
	{
//		Actions action= new Actions(driver);
//		action.moveToElement(checkOutBtn).build().perform();
		js=  (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", checkOutBtn);
		js.executeScript("arguments[0].click();", checkOutBtn);
		
	}
	public void selectCountry(String county)
	{
		Actions action= new Actions(driver);
		action.moveToElement(country).click().sendKeys(county).sendKeys(Keys.chord(Keys.ARROW_DOWN,Keys.ARROW_UP)).build().perform();
		System.out.println("Country listed");
		List<WebElement>c=countryList.stream().filter(s ->s.findElement(By.cssSelector("span")).getText().contains(county)).collect(Collectors.toList());
		System.out.println("country selected"+c.get(0).getText());
		c.get(0).click();			
	}
	
	public void submitOrder()
	{
		JavascriptExecutor js=  (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", orderSubmit);
	}
}
