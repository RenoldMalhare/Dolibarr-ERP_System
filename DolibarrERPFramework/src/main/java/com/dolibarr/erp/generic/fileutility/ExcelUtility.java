package com.dolibarr.erp.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
    public String getDataFromExcel(String sheetName, int rowNum, int colNum) throws EncryptedDocumentException, IOException {
	    FileInputStream fis = new FileInputStream("./src/test/resources/testDataDolibarr/DolibarrThirdparty.xlsx");	
    	    Workbook wb = WorkbookFactory.create(fis);
    	    
    	    String data = wb.getSheet(sheetName).getRow(rowNum).getCell(colNum).toString();
    	    wb.close();
    	    return data;
    }
    
    public int getRowCount(String sheetName) throws EncryptedDocumentException, IOException {
    	    FileInputStream fis = new FileInputStream("./src/test/resources/testDataDolibarr/DolibarrThirdparty.xlsx");	
 	    Workbook wb = WorkbookFactory.create(fis);
        int rowcount = wb.getSheet(sheetName).getLastRowNum();
        wb.close();
    	    return rowcount;
    }
    
    public void setDataintoExcel(String sheetName, int rowNum, int cellNum, String data) throws EncryptedDocumentException, IOException {
      	FileInputStream fis = new FileInputStream("./src/test/resources/testDataDolibarr/DolibarrThirdparty.xlsx");	
 	    Workbook wb = WorkbookFactory.create(fis);
 	    
 	    Row row = wb.getSheet(sheetName).getRow(rowNum);
 	    
 	    Cell newcell = row.createCell(cellNum);
 	    newcell.setCellType(CellType.STRING);
 	    newcell.setCellValue(data);
 	    
 	    FileOutputStream fos = new FileOutputStream("./src/test/resources/testDataDolibarr/DolibarrThirdparty.xlsx");
        wb.write(fos);
        wb.close();
    }
}
