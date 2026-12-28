package practice_Selenium;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class ReadingDataFrom_DatabaseDeselect {
	public static void main(String[] args) throws SQLException {
		//create driver object
		Driver driver=new Driver();
		//the above driver is from jdbc
		//register the driver
		DriverManager.registerDriver(driver);
		
		//get connection
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/tekpyramid","root","root");
		
		//create statement
		Statement state=conn.createStatement();	
		String query = "insert into employee values('ram','chennai',754321);";
		
		//execute statement
		int result = state.executeUpdate(query);
		System.out.println(result);
		
		//close coonection 
		conn.close();
		
	}
}
