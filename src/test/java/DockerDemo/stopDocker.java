package DockerDemo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.Calendar;

import org.testng.Assert;
import org.testng.annotations.Test;

public class stopDocker {
	
	public void stopFile() throws IOException, InterruptedException
	{
		Runtime runtime=Runtime.getRuntime();
		runtime.exec("cmd /c start stopDocker.bat");
		boolean flag=false;
		Calendar cal=Calendar.getInstance();
		cal.add(Calendar.SECOND, 45);
		long stopnow=cal.getTimeInMillis();
		Thread.sleep(3000);
		String filepath=System.getProperty("user.dir")+"\\output.txt";
		System.out.println(filepath);
		while(System.currentTimeMillis()<stopnow) {
			if(flag) 
			{
				break;
			}
		FileReader file = new FileReader(filepath);
		BufferedReader br= new BufferedReader(file);
		String currentLine=br.readLine();
		while(currentLine!=null && !flag)
		{
			if(currentLine.contains("Shutdown complete"))
			{
				System.out.println("text found ");
				flag=true;
				break;
			}
			currentLine=br.readLine();
			Thread.sleep(3000);
		}
		br.close();
		}
		Assert.assertTrue(flag);
	}
	
	

}
