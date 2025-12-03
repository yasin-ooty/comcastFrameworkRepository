package com.comcast.crm.orgtest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.commons.math3.geometry.spherical.twod.Edge;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.objectRepository.CreatingNewOrganizationPage;
import com.comcast.crm.objectRepository.HomePage;
import com.comcast.crm.objectRepository.LoginPage;
import com.comcast.crm.objectRepository.OrganizationInformationPage;
import com.comcast.crm.objectRepository.OrganizationPage;

public class DeleteOrganizationTest {
public static void main(String[] args) throws Throwable {
	/* CREATE OBJECT*/
	FileUtility flib=new FileUtility();
	ExcelUtility elib=new ExcelUtility();
	JavaUtility jlib=new JavaUtility();
	
	//to read common data from property file
//	FileInputStream fis=new FileInputStream("./configAppata/commondata.properties");
//	Properties pObj=new Properties();
//	pObj.load(fis);
	
	String BROWSER = flib.getDataFromPropertiesFile("browser");
	String URL = flib.getDataFromPropertiesFile("url");
	String USERNAME = flib.getDataFromPropertiesFile("username");
	String PASSWORD = flib.getDataFromPropertiesFile("password");
	
	
	// to generate random number
//	Random random =new Random();
//	int randomnum = random.nextInt(1000);
	
	int randomnum = jlib.getRandomNumber();
	//to read data from excel sheet
	
	String orgName = elib.getDataFromExcel("org",1,2)+randomnum;
	
	
//	FileInputStream fis1=new FileInputStream("./testScriptdata/TestScriptData.xlsx");
//	Workbook wb = WorkbookFactory.create(fis1);
//	Sheet sh = wb.getSheet("org");
//	Row row = sh.getRow(1);
//	String orgname = row.getCell(2).toString()+randomInt;
		
	WebDriver driver=null;
	if(BROWSER.equals("chrome")) {
		driver=new ChromeDriver();
	}else if (BROWSER.equals("firefox")) {
		driver=new FirefoxDriver();
	}else if (BROWSER.equals("edge")) {
		driver=new EdgeDriver();
	}else {
		driver=new ChromeDriver();
	}
//	login to application by entering username & password
	driver.get(URL);
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	LoginPage lp=new LoginPage(driver);
	lp.loginToApp(URL,USERNAME,PASSWORD);
	
//	click on organization module
	HomePage hp=new HomePage(driver);
	hp.getOrgLink().click();;
	

	
	
//click on to create organization image	
	OrganizationPage op=new OrganizationPage(driver);
	op.getCreateOrgBtn().click();
	
//create organization and save
	
	CreatingNewOrganizationPage cnp=new CreatingNewOrganizationPage(driver);
	cnp.createNewOrg(orgName);
	Thread.sleep(2000);
//go back to organization
	hp.getOrgLink().click();

	
	//search for organization	
		op.getSearchEdt().sendKeys(orgName);  
		
		Select sel=new Select(op.getSearchDD());
		 sel.selectByVisibleText("Organization Name");
		  
		 op.getSearchBtn().click();
		  
		 
	//search and delete 
		driver.findElement(By.xpath("//a[text()='"+orgName+"']/../..//a[.='del']")).click(); 
		 
		  
//logOut
		  
		hp.LogOut();
		  
	driver.quit();
}
}
