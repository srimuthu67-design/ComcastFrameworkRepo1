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
import org.openqa.selenium.support.ui.Select;

public class CreateOrganizationWithIndustry {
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
		Row row = sh.getRow(4);
		String org_name=row.getCell(2).toString()+randomint;
		String industry=row.getCell(3).toString();
		String type=row.getCell(4).toString();
		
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
		
		 
		//Select value from dropdown
		Select sel=new Select(driver.findElement(By.name("industry")));
		sel.selectByValue(industry);
		
		Select sel1=new Select(driver.findElement(By.name("accounttype")));
		sel1.selectByValue(type);
		
		driver.findElement(By.xpath("//input[@type='button']")).click();
		
		//Verify Organization name in header of the message
		String header=driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(header.contains(org_name)) {
			System.out.println("Test Case Pass");
		}else
		{
			System.out.println("Test Case Fail");
		}
		
		//Verify Organization Name info Expected result
		String acOrgName=driver.findElement(By.id("dtlview_Organization Name")).getText();
		if(acOrgName.equals(org_name)) {
			System.out.println("Test Case Pass");
		}else
		{
			System.out.println("Test Case Fail");
		}
		//Verify the industry and type info
		
		String acindustry=driver.findElement(By.id("dtlview_Industry")).getText();
		String actype=driver.findElement(By.id("dtlview_Type")).getText();
		if(actype.equals(type)&&acindustry.equals(industry)) {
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
