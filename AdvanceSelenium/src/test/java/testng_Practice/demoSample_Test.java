package testng_Practice;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genenricLibraries.BaseClass;
import genenricLibraries.SampleBase_Class;


@Listeners(genenricLibraries.SampleListenerImp.class)

public class demoSample_Test extends SampleBase_Class {
		
	@Test(retryAnalyzer=genenricLibraries.IReTryAnalyzerImpClass.class,groups="regression")

	public void sample_m4() {
		System.out.println("sample_m4");
	}

	@Test(groups="regression")

	public void sample_m2() {
		System.out.println("sample_m2");
	}


	@Test(groups="smoke")

	public void sample_m3() {
		System.out.println("sample_m3");
	}
	
	@Test(groups="regression")

	public void sample_m1() {
		System.out.println("sample_m1");
	}
}
