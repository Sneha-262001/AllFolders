package testng_Practice;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider_2Test {
	
	@Test(dataProvider="products")
	public void  getData(String company,int price) {
		System.out.println(company+" "+price);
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
	
	
	@DataProvider
	public Object[][] products() {
		
		Object[][] obj=new Object[2][2];
		obj[0][0]="Laptop";
		obj[0][1]=50000;
		
		obj[1][0]="Samsung";
		obj[1][1]=30000;
		
		return obj;
		
	}
}
