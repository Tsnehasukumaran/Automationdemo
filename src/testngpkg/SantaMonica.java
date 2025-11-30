package testngpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SantaMonica {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {

	driver = new ChromeDriver();
	driver.get("https://santamonicaedu.in/");
	driver.manage().window().maximize();
	}


@Test
public void responseCode() throws Exception{
	List<WebElement> li=driver.findElements(By.tagName("a"));
	int linkCount=li.size();
	System.out.println("Total no. of links present="+linkCount);
	
	for(WebElement ele:li) {
		String link=ele.getAttribute("href");
		String linkText=ele.getText();
		System.out.println(linkText+"------->"+link);
		
		URI ob=new URI(link);
		HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		int responseCode=con.getResponseCode();
		System.out.println(responseCode);
		
		if(responseCode == 404) {
			System.out.println(link+"-------> is a broken link");
		}
		else {
			System.out.println("other links");
		}
		
	}
  }
}

	



	

