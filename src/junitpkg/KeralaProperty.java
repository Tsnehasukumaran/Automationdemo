package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class KeralaProperty {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void loginkp() {
		driver.findElement(By.id("ulogin")).sendKeys("sukumaranthekkekara2005@gmail.com");
		driver.findElement(By.id("upass")).sendKeys("sneha@2005");
		driver.findElement(By.id("sub_logbtn")).click();
		String current = driver.getCurrentUrl();
		String expected="https://keralaproperty.in/member/myhome/";
		System.out.println(current);
		
		if(expected.equalsIgnoreCase(current)) {
			System.out.println("Url matching,login successfull");
		}
		else {
			System.out.println("url not matching");
		}
	
		System.out.println("pageTitle :"+driver.getTitle());
		WebElement logo = driver.findElement(By.xpath("/html/body/header/div[2]/div/a[1]/img"));
		
	
	
		if(logo.isDisplayed())
		{
			System.out.println("logo is present");
		}
		else {
			System.out.println("lodo not present");
		}
		
		WebElement drop =driver.findElement(By.xpath("//a[@class=\"dropdown-toggle\"]"));
		Select ob = new Select(drop);
		ob.selectByVisibleText("Ernakulam");
		System.out.println();
		
	
		}
		
		
	    
		
		
		
	}


