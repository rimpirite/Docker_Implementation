package DockerDemo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.Calendar;

import org.testng.Assert;
import org.testng.annotations.Test;

public class startDocker {
	
	public void startDocker() throws IOException, InterruptedException
	{
		Runtime runtime=Runtime.getRuntime();
		runtime.exec("cmd /c start dockerUp.bat");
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
			if(currentLine.contains("Node has been added"))
			{
				System.out.println("text found ");
				flag=true;
				break;
			}
			currentLine=br.readLine();
			
		}
		br.close();
		}
		Assert.assertTrue(flag, "Required text not found"); 
	}

}
