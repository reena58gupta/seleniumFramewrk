package resources;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import Selenium.SeleniumFramework.Baseclass;
import Utilities.ExtentReportNG;
public class Listeners extends  Baseclass implements ITestListener  
{
	ExtentReportNG extent=new ExtentReportNG();
	public ExtentReports reports;
	public ExtentTest test;
	public static ThreadLocal<ExtentTest> extentTest;
	
	@Override
    public void onStart(ITestContext context)
	{
		
        try {
        	reports=extent.getReport(context.getName());
        	 System.out.println("Starting OnStart");
        	
		}
        catch (IOException e)
        {
			
			e.printStackTrace();
		}
        extentTest= new ThreadLocal<>();
		
    }

    @Override
    public void onTestStart(ITestResult result) 
    {    	
        System.out.println("Starting test case: " + result.getName());
        test=reports.createTest(result.getName(),"This is extent report test");		
		extentTest.set(test);
        System.out.println("Test execution sequence started: " + result.getName());
        extentTest.get().log(Status.INFO,"Start Test is having extent reports");		       
    }
																					
    @Override
    public void onTestSuccess(ITestResult result) {    	
        System.out.println("Test successfully passed: " + result.getName());
        extentTest.get().log(Status.PASS, "Test is passed");
    }

  
	@Override
    public void onTestFailure(ITestResult result) 
    {
    	test=extentTest.get();
        System.out.println("Test failed: " + result.getName());
        test.error(result.getThrowable());
        try {
        	driver=(ThreadLocal<WebDriver>) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());			
		} 
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        try {
			test.addScreenCaptureFromPath(getScreenshot(result.getMethod().getMethodName(),driver),result.getMethod().getMethodName());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		test.log(Status.FAIL, "Test is failed");
		test.log(Status.INFO,"Test is having extent reports");	
        // Insert custom reporting or screenshot logic here
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test was skipped: " + result.getName());
    }

    @Override
    public void onFinish(ITestContext context) 
    {
        System.out.println("OnFinish: " + context.getName());        
        System.out.println("Event count:"+reports.getStats().getEventsCount());
        try
        {
        	reports.flush();
        }catch(Exception e)
        {
        	System.out.println("Flush not working");
        }
    }
}
