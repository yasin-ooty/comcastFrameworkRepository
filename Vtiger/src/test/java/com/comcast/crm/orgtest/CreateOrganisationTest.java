package com.comcast.crm.orgtest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.listenerutility.ListenerImpClass;
import com.comcast.crm.objectRepository.CreatingNewOrganizationPage;
import com.comcast.crm.objectRepository.HomePage;
import com.comcast.crm.objectRepository.OrganizationInformationPage;
import com.comcast.crm.objectRepository.OrganizationPage;

@Listeners(com.comcast.crm.listenerutility.ListenerImpClass.class)

public class CreateOrganisationTest extends BaseClass {

	@Test(groups = "smokeTest")
	public void CreateOrgtest() throws Throwable {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		// to read data from excel sheet
		ListenerImpClass.test.log(Status.INFO,"Reading data from excel sheet");
		String orgname = elib.getDataFromExcel("org", 1, 2) + randomnum;

//	click on organization module
		ListenerImpClass.test.log(Status.INFO,"click on organization module");

		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();
		;

//click on to create organization image	
		ListenerImpClass.test.log(Status.INFO,"click on organization image");

		OrganizationPage op = new OrganizationPage(driver);
		op.getCreateOrgBtn().click();

//create organization and save
		ListenerImpClass.test.log(Status.INFO,"create org and save");

		CreatingNewOrganizationPage cnp = new CreatingNewOrganizationPage(driver);
		cnp.createNewOrg(orgname);
		ListenerImpClass.test.log(Status.INFO,orgname+" is created ");

		// Thread.sleep(3000);
// verify orgname
		// OrganizationInformationPage oip = new OrganizationInformationPage(driver);
//		 String actName = oip.getActOrgName().getText();
//System.out.println(actName);
		// WebElement actName1 = driver.findElement(By.xpath("//span[contains(text(),'"
		// + orgname + " - Organization Information')]"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
		WebElement ele = driver.findElement(By.xpath("//span[@class='dvHeaderText']"));
		//WebElement ele = driver.findElement(By.xpath("//span[contains(text(),'\" + orgname + \" -  Organization Information')]"));
		
		ListenerImpClass.test.log(Status.INFO,"verification of header");

		wait.until(ExpectedConditions.visibilityOf(ele));
		String actname = ele.getText();
		boolean status = actname.contains(orgname);
		Assert.assertTrue(status);
        System.out.println(orgname+" is verified");
//		wait.until(ExpectedConditions.visibilityOf(driver
//				.findElement(By.xpath("//span[contains(text(),'" + orgname + " -  Organization Information')]"))));
//		
		
		
		//System.out.println(orgname + " is verified==Pass");


	}

	
}
