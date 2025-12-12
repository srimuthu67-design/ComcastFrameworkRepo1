package practice.Contact_test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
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

public class CreateContactWithSupportDate {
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
		Sheet sh = wb.getSheet("contact");
		Row row = sh.getRow(4);
		String last_Name=row.getCell(2).toString()+randomint;
		wb.close();
		
		//To get the date
		Date dateobj=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("YYYY-MM-dd");
		String acdate=sim.format(dateobj);
		
		Calendar cal=sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH,30);
		String dateRequires=sim.format(cal.getTime());
		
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
		
		//Navigate to Contact module
		driver.findElement(By.xpath("//a[text()='Contacts']")).click();
		
		//Click on Create Contact button
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		
		//Enter the details and create new Organization
		driver.findElement(By.name("lastname")).sendKeys(last_Name);
		
		driver.findElement(By.name("support_start_date")).clear();
		driver.findElement(By.name("support_start_date")).sendKeys(acdate);
		
		driver.findElement(By.name("support_end_date")).clear();
		driver.findElement(By.name("support_end_date")).sendKeys(dateRequires);
		
		driver.findElement(By.xpath("//input[contains(@title, 'Save')]")).click();
		
		//Verify Start date and end date
		String acLastName=driver.findElement(By.id("dtlview_Last Name")).getText();
		String startdate=driver.findElement(By.xpath("//span[@id='dtlview_Support Start Date']")).getText();
		String enddate=driver.findElement(By.xpath("//span[@id='dtlview_Support End Date']")).getText();
		if(acLastName.equals(last_Name)) {
			System.out.println(last_Name+"==>Test Case Pass");
		}else
		{
			System.out.println(last_Name+"==>Test Case Fail");
		}
		
		if(startdate.equals(acdate)&& enddate.equals(dateRequires)) {
			System.out.println("Test Case Pass");
		}else
			System.out.println("Test Case Fail");
		//Logout
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
		driver.findElement(By.linkText("Sign Out")).click();
		
		driver.quit();
	}

}
