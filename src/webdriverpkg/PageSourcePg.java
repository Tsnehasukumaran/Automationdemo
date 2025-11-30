package webdriverpkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class PageSourcePg {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		String pageSrc=driver.getPageSource();
		
		if(pageSrc.contains("Google")) {
			System.out.println("Text present");
		}
		else {
			System.out.println("Text missing");
		}

	}

}
