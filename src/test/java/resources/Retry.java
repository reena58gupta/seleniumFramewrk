package resources;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Retry implements IRetryAnalyzer
{
	int count=0,maxRetry=1;

	@Override
	public boolean retry(ITestResult result)
	{
			
		// TODO Auto-generated method stub
		if(count<maxRetry)
		{
			count++;
			System.out.print("Inside Retry method:"+count);
			return true;
		}
		else
			return false;
	}

}
