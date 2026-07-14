package Utilities;

import java.io.IOException;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import Selenium.SeleniumFramework.Baseclass;

public class ExtentReportNG extends Baseclass{
	//String testName = "";

	public ExtentReports getReport(String testName ) throws IOException
	{
		String path=System.getProperty("user.dir")+"\\reports"+testName+"\\"+getTime()+"index.html";
		ExtentSparkReporter reporters= new ExtentSparkReporter(path);
		System.out.println("Doc title get"+reporters.config().getDocumentTitle());
		reporters.config().setDocumentTitle("End to End Framework Test");
		reporters.config().setReportName("FrameWorkTest");
		//System.out.println("Theme:"+reporters.config().getTheme());
		reporters.config().setTheme(Theme.DARK);
		//reporters.config().setTimelineEnabled(true);
		reporters.config().setTimeStampFormat("yy:mm:dd");
		
		ExtentReports reports= new ExtentReports();
		reports.attachReporter(reporters);		
		reports.setSystemInfo("Environment", "QA");
		reports.setSystemInfo("Tester","Automation Tester");
		reports.setSystemInfo("Browser","Chrome");
		return reports;
	}
}
