package testng_Practice;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genenricLibraries.BaseClass;

@Listeners
public class DemoTest extends BaseClass {

	@Test(groups="smoke", invocationCount=3)

	public void m1() {
		System.out.println("print");
		//Assert.fail();
	}

	@BeforeMethod(groups="regression")

	public void bm() {
		System.out.println("beforemethod");
	}
	
	@BeforeMethod(groups="regression")

	public void bm1() {
		System.out.println("beforemethod1");
	}

	@BeforeSuite(groups="regression")
	public void bs() {
		System.out.println("beforesuite");
	}

	@BeforeClass(groups="regression")
	public void bc() {
		System.out.println("beforeclass");
	}

	@AfterMethod
	public void am() {
		System.out.println("aftermethod");
	}

	@AfterSuite
	public void as() {
		System.out.println("AfterSuite");
	}

	@AfterClass
	public void ac() {
		System.out.println("AfterClass");
	}
	
	@AfterClass
	public void ac1() {
		System.out.println("AfterClass1");
	}
	
	@Test
	public void impact() {
		System.out.println("impacted areas");
	}
}
