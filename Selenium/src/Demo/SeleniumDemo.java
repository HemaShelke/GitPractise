package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumDemo 
	{
		
	public static void main (String[] args) {
	
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\HSPL\\Downloads\\selenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		WebElement NameField, PassField, Loginbtn;
		NameField=driver.findElement((By.id("email")));
		NameField.sendKeys("testingsiya0@gmail.com");
		PassField=driver.findElement(By.name("pass"));
		PassField.sendKeys("asdf@123");
		Loginbtn=driver.findElement(By.name("login"));
		// Loginbtn.click();
	//	WebElement ForgotLink=driver.findElement(By.linkText("Forgotten password?"));
	//	ForgotLink.click();
		WebElement ForgotLinkk=driver.findElement(By.partialLinkText("Forgotten"));
		ForgotLinkk.click();
	}
}
