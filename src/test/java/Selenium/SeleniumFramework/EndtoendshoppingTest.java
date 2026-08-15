package Selenium.SeleniumFramework;

import java.io.IOException;
import java.util.HashMap;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.Select;
//import org.openqa.selenium.support.ui.WebDriverWait; cntrl+\
//import static org.openqa.selenium.support.locators.RelativeLocator.*;
//import java.time.Duration;
//import java.util.List;
//import java.util.stream.Collectors;

import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Utilities.ExtentReportNG;
import resources.Retry;



public class EndtoendshoppingTest extends Baseclass
{
	WebDriver driver;
	//String email,password;
	Commonshoppingfunctions comShopFunc;
	
//	@Factory(dataProvider = "DP1", dataProviderClass=Commonshoppingfunctions.class)
//    public EndtoendshoppingTest(HashMap<String, String> map) {
//        this.email = map.get("email");
//        this.password=map.get("password");
//    }
	@Test(dataProvider="DP1", dataProviderClass=Commonshoppingfunctions.class, retryAnalyzer=Retry.class)
	public void login(HashMap<String, String> map) throws Exception 
	
	{		
		String[] productName = { "ZARA COAT 3", "ADIDAS ORIGINAL" };
		System.out.println("This is test class"); 
		//getLoadingPage();
		driver= super.driver.get();
		comShopFunc= new Commonshoppingfunctions(driver);
		comShopFunc.loginUser(driver,map.get("email"),map.get("password"));
		//lp.waitForElementClickable(lp.resetLink());		
		//register( driver,lp);
		
					
//		comShopFunc.addVerifyItemsToCart(productName);
//		comShopFunc.checkoutPay(getCountry());	
		
	}
}
//	ExtentReportNG extent= new ExtentReportNG();
//	ExtentReports reports=extent.getReport("Test1");
//	ExtentTest test=reports.createTest("DP1");
//	test.log(Status.INFO,"Start Test is having extent reports");
//	test.addScreenCaptureFromPath(getScreenshot("DP1",driver),"DP1");
	//reports.flush();
	//@Test(dataProvider="DP1", dataProviderClass=Commonshoppingfunctions.class)//, retryAnalyzer=Retry.class)
//	public void shopAndPay(HashMap<String, String> map) throws IOException, InterruptedException
//	{
//		login(map.get("email"),map.get("password"));
//		//Assert.fail();
//	}
//}