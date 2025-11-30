package webdriverpkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverPg {

	public static void main(String[] args) {
		// ChromeDriver
		// EdgeDriver
		
		ChromeDriver driver=new ChromeDriver();//to open browser
		driver.get("https://www.google.com/");// to launch/load webapplication or url
		driver.manage().window().maximize();
		driver.close();
		driver.quit();

	}

}
