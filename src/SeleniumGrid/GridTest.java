package SeleniumGrid;

import java.net.URL;
import java.net.MalformedURLException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class GridTest {
	@Test
	public void runOnGrid() throws Exception {

		WebDriver driver = new RemoteWebDriver(new URL("http://192.168.1.40:4444"), new ChromeOptions());

		driver.get("https://www.google.com");
		System.out.println(driver.getTitle());
		driver.quit();
	}

}

