package Demo;

import java.awt.im.InputContext;
import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class css_selector {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\HSPL\\Downloads\\selenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		WebElement NameField, PassField, Loginbtn;
		
		driver.manage().window().maximize();
		
		NameField=driver.findElement(By.cssSelector("input[id='email']"));
		NameField.sendKeys("testingsiya0@gmail.com");
		
		PassField=driver.findElement(By.cssSelector("input[placeholder='Password']"));
		PassField.sendKeys("asdf@123");
		
		Loginbtn=driver.findElement(By.cssSelector("button[name='login']"));
		Loginbtn.click();

	}

}
