package junitpkg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffProblm {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
		
		@Test
		public void linkcount() {
			List<WebElement> li=driver.findElements(By.tagName("a"));
			int linkCount=li.size();
			if(linkCount==30) {
				System.out.println("Number of links is 30");
			}
			else {
				System.out.println("Number of links is not 30");
			}
			WebElement text=driver.findElement(By.xpath("html/body/div[2]/div[2]/form/div/div[1]/h2"));
			
			if(text.isDisplayed()) {
				System.out.println("Text is present");
			}
			else {
				System.out.println("Text is not present");
			}
			
	}
	
	

}
