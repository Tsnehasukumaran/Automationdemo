package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Contains {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void regRd() {
		driver.findElement(By.xpath("//*[contains(@placeholder,'Enter your full name')]")).sendKeys("sneha");
		driver.findElement(By.xpath("//input[contains(@name,'btnchkavail')]")).click();
		
	
	}
	
	}


