package practice.Contact_test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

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

public class CreateContactWithOrg {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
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
		Row row = sh.getRow(7);
		String last_Name=row.getCell(3).toString()+randomint;
		String org_name=row.getCell(2).toString()+randomint;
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
		
		//Pre Condition
		//Navigate to Organization module
				driver.findElement(By.xpath("(//a[text()='Organizations'])[1]")).click();
				
				//Click on Create Organization button
				driver.findElement(By.xpath("//a/img[@title='Create Organization...']")).click();
				
				//Enter the details and create new Organization
				driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(org_name);
				driver.findElement(By.xpath("//input[@type='button']")).click();
				String header=driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
				if(header.contains(org_name)) {
					System.out.println("Test Case Pass");
				}else
				{
					System.out.println("Test Case Fail");
				}

		//Navigate to Contact module
		driver.findElement(By.xpath("//a[text()='Contacts']")).click();
		
		//Click on Create Contact button
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		
		//Enter the details and create new Organization
		String window=driver.getWindowHandle();
		driver.findElement(By.name("lastname")).sendKeys(last_Name);
		
		driver.findElement(By.xpath("(//img[@title='Select'])[1]")).click();
		
		Set<String> windows = driver.getWindowHandles();
		for(String curwin:windows) {
			driver.switchTo().window(curwin);
			String url=driver.getCurrentUrl();
			if(url.contains("Accounts&action")) {
				driver.findElement(By.name("search_text")).sendKeys(org_name);
				driver.findElement(By.name("search")).click();
				driver.findElement(By.xpath("//a[text()='"+org_name+"']")).click();
			}
		}
		driver.switchTo().window(window);
		driver.findElement(By.xpath("//input[contains(@title, 'Save')]")).click();
		
		//Verify contact last name
		String acLastName=driver.findElement(By.id("dtlview_Last Name")).getText();
		String acorgname=driver.findElement(By.id("mouseArea_Organization Name")).getText();
		System.out.println(acLastName);
		System.out.println(acorgname);
		if(acLastName.equals(last_Name) && acorgname.trim().equals(org_name)) {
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
