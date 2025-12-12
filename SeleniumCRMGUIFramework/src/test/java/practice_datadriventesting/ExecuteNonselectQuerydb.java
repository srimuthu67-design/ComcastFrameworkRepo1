package practice_datadriventesting;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class ExecuteNonselectQuerydb {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		//Step1: Load/Register the database driver
		Driver driverRef=new Driver();
		DriverManager.registerDriver(driverRef);
		
//		Step2: connect to database
		Connection connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/muthu", "root", "root");
		System.out.println("====Done====");
		
//		Step3: create Sql statement
		Statement stat = connect.createStatement();
		
		//Step4:Execute insert query and get the result
		int res=stat.executeUpdate(" insert into advsel values('6','Shre','AT2411')");
		System.out.println(res);
		
		//Step5: Close the connection
		connect.close();
	}

}
