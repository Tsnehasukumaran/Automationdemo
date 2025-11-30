package testngpkg;

import java.awt.AWTException;
import java.awt.Robot;

import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUploadPg {
	ChromeDriver driver;


@BeforeTest
public void setUp() {
	driver=new ChromeDriver();
}
	
	@Test
	public void upload() throws InterruptedException, AWTException {
		driver.get("https://smallpdf.com/word-to-pdf");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[1]/header/div[2]/div/div/label/form/label/div/div[2]/div[2]/button[1]/span")).click();
		Thread.sleep(2000);
		fileUpload("\"C:\\Users\\sneha\\OneDrive\\Desktop\\seleniumnote.file.docx\"");
		driver.findElement(By.xpath("//*[@id=\"app\"]/div/div/div[3]/div[2]/div[2]/div/div/div[2]/div/div[2]/div[2]/div[1]/div/button[1]/div")).click();
		
		
	
	
}

	private void fileUpload(String filepath) throws AWTException {
		StringSelection str=new StringSelection(filepath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str, null);
		
	
	Robot rob=new Robot();
	rob.keyPress(KeyEvent.VK_CONTROL);
	rob.keyPress(KeyEvent.VK_V);
	
	rob.delay(2000);
	rob.keyPress(KeyEvent.VK_ENTER);
	rob.keyRelease(KeyEvent.VK_ENTER);
	rob.delay(2000);
	
}
}