package com.crm.listerners;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import DWS.BaseClass;

public class Report extends BaseClass implements ITestListener {
	public static ExtentSparkReporter spark =null;
	public static ExtentReports report= null; 
	public static ExtentTest test = null;
	
	@Override
	public void onTestStart(ITestResult result) {
		String name= result.getMethod().getMethodName(); 
		test= report.createTest(name);		
	}

	@Override
	public void onTestSuccess(ITestResult result) { 
		String name= result.getMethod().getMethodName(); 
		test.log(Status.PASS, name+ " is success");
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		
		try {
			Thread.sleep(1000);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		String name= result.getMethod().getMethodName(); 
		test.log(Status.FAIL, name+ " is fail");
		TakesScreenshot ts = (TakesScreenshot)driver;
		String from = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(from);
		
	}
	
	@Override
	public void onTestSkipped(ITestResult result) {
		String name= result.getMethod().getMethodName(); 
		test.log(Status.SKIP, name+ " is skip");
		
	}
	
	@Override
	public void onStart(ITestContext context) {
		spark = new ExtentSparkReporter("./src/test/resources/Reports/sampleTestReport.html");
		spark.config().setDocumentTitle("Testng I am your dad");
		spark.config().setReportName("shivam");
		spark.config().setTheme(Theme.DARK);
		report= new ExtentReports();
		report.setSystemInfo("Browser", "Chrome-111");
		report.setSystemInfo("os", "Windows-11");
		report.attachReporter(spark);
		
	}

	@Override
	public void onFinish(ITestContext context) {
		report.flush();
		
	}
}
