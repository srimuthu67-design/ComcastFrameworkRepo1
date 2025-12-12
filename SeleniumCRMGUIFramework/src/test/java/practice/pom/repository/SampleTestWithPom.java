package practice.pom.repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;
import org.openqa.selenium.support.FindAll;


public class SampleTestWithPom {

	@FindBy(name="user_name")
	WebElement user;
	
	@FindBy(name="user_password")
	WebElement password;
	
	@FindAll({@FindBy(id="submitBu"),@FindBy(xpath="//input[@type='submit']")})
	private WebElement submit;
	
	@Test
	public void sampleTest() {
		WebDriver driver=new ChromeDriver();
		driver.get("http://localhost:8888");
		
		SampleTestWithPom s= PageFactory.initElements(driver, SampleTestWithPom.class);
		
		s.user.sendKeys("admin");
		s.password.sendKeys("root");
		
		driver.navigate().refresh();
		
		s.user.sendKeys("admin");
		s.password.sendKeys("root");
		
		s.submit.click(); 
		
		}
	
}
