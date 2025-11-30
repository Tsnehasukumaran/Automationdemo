package testngpkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterisationpgm {
ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://rishiherbalindia.linker.store/");
		driver.manage().window().maximize();

}
	@Test
	@Parameters({"usrname","psswd"})
	public void login() {
		WebElement myacc=driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/a/span"));
		myacc.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement log=driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/ul/li[5]/a"));
		log.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement Email=driver.findElement(By.name("email"));
		Email.sendKeys("abcd@yopmail.com");
		Email.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement Password=driver.findElement(By.name("password"));
		Password.sendKeys("134da");
		WebElement login=driver.findElement(By.xpath("//*[contains(@type,'submit')]"));
		login.click();
	}
}
