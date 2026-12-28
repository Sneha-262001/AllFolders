package practice_Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertTest {

	@Test

	public  void m1() {
		System.out.println("--step1---");
		System.out.println("--step2---");
		Assert.assertEquals("a", "a");
		//Assert.assertEquals("a", "b","expecting b value frommethod m1");//gives message along with the exception
		System.out.println("--step3---");
		System.out.println("--step4---");
	}

	@Test

	public  void m2() {

		int a=10;
		System.out.println("--step5---");
		System.out.println("--step6---");
		Assert.assertNotNull(a);
		System.out.println("--step7---");
		System.out.println("--step8---");

	}
	
	@Test

	public  void m3() {
		String exp="vtiger CRM 5";
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://localhost:8888");
		String title=driver.getTitle();
		Assert.assertTrue(title.contains(exp));
		System.out.println(title);
		
	}
	
	@Test

	public  void m4() {
		String exp="vtiger CRM 5";
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://localhost:8888");
		String title=driver.getTitle();
		Assert.assertTrue(title.startsWith(exp));

}
}