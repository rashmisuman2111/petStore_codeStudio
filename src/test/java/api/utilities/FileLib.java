package api.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/* this is generic method for reading the data from excel file
 * @param sheetname
 * @return String
 * @throws IOException
 */

public class FileLib {


	public static String getExcelData(String fName, String sheetName, int row, int cell) throws IOException {
	    FileInputStream fis = new FileInputStream(fName);
	    Workbook wb = WorkbookFactory.create(fis);
	    
	    // SIMPLE 2-LINE FIX: Replaces .getStringCellValue() to handle text and numbers perfectly
	    org.apache.poi.ss.usermodel.DataFormatter formatter = new org.apache.poi.ss.usermodel.DataFormatter();
	    String data = formatter.formatCellValue(wb.getSheet(sheetName).getRow(row).getCell(cell));
	    
	    wb.close(); // Closes the file cleanly
	    return data;
	}
	
	public static void setExcelData(String fileName,  String sheetName, int row, int cell, String value) throws IOException {
		
		FileInputStream fis = new FileInputStream(fileName);
		Workbook wb= WorkbookFactory.create(fis);
		 wb.getSheet(sheetName).getRow(row).getCell(cell).setCellValue(value);
		 FileOutputStream fos = new FileOutputStream("./testData/userTestData.xlsx");
		 wb.write(fos);
		 wb.close();
	}
	
	
	public static int getlastRowNumber(String fname, String sheetName) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis = new FileInputStream(fname);
		Workbook wb= WorkbookFactory.create(fis);
		int rowCount = wb.getSheet(sheetName).getLastRowNum();
		
		return rowCount;
	}

public static int getLastCellNumber(String fname, String sheetName) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis = new FileInputStream(fname);
		Workbook wb= WorkbookFactory.create(fis);
		int cellCount = wb.getSheet(sheetName).getRow(0).getLastCellNum();
		
		return cellCount;
	}

		

	

		


}
