package DockerDemo;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataDriven {
	
	
	@DataProvider(name="mockdata")
	public Object[][] dataset() throws IOException
	{
	String filePath= System.getProperty("user.dir")+"/DataSet.xlsx";
	File file = new File(filePath);
	FileInputStream fis = new FileInputStream(file);
	XSSFWorkbook wb= new XSSFWorkbook(fis);
	XSSFSheet sheet=wb.getSheetAt(0);
	int rowcount=sheet.getPhysicalNumberOfRows()-1;
	XSSFRow row=sheet.getRow(0);
	int colcount=row.getLastCellNum();
	Object[][] data= new Object[rowcount][colcount];
	for(int i=0;i<rowcount;i++)
	{
		row=sheet.getRow(i+1);
		for(int j=0;j<colcount;j++)
		{
			XSSFCell cell=row.getCell(j);
			DataFormatter df= new DataFormatter();
			data[i][j]=df.formatCellValue(cell);
		}
	}
	
	return data;
	}
	
	@Test(dataProvider="mockdata")
	public void demo(String uid, String pwd)
	{
		System.out.println(uid+" "+pwd);
	}

}
