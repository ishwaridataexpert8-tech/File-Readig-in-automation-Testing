package drag;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class FilesReading {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver web = null;
		
		FileInputStream fis = new FileInputStream("Login.properties");
		
		Properties pp = new Properties();
		pp.load(fis);
		
		String browsername = pp.getProperty("browser");
		
		if(browsername.equals("Edge"))
		{
			web = new EdgeDriver();
		}
		else if(browsername.equals("Chrome"))
		{
			web= new ChromeDriver();
		}
		
		String link = pp.getProperty("url");
		String email = pp.getProperty("username");
		String pass = pp.getProperty("pass");
		
		web.get(link);
		web.findElement(By.id("email")).sendKeys(email);
		web.findElement(By.id("password")).sendKeys(pass);
		
		web.findElement(By.xpath("//*[@id=\"form\"]/div[3]/div/button")).click();
        Thread.sleep(3000);
	
	}

}
