package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_4uhrie6xi7_e&adgrpid=155259814713&hvpone=&hvptwo=&hvadid=674893539977&hvpos=&hvnetw=g&hvrand=11689668206283549404&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9154790&hvtargid=kwd-776851800707&hydadcr=5619_2359467&gad_source=1");
		driver.manage().window().maximize();
	}
	
	@Test
	public void amazon() {
		driver.findElement(By.xpath("//input[contains(@name,'dropdown-selection')]")).sendKeys("mobiles");
		driver.findElement(By.xpath("//button[@name='submit.addToCart']")).click();
		
	}
	@After
	public void tearDown() {
		driver.close();
}
}
