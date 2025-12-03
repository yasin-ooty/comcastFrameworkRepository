package com.comcast.crm.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JsonUtility {

	public String getDataFromJsonFile(String key) throws Throwable {
		//FileInputStream fis =new FileInputStream("./configAppdata/appCommonData.Json");
		
		JSONParser parser=new JSONParser();
		Object obj=parser.parse(new FileReader("./configAppdata/appCommonData.Json"));
		JSONObject map = (JSONObject)obj;
		String data=(String) map.get(key);
		
		return data;
		
	}
}
