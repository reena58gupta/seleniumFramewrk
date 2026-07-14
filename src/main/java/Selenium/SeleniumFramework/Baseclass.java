package Selenium.SeleniumFramework;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.DriverManager;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.apache.commons.io.FileUtils;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseclass 
{	
	public  ThreadLocal<WebDriver> driver= new ThreadLocal<>();
	public static Properties prop;
	public static FileInputStream fis;
	
	public void browserSettings() throws IOException
	{
		String browserName,url;	
		prop=new Properties();
		fis= new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\resources\\GlobalProperties.properties");
		prop.load(fis);
		browserName=System.getProperty("browser")!=null ? System.getProperty("browser") : prop.getProperty("browser");
		//condition ? expression_if_true : expression_if_false
		if(browserName.contains("chrome"))
		{
			//WebDriverManager.chromedriver().setup(); // For Chrome
			ChromeOptions options= new ChromeOptions();
			if(browserName.contains("headless"))
			options.addArguments("headless");		
			driver.set(new ChromeDriver(options));	
			driver.get().manage().window().setSize(new Dimension(1440,900));//*****************
			 System.out.println("Initiating chrome browser");
			
		}
		else if(browserName.equalsIgnoreCase("firefox"))
		{
		}
		else
		{
//			EdgeOptions options = new EdgeOptions();
//	        options.addArguments("--remote-allow-origins=*");
	        //WebDriverManager.edgedriver().setup();
			//System.setProperty("webdriver.edge.browser", "D:\\Reena_imp\\edgedriver_win32_3\\msedgedriver.exe");
			driver.set(new EdgeDriver());	
			 System.out.println("Initiating edge browser");
		}
		driver.get().manage().window().maximize();
		driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
}

	@BeforeMethod
	public void getLoadingPage() throws IOException
	{
		String url,title;
		browserSettings();	
		url=prop.getProperty("URL");		
		driver.get().get(url);	
		System.out.println( driver.get().getTitle()+"This is baseClass");
		title=prop.getProperty("title");
		Assert.assertEquals(driver.get().getTitle(), title);		
	}
	@AfterMethod
	public void tearDown()
	{
		driver.get().quit();
	}
	public String registerURL()
	{
		return prop.getProperty("registerURL");
		
	}

	public String getURL()	
	{
		return prop.getProperty("URL");
	}
	public String getEmail()
	{
		System.out.println("This is base class");
		return prop.getProperty("email");
		
	}
	public String getPassword()
	{
		return prop.getProperty("pasword");
		
	}
	public String getfName()
	{
		return prop.getProperty("fName");
		
	}
	public String getlName()
	{
		return prop.getProperty("lName");
		
	}
	public String getOccupation()
	{
		return prop.getProperty("occuption");
		
	}
	public String getGender()
	{
		return prop.getProperty("gender");
		
	}
	public String getPNumber()
	{
		return prop.getProperty("phNumber");
		
	}
	public String getCountry()
	{
		return prop.getProperty("country");
		
	}
	public List<HashMap<String, String>> getDatareader(String filePath) throws IOException
	{
		String JsonData=FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);
		ObjectMapper mapper= new ObjectMapper();
		List<HashMap<String, String>> data= mapper.readValue(JsonData, new TypeReference<List<HashMap<String,String>>>() {});
		return data;
	}
	public String getScreenshot(String testName,ThreadLocal<WebDriver> driver2) throws IOException
	{
		String path=System.getProperty("user.dir")+"\\Screenhshots\\"+testName+getTime()+".png";
		TakesScreenshot scr=(TakesScreenshot)driver2.get();
		File file=scr.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(file, new File(path));
		return path;
	}
	public String getTime()
	{
		String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		return timestamp;
	}
}
