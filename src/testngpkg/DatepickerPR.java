package testngpkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DatepickerPR {
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.trivago.in/en-GB?themeId=280&sem_keyword=trivago.in&sem_creativeid=736272492893&sem_matchtype=e&sem_network=g&sem_device=c&sem_placement=&sem_target=&sem_adposition=&sem_param1=&sem_param2=&sem_campaignid=12420248128&sem_adgroupid=118398954396&sem_targetid=kwd-360615801578&sem_location=9149328&cipc=br&cip=9119000005&gad_source=1&gad_campaignid=12420248128&gbraid=0AAAAAD6-gN__v-EsMvpsedRXPLm8HtIBu&gclid=CjwKCAiAz_DIBhBJEiwAVH2XwG-N-ajZ3Ko1gWn-l_8W51mSwqSlOxDePCKmzfzsqbIqKiZoqkQBCBoCxdYQAvD_BwE");
		
		
	}
	@Test
	public void datepicker() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//span[@class='calender-btn']")).click();
		datePickMethod("December 2025","25");
		

}
	public void datePickMethod(String expmonth, String expdate) {
		while(true) {
			String month=driver.findElement(By.xpath("//div[@class='month-wrapper']//strong")).getText();
			System.out.println("Month "+month);
			if(month.equals(expmonth)) {
				break;
			}
			else {
				driver.findElement(By.xpath("//button[@aria-label='Nextmonth']")).click();
		
			}
		}
		List<WebElement> date=driver.findElements(By.xpath("//td[@class='day']"));
		 for(WebElement d:date) {
			 String datetext=d.getText();
			 if(datetext.equals(expdate)) {
				 d.click();
				 break;
			 }
		 }
	
		
		
		
	}
}
