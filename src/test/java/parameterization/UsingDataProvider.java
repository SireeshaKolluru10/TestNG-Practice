package parameterization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class UsingDataProvider {
	WebDriver driver;
	@BeforeMethod
	void setUp() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	@Test(dataProvider="dp")
	void login(String user,String pwd) throws InterruptedException {
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(user);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		//Thread.sleep(1000);
		 boolean status=driver.findElement(By.xpath("//h6[text()='Dashboard']")).isEnabled();
		 Assert.assertEquals(status, true);
	}

	/*
	 * void testDashboard() throws InterruptedException { boolean
	 * status=driver.findElement(By.xpath("//h6[text()='Dashboard']")).isEnabled();
	 * Assert.assertEquals(status, true);
	 */
	
	
	@AfterMethod
	void tearDown() {
		driver.quit();
	}
	@DataProvider(name="dp")
	Object[][] dataProvider() {
		Object data[][]= {
				{"123","123"},
				{"admin","admin"},
				{"xyz","abc"},
				{"admin","admin123"},
				{"hello","hi"}};
		return data;
		
	}
}
