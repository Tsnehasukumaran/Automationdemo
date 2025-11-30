package testngpkg;


import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AssertPg {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
		
	}
	@Test
	public void titleVerification() {
		String ExpTitle="Electronics,Cars,Fashion,Collectibles & More | eBay";
		String ActTitle=driver.getTitle();
		Assert.assertEquals(ExpTitle, ActTitle);
	}
	@Test
	public void logoverification() {
	}
	}
		

