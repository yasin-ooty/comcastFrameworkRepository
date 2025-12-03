package com.comcast.crm.objectRepository;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	public LoginPage(WebDriver driver){
		this.driver=driver;
		 PageFactory.initElements(driver,this); 
	 }
    //Rule:1-create class for every page
    //Rule:2-create object using @find By
@FindBy(name="user_name")
private WebElement userEdit;

@FindBy(name="user_password")
private WebElement passwordEdit;

@FindBy(id="submitButton")
private WebElement loginBtn;


//Rule:3-Object creation in TestScript done

//Rule:4- Object Encapsulation

public WebElement getUserEdit() {
	return userEdit;
}

public WebElement getPasswordEdit() {
	return passwordEdit;
}

public WebElement getLoginBtn() {
	return loginBtn;
}

//Rule:5- Directly Provide Action(Business Method)

public void loginToApp(String url,String username,String Password) {
	driver.get(url);
	driver.manage().window().maximize();
	userEdit.sendKeys("admin");
	passwordEdit.sendKeys("admin");
	loginBtn.click();
}
    








}
