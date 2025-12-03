package com.comcast.crm.objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	 WebDriver driver;
		public HomePage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);	
		}
		
		@FindBy (linkText="Organizations")
		private WebElement orgLink;

		public WebElement getOrgLink() {
			return orgLink;
		}
		@FindBy (linkText = "Contacts")
		private WebElement contactEdt;
		
		public WebElement getContactEdt() {
			return contactEdt;
		}
		
		@FindBy(linkText = "More")
		WebElement moreLnk;
		
		public WebElement getMoreLnk() {
			return moreLnk;
		}
		
		@FindBy(linkText = "Campaigns")
		WebElement campainsLnk;
		
		public WebElement getCampainsLnk() {
			return campainsLnk;
		}
		
		
		public void navigateToCampaign() {
			moreLnk.click();
			campainsLnk.click();
		}
		
		@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
    	private	WebElement logOutimg;
		
        @FindBy(linkText = "Sign Out")
         private WebElement SignOutLnk;
 
		public WebElement getLogOut() {
			return logOutimg;
		}
		
		public WebElement getSignOutLnk() {
			return SignOutLnk;
		}


		


		public void LogOut() {
			Actions act=new Actions(driver);
			act.moveToElement(logOutimg).perform();
			
			SignOutLnk.click();
		}
		
		
		
		
		
		
		
		
}
