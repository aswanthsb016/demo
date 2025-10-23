package find_element;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://www.facebook.com/");
WebElement username=driver.findElement(By.name("email"));
username.sendKeys("aswanth016@gmail.com");
WebElement password=driver.findElement(By.name("pass"));
password.sendKeys("aswanth123");
WebElement Login=driver.findElement(By.name("login"));
Login.click();
	}

}
