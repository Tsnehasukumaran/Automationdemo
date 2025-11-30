package testngpkg;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DataDriven {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		
	}
	@Test
	public void datadrivenTestM() throws IOException {
		driver.get("https://www.facebook.com/");
		FileInputStream fil=new FileInputStream("C:\\Users\\sneha\\OneDrive\\Desktop\\New Folder\\Book.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(fil);
		XSSFSheet sht=wb.getSheet("Sheet1");
		int rowCnt=sht.getLastRowNum();
		
		for(int i=1;i<=rowCnt;i++)
		{
			String userName=sht.getRow(i).getCell(0).getStringCellValue();
			System.out.println("username :"+userName);
			String passWrd=sht.getRow(i).getCell(1).getStringCellValue();
			System.out.println("password :"+passWrd);
			driver.findElement(By.name("email")).clear();
			driver.findElement(By.name("email")).sendKeys(userName);
			driver.findElement(By.name("pass")).sendKeys(passWrd);
			driver.findElement(By.name("login")).click();
			
		}
		
		
	}

}
