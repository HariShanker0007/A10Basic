package dropDown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Yt {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.youtube.com/");
		driver.findElement(By.name("search_query")).sendKeys("monika", Keys.ENTER);
		driver.findElement(By.xpath(
				"/html/body/ytd-app/div[1]/ytd-page-manager/ytd-search/div[1]/ytd-two-column-search-results-renderer/div/ytd-section-list-renderer/div[2]/ytd-item-section-renderer/div[3]/ytd-video-renderer[1]/div[1]/div/div[1]/div/h3/a/yt-formatted-string"))
				.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		try {
			WebElement skipBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("skip-button:2")));
			skipBtn.click();
			System.out.println("Ad skipped");
		} catch (Exception e) {
			System.out.println("No Skip Button");
		}
		try {
			WebElement noThanks = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//button//span[text()='No thanks']")));
			noThanks.click();
			System.out.println("Popup closed");
		} catch (Exception e) {
			System.out.println("No popup appeared");
		}

		driver.findElement(By.xpath("//button[@data-title-no-tooltip='Full screen']")).click();
		Thread.sleep(5000);
		Actions act = new Actions(driver);
		act.moveByOffset(10, 20).perform();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@data-title-no-tooltip='Pause']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@data-title-no-tooltip='Exit full screen']")).click();
		Thread.sleep(2000);
		
		driver.navigate().back();
		Thread.sleep(2000);
		driver.quit();
	}
}
