package com.comcast.crm.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	public String getDataFromExcel(String sheetName,int row,int cellnum) throws Throwable {
		FileInputStream fis=new FileInputStream("./testScriptdata/TestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		String orgname = wb.getSheet(sheetName).getRow(row).getCell(cellnum).getStringCellValue();
		wb.close();
		return orgname;
	}
	
	public int getRowCount(String sheetName) throws Throwable {
		FileInputStream fis=new FileInputStream("./testScriptdata/TestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		int rowCount = wb.getSheet(sheetName).getLastRowNum();
		wb.close();
		return rowCount;
	}
	
	public String setDataToExcel(String sheetName,int rownum,int cellnum) throws Throwable {
		FileInputStream fis=new FileInputStream("./testScriptdata/TestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		wb.getSheet(sheetName).getRow(rownum).createCell(cellnum);
		
		FileOutputStream fos=new FileOutputStream("./testScriptdata/TestScriptData.xlsx");
		wb.write(fos);
		wb.close();
		
		
		return "";
		
	}
	
	
	
	
	
	
	
	
	
	
	
}
