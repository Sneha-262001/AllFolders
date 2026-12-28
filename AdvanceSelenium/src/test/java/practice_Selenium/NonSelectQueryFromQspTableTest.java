package practice_Selenium;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class NonSelectQueryFromQspTableTest {
	public static void main(String[] args) throws SQLException {
		//create driver object
		Driver driver=new Driver();
		
		//register the driver
		DriverManager.registerDriver(driver);
		
		//get connection
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/tekpyramid","root","root");
		
		//create statement
		Statement state=conn.createStatement();	
		String query = "insert into qspiders values('ram',004,754321);";
		
		//execute statement
		int result = state.executeUpdate(query);
		System.out.println(result);
		
		//close coonection 
		conn.close();
		
	}
}
