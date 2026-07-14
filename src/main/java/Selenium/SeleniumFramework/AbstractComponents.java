package Selenium.SeleniumFramework;

import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponents 
{
	public WebDriver driver;
	public AbstractComponents(WebDriver driver) 
	{
		this.driver=driver;
	}

	public void waitForElementClickable(WebElement reset )
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
		wait.until(ExpectedConditions.elementToBeClickable(reset));
	}
	public void waitForElementVisiblility(WebElement msgToaster )
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(msgToaster));
	}
}
