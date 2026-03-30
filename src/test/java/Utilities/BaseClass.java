package Utilities;

import org.checkerframework.checker.units.qual.C;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseClass {
    public WebDriver driver;
    public WebDriver Driver_initiate() throws IOException {
        FileInputStream fileInputStream = new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/Global.properties");
        Properties properties = new Properties();
        properties.load(fileInputStream);
        String url = properties.getProperty("URL");
        String browser = properties.getProperty("Browser");
        if(driver==null)
        {
            if(browser!=null && browser.equalsIgnoreCase("chrome"))
            {
                driver=new ChromeDriver();
                driver.manage().window().maximize();
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
            }
            else if (browser!=null && browser.equalsIgnoreCase("edge"))
            {
                throw new RuntimeException("Not Yet implemented");
            }
            if(url!=null && !url.isEmpty())
            {
                driver.get(url);
            }
            else
            {
                throw new RuntimeException("URL not Found");
            }
        }
        return  driver;
    }
}
