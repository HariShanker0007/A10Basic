package popup;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		driver.get("https://demowebshop.tricentis.com/");
//		driver.findElement(By.xpath("//input[@value='Search']")).click();
		
//		driver.findElement(By.id("pollanswers-2")).click();
//		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://demoapps.qspiders.com/ui/alert/prompt?sublist=1");
	//	ale.accept();
//		driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();
//		driver.findElement(By.id("deleteButton")).click();
//		ale.dismiss();
		driver.findElement(By.linkText("Prompt")).click();
		driver.findElement(By.xpath("(//input[@type='checkbox'])[3]")).click();
		driver.findElement(By.id("deleteButton")).click();
		Alert ale = driver.switchTo().alert();
		ale.sendKeys("Gokul");
		System.out.println(ale.getText());
		
	}
}
