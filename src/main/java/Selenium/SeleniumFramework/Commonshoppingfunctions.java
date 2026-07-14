package Selenium.SeleniumFramework;

import java.io.IOException;
import java.sql.DriverManager;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Commonshoppingfunctions extends AbstractComponents {

	public WebDriver driver;
	public JavascriptExecutor js;
	shopCart sc;
	LoadingPage lp;

	// LoadingPage lp;
	// AbstractComponents abs;
	public Commonshoppingfunctions(WebDriver driver) {
		super(driver);
		this.driver = driver;
		lp = new LoadingPage(driver);
	}

	// AbstractComponents abs = new AbstractComponents(driver);
	static Baseclass baseClass = new Baseclass();

	public void loginUser(WebDriver driver, String email, String password) {

		// System.out.println(driver.getTitle());
		// System.out.println("common func");
		// lp.setEmail(baseClass.getEmail());
		// lp.setPassword(baseClass.getPassword());
		lp.setEmail(email);
		lp.setPassword(password);
		HeaderPage hp = lp.submit();
		System.out.println(hp.signOutBtn.getText() + "Logged in" + email);
		Assert.assertTrue(hp.signOutBtn.isDisplayed());
	}

	public void addVerifyItemsToCart(String[] productName) throws Exception {

		sc = new shopCart(driver);
		List<WebElement> items = sc.itemList;

		int i;
		for (i = 0; i < productName.length; i++) {
			String p = productName[i]; // name of product to add in cart.
			List<WebElement> itemList = items.stream()
					.filter(s -> s.findElement(sc.shopItems).getText().equalsIgnoreCase(p))
					.map(s -> s.findElement(sc.addToCartBtn)).collect(Collectors.toList());
			waitForElementClickable(itemList.get(0));
			Thread.sleep(3000);
			System.out.println("add itemt to cart Button text"+itemList.get(0).getText());
			js=  (JavascriptExecutor)driver;
			js.executeScript("arguments[0].click();", itemList.get(0));			

			waitForElementVisiblility(sc.confirmationMsgBox);

			System.out.println(sc.confirmationMsgBox.getText());
		}
		verifyCartItems(productName.length, productName);
	}

	public void verifyCartItems(int num, String[] productName) throws  Exception {
		Assert.assertEquals(sc.numItemsAddedToCart(), num);
		waitForElementClickable(sc.cartButton);
		Thread.sleep(2000);
		sc.openCart();
		List<WebElement> items = sc.cartList;
		Assert.assertTrue(items.size() == num);
		List<String> productAdded = items.stream().map(s -> s.findElement(sc.itemAdded).getText())
				.collect(Collectors.toList());
		System.out.println(productAdded);
	}

	public void checkoutPay(String country) throws InterruptedException {
		waitForElementClickable(sc.checkOutBtn);
		Thread.sleep(2000);
		sc.checkOut();
		waitForElementClickable(sc.country);
		sc.selectCountry(country);
		sc.submitOrder(); // submit order
		waitForElementVisiblility(sc.orderConfirmation);
		System.out.println(sc.confirmationMsgBox.getText() + sc.orderConfirmation.getText());
		Assert.assertTrue(sc.orderConfirmation.getText().contains("THANKYOU"));
	}

	public void register(LoadingPage lp) throws IOException {
//	JavascriptExecutor js = (JavascriptExecutor) driver;
//	js.executeScript("document.querySelector('.text-reset').scrollIntoView();");
		driver.navigate().to(baseClass.registerURL());
		driver.getCurrentUrl().equalsIgnoreCase(baseClass.registerURL());
		lp.setFname(baseClass.getfName());
		lp.setLname(baseClass.getlName());
		lp.setEmail(baseClass.getEmail());
		lp.setOccupation(baseClass.getOccupation());

		lp.selectGender(baseClass.getGender());
		lp.setPassword(baseClass.getPassword());
		lp.setCpassword(baseClass.getPassword());

		lp.selectAgeRuleBox();
		lp.submit();
		int error = lp.getErrorMsg();
		if (error > 0) {
			lp.setPhNumber(baseClass.getPNumber());
			lp.submit();
		}
		Assert.assertTrue(lp.verifySuccessMsg() > 0);
		System.out.println(lp.successMsgBox.get(0).getText());
		lp.loginBtnAfterRegis.click();
		Assert.assertTrue(driver.getCurrentUrl().contains(baseClass.getURL()));
	}

	@DataProvider(name = "DP1", parallel = true)
	public static Object[][] getData() throws IOException {
		// method 3
		List<HashMap<String, String>> dataMap = baseClass
				.getDatareader(System.getProperty("user.dir") + "\\src\\main\\resources\\credentialsReaders.json");
		// method-2
//			HashMap<String, String> map= new HashMap<String, String>();
//			map.put("email","reenagupta@gmail.com");
//			map.put("password","ResAdmin1$");
//			HashMap map2= new HashMap();
//			map2.put("email","reena11gupta@gmail.com");
//			map2.put("password","ResAdmin1$");
		// Object[][] data= {{map},{map2}};
		// method-1
		// Object[][] data=
		// {{"reenagupta@gmail.com","ResAdmin1$"},{"reena11gupta@gmail.com","ResAdmin1$"}};
		Object[][] data = { { dataMap.get(0) }, { dataMap.get(1) } };
		return data;
	}
}
