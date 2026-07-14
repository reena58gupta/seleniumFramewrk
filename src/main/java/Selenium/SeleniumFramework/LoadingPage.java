package Selenium.SeleniumFramework;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import static org.openqa.selenium.support.locators.RelativeLocator.*;

public class LoadingPage extends AbstractComponents
{
	public WebDriver driver;
	LoadingPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		System.out.println("LoadingPage constructor:"+driver.getTitle());
		PageFactory.initElements(driver, this);
	}
	@FindBy (css=".text-reset")
	WebElement reset;
	@FindBy (css="#firstName")
	WebElement fName;
	@FindBy (css="#lastName")
	WebElement lName;
	@FindBy (css="#userEmail")
	WebElement emailWeb;
	@FindBy (css="[class*='custom-select']")
	WebElement selectOccupation;
	@FindBy (css="[value='Female']")
	WebElement gender;
	@FindBy (css="#userPassword")
	WebElement password;
	@FindBy (css="#confirmPassword")
	WebElement cPassword;
	@FindBy (css="[type='checkbox']")
	WebElement checkBox;
	@FindBy (css="#login")
	WebElement loginBtn;
	@FindBy (css=".invalid-feedback")
	List<WebElement> errorMsg;
	
	@FindBy (css="#userMobile")
	WebElement pNumber;
	@FindBy (css=".headcolor")
	List<WebElement> successMsgBox;
	
	@FindBy (css="[class*='btn-primary']")
	WebElement loginBtnAfterRegis;
		
	By ageRuleText=By.xpath("//div[contains(text(),'18 year')]");
	By chkBox=By.cssSelector("[type='checkbox']");
	
	public WebElement resetLink()
	{
		return reset;
	}
	public void setFname(String name) 
	{
		fName.sendKeys(name);
	}
	public void setLname(String name) 
	{
		lName.sendKeys(name);
	}
	public void setEmail(String email) 
	{
		//System.out.println("This is loading page");
		//System.out.println(driver.getTitle());
		emailWeb.sendKeys(email);
	}
	public void setOccupation(String occupationName) 
	{
		Select occup = new Select(selectOccupation);
		occup.selectByValue(occupationName);
		System.out.print(occup.getFirstSelectedOption().getText());
		Assert.assertTrue(occupationName.contains(occup.getFirstSelectedOption().getText()));
	}
	public void selectGender(String string)
	{
		gender.click();
	}
	public void setPassword(String pwd) 
	{
		password.sendKeys(pwd);
	}
	public void setCpassword(String pwd) 
	{
		cPassword.sendKeys(pwd);
	}
	public void selectAgeRuleBox()
	{
		driver.findElement(with(chkBox).toLeftOf(driver.findElement(ageRuleText))).click();	
	}

	public HeaderPage submit()
	{
		loginBtn.click();
		return new HeaderPage(driver);
	}
	public int getErrorMsg()
	{
		return errorMsg.size();
	}
	public void setPhNumber(String num)
	{
		pNumber.sendKeys(num);
	}
	public int verifySuccessMsg()
	{
		return successMsgBox.size();
	}
	

}

