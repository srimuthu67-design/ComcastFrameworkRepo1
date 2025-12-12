package practice_datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcel {
	
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//1.Get the excel path locations & java Object of the Physical ExcelFile
		FileInputStream F1=new FileInputStream("./TestData/TestScriptdata.xlsx");
		
		//2.Create Workbook in read mode
		Workbook wb=WorkbookFactory.create(F1); 
		
		//3.Get the control of the "org" sheet 
		Sheet sh= wb.getSheet("org");
		
		//4.get the control of the 1st row
		Row row=sh.getRow(1);
		
		//5.Get the control of the 2nd cell and read the String data
		Cell cell=row.getCell(3);
		//String data=cell.getStringCellValue();
		String data=row.getCell(3).toString();
		System.out.println(data);
		
		//6.Close the WorkBook
		wb.close();
	}

}
