package com.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.comcast.crm.generic.fileutility.ExcelUtility;

public class GetProductInfo {

	@Test(dataProvider = "getData")
	public void getProductinfo(String brandName,String produtName) {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("http://amazon.in");
		
		//search product
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys(brandName,Keys.ENTER);
		
		//capture product info
		String x= "//span[text()='"+produtName+"']/../../../..//span[@class='a-price-whole']";
	String price=	driver.findElement(By.xpath(x)).getText();
		System.out.println(price);
		driver.quit();
	}
		@DataProvider
		public Object[][] getData() throws Throwable {
			ExcelUtility elib=new ExcelUtility();
			int rowcount=elib.getRowCount("product");
			
			Object[][] objArr=new Object[rowcount][2];
			for(int i=0;i<rowcount;i++) {
			objArr[i][0]=elib.getDataFromExcel("product", i+1, 0);
			objArr[i][1]=elib.getDataFromExcel("product", i+1, 1);
			}
			return objArr;	
		
			
			
		}
}
