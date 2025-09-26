package groups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class UsingGroups2 {
	WebDriver driver;
	@Test(priority=1,groups= {"sanity"})
	void openApp() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	@Test(priority=2,dependsOnMethods= {"openApp"},groups= {"smoke"})
	void login() {
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	@Test(priority=3,dependsOnMethods= {"login"},groups= {"smoke"})
		void testTitle() {	
		String title=driver.getTitle();
		System.out.println(title);
		driver.navigate().back();
	}
	@Test(priority=4,dependsOnMethods= {"login"},groups= {"sanity"})
	void closeApp() {
		driver.quit();
	}
}
