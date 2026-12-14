package com.practice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingExcel {
public static void main(String[] args) throws IOException {
	//create object of fileinputstream
	FileInputStream fis=new FileInputStream("./src/test/resources/test-specific-data/Test_Specific_Data.xlsx");
    //create the object of XSSFWorkbook
    XSSFWorkbook bk=new XSSFWorkbook(fis);
    //sheet navigation
    XSSFSheet sheet= bk.getSheet("Sheet1");
    //navigate to row
    XSSFRow row=sheet.getRow(3);
    //navigate to cell
    XSSFCell cell=row.getCell(2);
    //converting cell value to string
    String cellvalue=cell.getStringCellValue();
    System.out.println(cellvalue);
    //close workbook
    bk.close();
    //close input stream
    fis.close();

}
}
