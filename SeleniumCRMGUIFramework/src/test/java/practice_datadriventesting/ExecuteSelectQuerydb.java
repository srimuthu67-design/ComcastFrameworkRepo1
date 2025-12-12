package practice_datadriventesting;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class ExecuteSelectQuerydb{

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
//		Step1: Load/Register the database driver
		Driver driverRef=new Driver();
		DriverManager.registerDriver(driverRef);
		
//		Step2: connect to database
		Connection connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/muthu", "root", "root");
		System.out.println("====Done====");
		
//		Step3: create Sql statement
		Statement stat = connect.createStatement();
		
//		Step4: execute select query and get result
		ResultSet res = stat.executeQuery("Select * from advsel");
		while(res.next()) {
		System.out.println(res.getString(1) + "\t" + res.getString(2) + "\t" + res.getString(3));
		}
		
		
//		step5: Close the connection
		connect.close();
	}

}
