package practice_datadriventesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultipleDataFromExcel {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		FileInputStream f1=new FileInputStream("./TestData/TestScriptdata.xlsx");
		
		Workbook wb=WorkbookFactory.create(f1);
		Sheet sh=wb.getSheet("Sheet1");
		
		int rows=sh.getLastRowNum();
		
		for(int i=1;i<=rows;i++) {
			Row row=sh.getRow(i);
			
			String column1=row.getCell(0).getStringCellValue();
			String column2=row.getCell(1).getStringCellValue();
			
			System.out.println(column1 +"\t"+ column2);
		}
		
		
		

	}

}
