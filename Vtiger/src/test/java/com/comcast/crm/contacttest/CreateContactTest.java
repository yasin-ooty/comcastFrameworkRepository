package com.comcast.crm.contacttest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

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
import org.openqa.selenium.support.ui.Select;

public class CreateContactTest {
public static void main(String[] args) throws Throwable {
	//to read common data from property file
	FileInputStream fis=new FileInputStream("./configAppdata/commondata.properties");
	Properties pObj=new Properties();
	pObj.load(fis);
	String BROWSER = pObj.getProperty("browser");
	String URL = pObj.getProperty("url");
	String USERNAME = pObj.getProperty("username");
	String PASSWORD = pObj.getProperty("password");
	// to generate random number
	Random random =new Random();
	int randomInt = random.nextInt(1000);
	
	//to read data from excel sheet
	FileInputStream fis1=new FileInputStream("./testScriptdata/TestScriptData.xlsx");
	Workbook wb = WorkbookFactory.create(fis1);
	Sheet sh = wb.getSheet("contact");
	Row row = sh.getRow(1);
	String orgname=row.getCell(2).toString()+randomInt;
     String firstName = row.getCell(3).toString();
     String lastName = row.getCell(4).toString();
	wb.close();
	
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
	driver.findElement(By.name("user_name")).sendKeys(USERNAME);
	driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
	driver.findElement(By.id("submitButton")).click();
	
	//to click on contacts module
	driver.findElement(By.linkText("Contacts")).click();
	
	//to click on plus icon to add last name
	driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
	
	//to add first name
	WebElement ele = driver.findElement(By.name("salutationtype"));
	Select sel=new Select(ele);
	sel.selectByVisibleText(firstName);
	
	//to add last name
	driver.findElement(By.name("lastname")).sendKeys(lastName);
	
	//to save
	driver.findElement(By.name("button")).click();
	
	//to verify header
	String header = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
	if(header.contains(lastName)) {
		System.out.println(header+" is created==PASS");
	}else {
		System.out.println(header+" is not created==FAIL");
	}
	
	//to verify lastname
	String actlastName = driver.findElement(By.id("dtlview_Last Name")).getText();
	if(actlastName.contains(lastName)) {
		System.out.println(actlastName+" is created==PASS");
	}else {
		System.out.println(actlastName+" is not created==FAIL");
	}
	
	
}
}
