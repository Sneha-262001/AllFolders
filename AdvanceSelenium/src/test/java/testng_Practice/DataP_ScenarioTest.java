package testng_Practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import objectRepo.LoginPage;

public class DataP_ScenarioTest {
	@Test(dataProvider="storeData")
	public void  getData(String USERNAME,String PASSWORD) {
	
		WebDriver driver=new ChromeDriver();
		driver.get("http://localhost:8888");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		LoginPage lp= new LoginPage(driver);
		lp.loginToApp(USERNAME, PASSWORD);
	}
	
	@DataProvider
	public Object[][] storeData() {
		//storing the data
		Object[][] obj=new Object[2][2];
		obj[0][0]="admin";
		obj[0][1]="admin";
		
		obj[1][0]="admin";
		obj[1][1]="password";
		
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
