package testng_Practice;

import org.testng.Assert;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

import genenricLibraries.BaseClass;

public class Sample_Test  {

	@Test

	public void sample_m4() {
		System.out.println("create");
		//Assert.fail();
	}

	@Test(dependsOnMethods="sample_m4",priority= -1,invocationCount=2)

	public void sample_m2() {
		System.out.println("edit");
		
	}

	@Test(dependsOnMethods="sample_m2")

	public void sample_m3() {
		System.out.println("delete");
	}
	
	@Test(invocationCount=0)

	public void sample_m1() {
		System.out.println("test");
	}
	
	@Test(alwaysRun= false)

	public void sample_m5() {
		System.out.println("post");
	}
	
	//@Ignore
	
	public void sample_m6() {
		System.out.println("print");
	}
}
