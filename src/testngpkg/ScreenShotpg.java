package testngpkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ScreenShotpg {
ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/sneha/OneDrive/alert.html");
		driver.manage().window().maximize();
		
	}
	@Test
	public void screenshot() throws IOException {
		File c=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(c, new File("C:\\Users\\sneha\\OneDrive\\Desktop\\screenshot.png"));
		
		WebElement button=driver.findElement(By.xpath("/html/body/input[1]"));
		File buttomimg= button.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(buttomimg,new File("./screenshot/buttonimg.png"));
	}

}
