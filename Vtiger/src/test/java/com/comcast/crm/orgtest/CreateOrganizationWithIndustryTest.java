package com.comcast.crm.orgtest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;

public class CreateOrganizationWithIndustryTest extends BaseClass{

	@Test(groups = "regressionTest")
	public void CreateOrgWithIndustrytest() throws Throwable
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		String orgname = elib.getDataFromExcel("org", 5, 2)+randomnum;
		String industry = elib.getDataFromExcel("org", 5, 3);
		String type= elib.getDataFromExcel("org", 5, 4);
		
//		click on organization module
		driver.findElement(By.linkText("Organizations")).click(); 
		
	//click on to create organization image	
		driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();
		
	//create organization	
		driver.findElement(By.name("accountname")).sendKeys(orgname);
		
	//to click on Industry
		WebElement ele1 = driver.findElement(By.name("industry"));
		Select sel1=new Select(ele1);
		sel1.selectByVisibleText(industry);
		
		WebElement ele2 = driver.findElement(By.name("accounttype"));
		Select sel2=new Select(ele2);
		sel2.selectByVisibleText(type);
		
	//to save organization
		driver.findElement(By.name("button")).click();
		
	//to verify industry
		WebElement actindustry=driver.findElement(By.id("dtlview_Industry"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
	 wait.until(ExpectedConditions.visibilityOf(actindustry));
	//	Thread.sleep(3000);
	 
		if(actindustry.equals(industry)) {
			System.out.println(industry + " is created==PASS");
		}else {
			System.out.println(industry+" is not created==FAIL");
		}
	
		//to verify type
		String acttype=driver.findElement(By.id("dtlview_Type")).getText();
		Thread.sleep(3000);
		if(acttype.equals(type)) {
			System.out.println(type + " is created==PASS");
		}else {
			System.out.println(type + " is not created==FAIL");
		}
		
	}
}

