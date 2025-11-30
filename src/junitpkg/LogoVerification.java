package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LogoVerification {
   ChromeDriver driver;
   
   @Before
   public void setUp() {
	   driver=new ChromeDriver();
	   driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	   driver.manage().window().maximize();
   }
   @Test
   public void logoVerification() {
	   WebElement logo=driver.findElement(By.xpath("/html/body/div[1]/div/div[1]"));
	   boolean output=logo.isDisplayed();
	   
   
   if(output==true) {
	   System.out.println("logo is present");
	   
   }
   else {
	   System.out.println("logo not present");
	   }
   }
}   
   


