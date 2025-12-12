package practice_datadriventesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Working_with_datadriven {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		/*
		 * WebDriver driver=new FirefoxDriver(); driver.get("http://localhost:8888/");
		 * 
		 * driver.findElement(By.name("user_name")).sendKeys("admin");
		 * driver.findElement(By.name("user_password")).sendKeys("root");
		 * driver.findElement(By.id("submitButton")).click();
		 */
		
		FileInputStream f1=new FileInputStream("D:\\Selenium datas\\commondata.properties");
		
		Properties p1=new Properties();
		p1.load(f1);
		
		String Browser=p1.getProperty("Browser");
		String URL=p1.getProperty("url");
		String UserName=p1.getProperty("username");
		String PassWord=p1.getProperty("password");
		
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
		
		driver.get(URL);
		driver.findElement(By.name("user_name")).sendKeys(UserName);
		driver.findElement(By.name("user_password")).sendKeys(PassWord);
		driver.findElement(By.id("submitButton")).click();
		
		driver.findElement(By.xpath("(//a[text()='Organizations'])[1]")).click();
		driver.findElement(By.xpath("//a/img[@title='Create Organization...']")).click();
		
	}

}
