package practice_Selenium;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class SelectQueryFromQspTable {
	public static void main(String[] args) throws SQLException {


		//step1-create the driver object
		Driver driver=new Driver();

		//step2-register the driver
		DriverManager.registerDriver(driver);
		
		//step3-get the connection for database
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3307/tekpyramid","root","root");
		//step4-create the statement
		Statement state=conn.createStatement();
		String query="select * from qspiders;";
		//step5-execute query
		ResultSet result=state.executeQuery(query);
		System.out.println(result.getMetaData()+" ");
		while(result.next()) {
			System.out.println(result.getString(1)+"\t"+result.getString(2)+"\t"+result.getString(3));
		}
		//step6-close database
		conn.close();
	}
}