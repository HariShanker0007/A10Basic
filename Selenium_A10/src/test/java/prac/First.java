package prac;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class First {
	public static void main(String[] args) throws IOException, Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));	
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		Thread.sleep(2000);
		Alert ale = driver.switchTo().alert();
		ale.accept();
 
//		WebElement icon = driver.findElement(By.name("email"));
//		Thread.sleep(2000);
//		File temp1 = icon.getScreenshotAs(OutputType.FILE);
//		File per1= new File("./ScreenShot/InstaIcon1.png");
//		FileHandler.copy(temp1, per1);
		
		//Step1
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		//step2
		 File temp = ts.getScreenshotAs(OutputType.FILE);
		 
		 //step3
		 File per= new File("./ScreenShot/InstaHomePage2.png");
		 
		 //step 4
		 FileHandler.copy(temp, per);
		 
		 
		
	}
}
