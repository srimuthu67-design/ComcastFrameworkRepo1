package practice_datadriventesting;

import static org.testng.Assert.fail;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.Assert;
import org.testng.annotations.Test;

	import com.mysql.jdbc.Driver;

public class SampleUnitTestDB {
	
	@Test
	public void checkTest() throws Throwable {
		String expname="shree";
		boolean flag=false;
		Connection connect=null;
		try {
//		Step1: Load/Register the database driver
		Driver driverRef=new Driver();
		DriverManager.registerDriver(driverRef);
		
//		Step2: connect to database
		connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/muthu", "root", "root");
		System.out.println("====Done====");
		
//		Step3: create Sql statement
		Statement stat = connect.createStatement();
		
//		Step4: execute select query and get result
		ResultSet res = stat.executeQuery("Select * from advse");
		while(res.next()) {
			String name=res.getString(2);
			if(name.equals(expname)) {
				flag=true;
			System.out.println(expname + " is available.");
			}
		}
		if(!flag) {
			System.out.println(expname + " is not available");
			Assert.fail();
		}
		}catch(Exception e) {
			System.out.println("Exception handled");
		}
		finally {
		
//		step5: Close the connection
		connect.close();
		System.out.println("Connection closed");
		}
	}

}
