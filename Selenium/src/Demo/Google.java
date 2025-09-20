package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\HSPL\\Downloads\\selenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.google.com/");
		WebElement SearchBox= driver.findElement(By.name("q"));
		SearchBox.sendKeys("Pune");
		WebElement SearchBtn=driver.findElement(By.name("btnK"));
		SearchBtn.click();
	}

}
