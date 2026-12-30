package com.commonutilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtilities {
//  Read the below field data from Excel	
//  firstName
//	lastName
//	postalCode
	
	private String filepath;
	
	public ExcelUtilities(String filepath) {
		this.filepath=filepath;
	}
	
	public void setFilePath(String file) {
		this.filepath=file;
	}
	
	public String getValue(int rownum, int colnum, String sheet) throws IOException{
	
	FileInputStream fis = new FileInputStream(this.filepath);
	
	Workbook wb = WorkbookFactory.create(fis);
	
	Sheet sh = wb.getSheet(sheet);
	
	Row row = sh.getRow(rownum);
	
	Cell cell = row.getCell(colnum);
	
	if(cell!=null) {
		try{
		return (cell.getStringCellValue());
		}
		catch(Exception e) {
			return Double.toString(cell.getNumericCellValue());	
		}
	}
	
	return "";
	
	}
	
}
