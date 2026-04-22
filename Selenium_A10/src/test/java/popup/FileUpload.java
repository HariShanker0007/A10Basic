package popup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(
				"https://www.naukri.com/registration/createAccount?othersrcp=19717&gclsrc=aw.ds&&utm_source=google&utm_medium=cpc&utm_campaign=Brand_Core_Exact&gad_source=1&gad_campaignid=23412039063&gbraid=0AAAAADLp3cE1PiIoWD6BHuOLuCYLO2TCs&gclid=CjwKCAiAkbbMBhB2EiwANbxtbaTlWnPjvrp6qmBpmkC39QjdUO_mHofhvEsVQb-u4U4icvfrReDUcxoC3TcQAvD_BwE");
		driver.findElement(By.id("resumeUpload"))
				.sendKeys("C:\\Users\\Admin\\Downloads\\Jakkula Hari Shanker(TYP3081) (1).pdf");
	}
}
