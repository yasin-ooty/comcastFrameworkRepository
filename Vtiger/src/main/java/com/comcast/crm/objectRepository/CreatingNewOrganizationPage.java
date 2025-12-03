package com.comcast.crm.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreatingNewOrganizationPage {

	WebDriver driver;

	public CreatingNewOrganizationPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(name = "accountname")
	private WebElement orgName;
	
	@FindBy(xpath = "//input[@title=\"Save [Alt+S]\"]")
   private	WebElement saveBtn;

	@FindBy(name="industry")
	private WebElement industryDB;
	
	
	

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getIndustry() {
		return industryDB;
	}

	public WebElement getOrgName() {
		return orgName;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	
	public void createNewOrg(String orgname) {
		orgName.sendKeys(orgname);
		saveBtn.click();
	}
	
	
	public void createNewOrg(String orgname,String industry) {
		orgName.sendKeys(orgname);
		Select sel=new Select(industryDB);
		sel.selectByValue(industry);
		saveBtn.click();
	}
	
	
	
	
	
	
	
	
}
