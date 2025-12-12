package practice_datadriventesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Write_Data_On_Excel {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		//Open the Excel in read mode
		FileInputStream fis=new FileInputStream("./TestData/TestScriptdata.xlsx");
		
		//Open the Workbook in read mode
		Workbook wb=WorkbookFactory.create(fis);
		
		//get the control of the sheet in read mode
		Sheet sh=wb.getSheet("org");
		
		//get the control of the row in read mode
		Row row=sh.getRow(1);
		
		//Write data in the cell
		Cell cell=row.createCell(4);
		cell.setCellType(CellType.STRING);
		cell.setCellValue("Fail");
		
		//switch to write mode
		FileOutputStream fos=new FileOutputStream("./TestData/TestScriptdata.xlsx");
		
		//Save the excel
		wb.write(fos);
		
		wb.close();
	}

}
