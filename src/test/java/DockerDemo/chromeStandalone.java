package DockerDemo;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class chromeStandalone {
	
	@BeforeTest
	public void startDockerScale() throws IOException, InterruptedException
	{
		String filepath=System.getProperty("user.dir")+"\\output.txt";
		File file= new File(filepath);
		if(file.delete())
		{
			System.out.println("File Deleted Successfully");
		}
		startDocker sd= new startDocker();
		sd.startDocker();
	}
	
	@Test
	public void chromeTest() throws MalformedURLException 
	{
		URL gridUrl = new URL("http://localhost:4444");
	    ChromeOptions chrome = new ChromeOptions();
	    RemoteWebDriver chromeDriver = new RemoteWebDriver(gridUrl, chrome);
	    chromeDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    chromeDriver.get("https://www.facebook.com/");
	    System.out.println("Chrome title: " + chromeDriver.getTitle());
	    chromeDriver.quit();
	}
	
	@AfterTest
	public void stopDockerDeleteFile() throws IOException, InterruptedException
	{
		stopDocker sdf=new stopDocker();
		sdf.stopFile();
	}
	
	/*
	 * @AfterClass public static void closeBatchFile() throws IOException,
	 * InterruptedException { ProcessBuilder pb = new ProcessBuilder("cmd.exe",
	 * "/c", "taskkill /F /IM cmd.exe /T"); Process p = pb.inheritIO().start(); int
	 * code = p.waitFor(); System.out.println("taskkill exit code: " + code); }
	 */

}
