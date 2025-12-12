package practice_datadriventesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.io.FileReader;
import java.io.IOException;
import org.testng.annotations.Test;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class CreateOrgUsingJSON {
	
	@Test
	public void createOrgtest() throws Exception{
	//public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		
		JSONParser parser=new JSONParser();
		Object obj=parser.parse(new FileReader("./TestData/appCommondata.json"));
		JSONObject map=(JSONObject)obj;
		
		String Browser=(String) map.get("browser");
		String URL=(String) map.get("url");
		String UserName=(String) map.get("username");
		String PassWord=(String) map.get("password");
		
		//Read data from excel File
		FileInputStream fis=new FileInputStream("./TestData/TestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("org");
		Row row = sh.getRow(1);
		String org_name="google";//row.getCell(2).toString();
		
		WebDriver driver=null;
		
		if(Browser.contains("chrome")) {
			driver=new ChromeDriver();
		}else if(Browser.contains("firefox")) {
			driver=new FirefoxDriver();
		}else if(Browser.contains("edge")) {
			driver=new EdgeDriver();
		}else {
			driver=new ChromeDriver();
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Login
		driver.get(URL);
		driver.findElement(By.name("user_name")).sendKeys(UserName);
		driver.findElement(By.name("user_password")).sendKeys(PassWord);
		driver.findElement(By.id("submitButton")).click();
		
		//Navigate to Organization module
		driver.findElement(By.xpath("(//a[text()='Organizations'])[1]")).click();
		
		//Click on Create Organization button
		driver.findElement(By.xpath("//a/img[@title='Create Organization...']")).click();
		
		//Enter the details and create new Organization
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(org_name);
		//driver.findElement(By.className("detailedViewTextBox")).sendKeys("https://www.instagram.com/");
		driver.findElement(By.xpath("//input[@type='button']")).click();
		
		//Verify Organization name in header of the message
		String header=driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(header.contains(org_name)) {
			System.out.println("Test Case Pass");
		}else
		{
			System.out.println("Test Case Fail");
		}
		//Logout
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
		driver.findElement(By.linkText("Sign Out")).click();
		
		driver.quit();

	}

}
