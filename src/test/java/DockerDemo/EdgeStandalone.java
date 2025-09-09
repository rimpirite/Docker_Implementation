package DockerDemo;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class EdgeStandalone {
	
	@Test
	public void chromeTest() throws MalformedURLException 
	{
		URL gridUrl = new URL("http://localhost:4444");
		EdgeOptions egde = new EdgeOptions();
	    RemoteWebDriver driver = new RemoteWebDriver(gridUrl, egde);
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    driver.get("https://www.flipkart.com/");
	    System.out.println("Egde title: " + driver.getTitle());
	    driver.quit();
	}
	

}
