package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResponseCodePg {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}

	@Test
	public void fbResponseCode() throws Exception {
		List<WebElement> li=driver.findElements(By.tagName("a"));
		for(WebElement ele:li){
			
			String link=ele.getAttribute("href");
			verifyRC(link);
		}

		}
	
	
	private void verifyRC(String link) throws Exception{
		URI ob=new URI (link);
		HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		int responseCode=con.getResponseCode();
		System.out.println(responseCode);
		if(responseCode==200) {
			System.out.println(link+"-------> is a successful link");
		}
		else if(responseCode==404) {
			System.out.println("--------->Broken link");
		}
		else {
			System.out.println("--------->Other links");
		}

}
}
