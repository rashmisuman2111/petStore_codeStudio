package api.utilities;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name="AllData")
	public String[][] allDataProvider() throws EncryptedDocumentException, IOException{
		String fname = "./src/test/resources/testData/userTestData.xlsx";
		int rownum = FileLib.getlastRowNumber(fname, "UserTestdata");
		int cellnum = FileLib.getLastCellNumber(fname, "UserTestdata");
		String [][] data = new String[rownum][cellnum] ;
		for(int i=1; i<=rownum;i++) {
			for (int j = 0; j < cellnum; j++) {
			data[i-1][j] = FileLib.getExcelData(fname,"UserTestdata", i, j);
				
			}
		}
		return data;
	}
	
	
	@DataProvider(name="usernameData")
	public String[] userNameDataProvider() throws EncryptedDocumentException, IOException{
		String fname = "./src/test/resources/testData/userTestData.xlsx";
		int rownum = FileLib.getlastRowNumber(fname, "UserTestdata");
		String [] data = new String[rownum];
		for(int i=1; i<=rownum;i++) {
			data[i-1] = FileLib.getExcelData(fname,"UserTestdata", i, 1);
		}
		return data;
	}
}
