package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragNdDrop {
ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		driver.manage().window().maximize();


}
	@Test
	public void DragDrop() {
		WebElement bank=driver.findElement(By.xpath("//*[@id=\"credit2\"]/a"));
		WebElement bankamnt=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		WebElement bankdest=driver.findElement(By.xpath("//*[@id=\"bank\"]/li"));
		WebElement bankamntdest=driver.findElement(By.xpath("//*[@id=\"amt7\"]"));
		WebElement sales=driver.findElement(By.xpath("//*[@id=\"credit1\"]/a"));
		WebElement salesdest=driver.findElement(By.xpath("//*[@id=\"loan\"]/li"));
		WebElement salesamnt=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		WebElement salesamntdest=driver.findElement(By.xpath("//*[@id=\"amt8\"]/li"));
		Actions act=new Actions(driver);
		act.dragAndDrop(bank,bankdest );
		
		act.dragAndDrop(bankamnt, bankamntdest);
		act.dragAndDrop(sales, salesdest);
		act.dragAndDrop(salesamnt, salesamntdest);
		act.perform();
		WebElement button=driver.findElement(By.xpath("//*[@id=\"equal\"]/a"));
		System.out.println(button.getText());
	}
}
