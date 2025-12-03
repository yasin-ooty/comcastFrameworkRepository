package com.comcast.crm.listenerutility;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.basetest.BaseClass;

public class ListenerImpClass implements ITestListener,ISuiteListener{
	public ExtentSparkReporter spark;
    public static ExtentReports reports;
	  public static ExtentTest test;
	@Override
	public void onStart(ISuite suite) {
		
		System.out.println("Report Configuration");
		String time = new Date().toString().replace(" ", "_").replace(":", "_");

		// Creating Extent Reporter class and configuration setting
		ExtentSparkReporter spark=new ExtentSparkReporter("./AdvanceReport/report "+time+".html");
		spark.config().setDocumentTitle("CRM Test Suite Result");
		spark.config().setReportName("Advance Report");
		spark.config().setTheme(Theme.DARK);
		
		//Creating Extent Report class and Create Test 
		 reports=new ExtentReports();
		reports.attachReporter(spark);
		reports.setSystemInfo("OS", "Windows-10");
		reports.setSystemInfo("Browser", "Chrome-100");	
		
		
	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("Report backup");
		reports.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("======"+result.getMethod().getMethodName()+"==start===");
		 test = reports.createTest(result.getName());
		 test.log(Status.INFO,result.getMethod().getMethodName()+"==started==");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("======"+result.getName()+"==success===");
		test.log(Status.PASS,result.getMethod().getMethodName()+"==Passed==");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		
		TakesScreenshot t1=(TakesScreenshot)(BaseClass.sdriver);
		 String filePath = t1.getScreenshotAs(OutputType.BASE64);
			String time = new Date().toString().replace(" ", "_").replace(":", "_");
			test.addScreenCaptureFromBase64String(filePath,testName+time );
			test.log(Status.FAIL,result.getMethod().getMethodName()+"==Failed==");
		
		
		
		
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		test.log(Status.SKIP,result.getMethod().getMethodName()+"==Failed==");

	}

	
}
