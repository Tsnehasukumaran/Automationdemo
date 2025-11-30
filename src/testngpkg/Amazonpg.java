package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Amazonpg {
ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=3578486632263599518&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9149328&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		driver.manage().window().maximize();
	}
	@Test
	public void AmazonMouseHover() {
		WebElement En=driver.findElement(By.xpath("//*[contains(@class,'icp-nav-link-inner')]"));
		WebElement signin=driver.findElement(By.xpath("//*[contains(@id,'nav-link-accountList-nav-line-1')]"));
		Actions act=new Actions(driver);
		act.moveToElement(En).perform();
		act.moveToElement(signin).perform();
		
	}
		
	

}
