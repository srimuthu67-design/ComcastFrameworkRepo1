package practice.testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CreateContact_DP_Test {
	
	
	
	@Test(dataProvider="getData")
	public void createContactTest(String firstname, String lastname) {
		System.out.println("FirstName:"+firstname+", LastName:"+lastname);
	}
	
	@DataProvider
	public Object[][] getData(){
		
		Object[][] objArr=new Object[3][2];
		objArr[0][0]="Shree";
		objArr[0][1]="Suresh";
		
		objArr[1][0]="Suresh";
		objArr[1][1]="velsamy";
		
		objArr[2][0]="Navirah";
		objArr[2][1]="Suresh";
		return objArr;
		
	}

}
