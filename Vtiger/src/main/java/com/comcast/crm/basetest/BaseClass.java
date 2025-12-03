package com.comcast.crm.basetest;

import org.testng.annotations.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcast.crm.generic.databaseutility.DataBaseUtility;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.objectRepository.HomePage;
import com.comcast.crm.objectRepository.LoginPage;
import com.comcast.crm.objectRepository.OrganizationPage;

public class BaseClass {
	/* CREATE OBJECT*/
	  public FileUtility flib=new FileUtility();
	  public ExcelUtility elib=new ExcelUtility();
	  public JavaUtility jlib=new JavaUtility();
	  public WebDriver driver=null;
	  public static WebDriver sdriver=null;
	  
	  
	public   int randomnum = jlib.getRandomNumber();
	
	@BeforeSuite(groups = {"smokeTest","regressionTest"})
	public void configBs() {
		System.out.println("Connect to DB,Report Config");
		DataBaseUtility dlib=new DataBaseUtility();
		
		
	}
	
	//@Parameters("BROWSER")
	@BeforeClass(groups = {"smokeTest","regressionTest"})
	public void configBc() throws Throwable {
		System.out.println("==Launch Browser==");
		//String BROWSER=browser;
		String BROWSER=flib.getDataFromPropertiesFile("browser");
		String URL = flib.getDataFromPropertiesFile("url");
		String USERNAME = flib.getDataFromPropertiesFile("username");
		String PASSWORD = flib.getDataFromPropertiesFile("password");
		
		
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}else if (BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}else if (BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}else {
			driver=new ChromeDriver();
		}
		sdriver=driver;
	}
	
	@BeforeMethod(groups = {"smokeTest","regressionTest"})
	public void configBm() throws Throwable {
		System.out.println("Login");
		LoginPage lp=new LoginPage(driver);
		
		String URL = flib.getDataFromPropertiesFile("url");
		String USERNAME = flib.getDataFromPropertiesFile("username");
		String PASSWORD = flib.getDataFromPropertiesFile("password");
		
		lp.loginToApp(URL,USERNAME,PASSWORD);
		
	}
	

	@AfterMethod(groups = {"smokeTest","regressionTest"})
	public void configAm() {
		System.out.println("Logout");
		HomePage hp=new HomePage(driver);
		hp.LogOut();;
		
		
	}
	
	@AfterClass(groups = {"smokeTest","regressionTest"})
	public void configAc() {
		System.out.println("==Close the Browser==");
		driver.quit();
	}
	
	@AfterSuite(groups = {"smokeTest","regressionTest"})
	public void configAs() {
		System.out.println("Close DB,Report Backup");
		
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
