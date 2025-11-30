package testngpkg;

import java.util.ArrayList;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHndlPg {
	ChromeDriver driver;
	@BeforeTest
	public void setUo() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/popup.php");
		
	}
	@Test
	public void windowHandle() {
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.ebay.com/");
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.google.com/");
		
		ArrayList<String> li=new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(li.get(1));
		
	}
	

}
