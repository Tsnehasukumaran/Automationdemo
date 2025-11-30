package testngpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGPg {
	
	@BeforeTest
	public void setUp() {
		System.out.println("Browser opening");
		
	}
	@BeforeMethod 
	public void urlLoading() {
		System.out.println("Open url");
		
	}
	@Test(priority = 2, invocationCount = 3)
	public void test1() {
		System.out.println("test 1");
		
	}
	@Test(priority = 4, enabled = true)
	public void test2() {
		System.out.println("test 2");
		
		
	}
	@Test(priority = 1, groups ="smoke")
	public void test3() {
		System.out.println("test 3");
		
	}
	@Test(priority = 3, dependsOnMethods ={"test2"})
	public void test4() {
		System.out.println("test 4");
		}
		
		@Test(groups = {"smoke","sanity"})
		public void test5() {
			System.out.println("test 5");
				
		
		
	}
	@AfterMethod
	public void aftermethod() {
		System.out.println("Test Report");
		
	}
	@AfterTest
	public void aftertest() {
		System.out.println("Browser closing");
		
	}
	
	

}
