package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.edge.EdgeDriver;

public class AlertPg {
EdgeDriver driver;
@Before
public void setUp() {
	driver=new EdgeDriver();
	driver.get("file:///C:/Users/sneha/Docs/alert.html");
}
@Test
public void Dropdown() {
	WebElement displayButton=driver.findElement(By.xpath("/html/body/input[1]"));
	displayButton.click();
	Alert a=driver.switchTo().alert();
	String alertText=a.getText();
	System.out.println(alertText);
	a.accept();//accept,dismiss()
	
	
	WebElement firstname=driver.findElement(By.xpath("/html/body/input[2]"));
	firstname.sendKeys("Sneha");
	
	
	WebElement lastname=driver.findElement(By.xpath("/html/body/input[3]"));
	lastname.sendKeys("Sukumaran");
	
	
	}

}



