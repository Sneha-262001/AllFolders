package testng_Practice;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class AnnotationTest {

	@BeforeSuite
	public void before_suite() {
		System.out.println("before suite");
	}

	@BeforeTest
	public void before_test() {
		System.out.println("before test");
	}

	
}