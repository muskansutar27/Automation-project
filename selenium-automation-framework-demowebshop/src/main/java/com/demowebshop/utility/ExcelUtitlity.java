package com.demowebshop.utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtitlity {
public String readCellData(String sheetname, int rownum,int cellnum) throws FileNotFoundException, IOException {
	XSSFWorkbook bk=new XSSFWorkbook(new FileInputStream(FrameworkConstants.exlpath));
	XSSFSheet sheet=bk.getSheet(sheetname);
	String data=sheet.getRow(rownum).getCell(cellnum).getStringCellValue();
	bk.close();
	return data;
}
public Object[][] getMultipleDataSets(String sheetName) throws IOException{
	XSSFWorkbook workbook= new XSSFWorkbook(new FileInputStream((FrameworkConstants.exlpath)));
	XSSFSheet sheet=workbook.getSheet(sheetName);
	int row=sheet.getLastRowNum();
	int col=sheet.getRow(0).getLastCellNum();
	Object[][] data=new Object[row][col];
	for (int i = 1; i <=row; i++) {
		for (int j = 0; j <= col; j++) {
			data[i-1][j]=sheet.getRow(i).getCell(j).getStringCellValue();
		}
		workbook.close();
	}
	return data;
	
}
}
