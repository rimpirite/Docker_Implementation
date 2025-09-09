package DockerDemo;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class firefoxStandalone {

	@Test
	public void firefoxTest() throws MalformedURLException {
		URL gridUrl = new URL("http://localhost:4444");
		FirefoxOptions options = new FirefoxOptions();
	    RemoteWebDriver driver = new RemoteWebDriver(gridUrl, options);
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.get("https://www.selenium.dev/");
	    System.out.println("Firefox title: " + driver.getTitle());
	    driver.quit();
	}

}
