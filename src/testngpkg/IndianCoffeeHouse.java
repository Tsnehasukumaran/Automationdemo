package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class IndianCoffeeHouse {
ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.indiancoffeehouse.com/");
		driver.manage().window().maximize();
		
	}
	@Test
	public void indiancofeehouse()  {
		WebElement logo=driver.findElement(By.xpath("//img[contains(@class,'logo')]"));
		   boolean output=logo.isDisplayed();
		   
	   
	   if(output==true) {
		   System.out.println("logo is present");
		   
	   }
	   else {
		   System.out.println("logo not present");
		   }
	   WebElement whoweare=driver.findElement(By.linkText("WHO WE ARE"));
	   whoweare.click();
	   WebElement aboutus=driver.findElement(By.linkText("ABOUT US"));
	   aboutus.click();
	   
	   String url=driver.getCurrentUrl();
	   String currenturl="https://www.indiancoffeehouse.com/about-us";
	   
	   System.out.println("pageTitle :"+driver.getTitle());
	   JavascriptExecutor js=(JavascriptExecutor)driver;
	   WebElement contact=driver.findElement(By.linkText("Contact"));
	   js.executeScript("arguments[0].scrollIntoView(true);",contact);
	   
	   System.out.println("scrolled to contact link");
	   contact.click();
	   driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/input[1]")).sendKeys("sneha");
	   driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/input[2]")).sendKeys("341257890");
	   driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/input[3]")).sendKeys("adcf@gmail.com");
	   driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/textarea")).sendKeys("gdstyiomnbvcxdrt");
	
	}

}
