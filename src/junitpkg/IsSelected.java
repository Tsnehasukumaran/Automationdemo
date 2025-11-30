package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelected {
	ChromeDriver driver;
	   
	   @Before
	   public void setUp() {
		   driver=new ChromeDriver();
		   driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		   driver.manage().window().maximize();
	   }
	   @Test
	   public void Selected() {
		   WebElement gender=driver.findElement(By.xpath("//*[contains(@name,'gender')]"));
		   boolean output=gender.isSelected();
		   
	   
	   if(output==true) {
		   System.out.println("gender is selected");
		   
	   }
	   else {
		   System.out.println("gender not selected");
		   }
	   }
	}   
	   




