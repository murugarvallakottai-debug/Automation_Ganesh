package GenericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class File_Utility {               //creating 2 menthods calling from prop file and excel file

	
	public String readDataFromPropertyFile(String key) throws IOException {
		
		FileInputStream fis = new FileInputStream(FrameWorkConstants.propertyFileString); //FileInputStream-FileNotFoundException
		Properties pro = new Properties();
		pro.load(fis); //IoException
		String value = pro.getProperty(key);
		return value; //retrun type is String(public string)		
	}


    public String readDataFromExcelFile(String sheetName,int rowNum,int cellNum) throws EncryptedDocumentException, IOException
    {
    	
    	FileInputStream fis = new FileInputStream(FrameWorkConstants.excelFilepath);  //IOException
    	Workbook wb = WorkbookFactory.create(fis);//EncryptedDocumentException
    	String value = wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).getStringCellValue();   //create local variable-String
    	return value;
    }
}
  