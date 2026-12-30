package com.qa.webportal.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Excelutils {
	
	public static Workbook wbook;
	public static Sheet sheet;
	
	public static final String TEST_DATA_SHEET="src/test/resources/testdata/UserRegistration.xlsx";
	
	
	public static Object[][] excelRegistration(String sheetName) {
		
		Object obj[][]= null;
		
		try {
			FileInputStream fis = new FileInputStream(TEST_DATA_SHEET);
			wbook = WorkbookFactory.create(fis);
			sheet = wbook.getSheet(sheetName);
			System.out.println("Total rows:" +sheet.getLastRowNum()+ "Total columns:" +sheet.getRow(0).getLastCellNum());
			obj= new Object[sheet.getLastRowNum()][sheet.getRow(0).getLastCellNum()];
			
			for(int i=0; i<sheet.getLastRowNum(); i++) {
				for(int j=0; j<sheet.getRow(0).getLastCellNum();j++) {
					obj[i][j]= sheet.getRow(i+1).getCell(j).toString();
				}
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (EncryptedDocumentException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return obj;
	}
	

}
