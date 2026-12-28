package practice_Selenium;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


public class SoftAssertTest {

	@Test

	public void m1() {
		SoftAssert sa= new SoftAssert();
		System.out.println("--step1---");
		System.out.println("--step2---");
		sa.assertEquals("a", "a");
		//Assert.assertEquals("a", "b","expecting b value frommethod m1");//gives message along with the exception
		System.out.println("--step3---");
		sa.assertEquals("a", "b");
		System.out.println("--step4---");
		sa.assertAll();
	}
	
	@Test

	public  void m2() {

		int a=10;
		SoftAssert sa= new SoftAssert();
		System.out.println("--step5---");
		System.out.println("--step6---");
		Assert.assertNull(a);
		System.out.println("--step7---");
		sa.assertAll();
		System.out.println("--step8---");
	
	}
	}
