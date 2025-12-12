package practice_datadriventesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Read_Data_Basedon_Condition {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
FileInputStream f1=new FileInputStream("./TestData/TestScriptdata.xlsx");
		String TC="tc_02";
		boolean flag=false;
		Workbook wb=WorkbookFactory.create(f1);
		Sheet sh=wb.getSheet("org");
		String data1="";
		String data2="";
		String data3="";
		int rowCount=sh.getLastRowNum();
		
		for(int i=0;i<=rowCount;i++) {
			String data=sh.getRow(i).getCell(0).toString();
			if(data.equals(TC)) {
				flag=true;
				data1=sh.getRow(i).getCell(1).toString();
				data2=sh.getRow(i).getCell(2).toString();
				data3=sh.getRow(i).getCell(3).toString();
				}
		}
		if(flag==true)
			System.out.println(data1+"\t"+ data2+"\t"+ data3);
		else
			System.out.println(TC+ "is not available");
		    wb.close();
	}
}
