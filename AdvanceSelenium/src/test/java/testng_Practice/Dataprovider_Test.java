package testng_Practice;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataprovider_Test {
	
	@Test(dataProvider="storeData")
	public void  getData(String company,String Location) {
		System.out.println(company+" "+Location);
		//execute same script with multiple times for given set of data
		
		/*this is used in travel domain regarding the details of the passengers like no of people, from location, to location, address
		 * banking application- creating multiple customers 
		 * */
	}
	
	@DataProvider
	public Object[][] storeData() {
		//storing the data
		Object[][] obj=new Object[3][2];
		obj[0][0]="testyantra";
		obj[0][1]="Bengaluru";
		
		obj[1][0]="tekpyramid";
		obj[1][1]="Pune";
		
		obj[2][0]="Infosys";
		obj[2][1]="Hyd";
		
		return obj;
	}
}
