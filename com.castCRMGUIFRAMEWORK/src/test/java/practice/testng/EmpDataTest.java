package practice.testng;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;

import com.comcast.crm.generic.fileUtility.ExcelUtility;

public class EmpDataTest {
	@DataProvider
	public Object[][] getData() throws EncryptedDocumentException, IOException {
		ExcelUtility eutil = new ExcelUtility();
		int rowcount = eutil.getRowCount("Details");
		System.out.println(rowcount);
		int cellcount = eutil.getCellCount("Details");
		System.out.println(cellcount);
		Object[][] objArr= new Object[rowcount][cellcount];
		
		try {
			for(int i=0;i<rowcount;i++) {
				for(int j=0;j<cellcount;j++) {
					if(eutil.getDataFromExcel("Details", rowcount, cellcount).isBlank()) {
						continue;
					}else {
						objArr[i][0]=eutil.getDataFromExcel("Details", rowcount, cellcount);
						objArr[i][1]=eutil.getDataFromExcel("Details", rowcount, cellcount);
						objArr[i][2]=eutil.getDataFromExcel("Details", rowcount, cellcount);
					}
				}
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return objArr;
	}

}
