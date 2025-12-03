package com.comcast.crm.generic.webdriverutility;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

	public int getRandomNumber() {
		Random random=new Random();
		int randomNum = random.nextInt();
		return randomNum;
	}
		
	public String getDateFormat() {
		Date date=new Date();
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		String actDate = sdf.format(date);
		return actDate;	
	}
}
