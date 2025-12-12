package practice_datadriventesting;

import java.io.FileInputStream;
import java.util.Properties;

public class SampleDataDrivernTesting {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		//Step1:Get the java representation object
		
		FileInputStream f1=new FileInputStream("D:\\Selenium datas\\commondata.properties");
		
		//Step2:Load keywords using properties class
		
		Properties p1=new Properties();
		p1.load(f1);
		
		//Step3: Get Value based on key
		
		System.out.println(p1.getProperty("Browser"));

	}

}
