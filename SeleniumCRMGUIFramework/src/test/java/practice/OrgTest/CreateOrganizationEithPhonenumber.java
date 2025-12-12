package practice.OrgTest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class CreateOrganizationEithPhonenumber {
	public static void main(String[] args) throws Throwable {
		FileInputStream f1=new FileInputStream("./TestData/commondata.properties");
		
		Properties p1=new Properties();
		p1.load(f1);
		
		String Browser=p1.getProperty("Browser");
		String URL=p1.getProperty("url");
		String UserName=p1.getProperty("username");
		String PassWord=p1.getProperty("password");
		
		Random random=new Random();
		int randomint=random.nextInt(1000);
		
		//Read data from excel File
		FileInputStream fis=new FileInputStream("./TestData/TestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("org");
		Row row = sh.getRow(7);
		String org_name=row.getCell(2).toString()+randomint;
		String phone=row.getCell(3).getStringCellValue();
		
		wb.close();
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
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Login to application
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
		driver.findElement(By.id("phone")).sendKeys(phone);	
		driver.findElement(By.xpath("//input[@type='button']")).click();
		
		//Verify Organization Name info and phone number Expected result
		String acOrgName=driver.findElement(By.id("dtlview_Organization Name")).getText();
		if(acOrgName.equals(org_name)) {
			System.out.println(org_name+"==>Test Case Pass");
		}else
		{
			System.out.println(org_name+"==>Test Case Fail");
		}
		String acphone=driver.findElement(By.id("dtlview_Phone")).getText();
		if(acphone.equals(phone)) {
			System.out.println(phone+"==>Test Case Pass");
		}
		else {
			System.out.println(phone+"==>Test Case Fail");
		}
		//Logout
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
		driver.findElement(By.linkText("Sign Out")).click();
		
		driver.quit();

	}

}
