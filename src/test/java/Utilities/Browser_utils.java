package Utilities;
import io.cucumber.java.ht.Le;
import org.openqa.selenium.WebDriver;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Browser_utils {
    public static void switchingnewBrowser(WebDriver driver)
    {
        Set<String> window_handles = driver.getWindowHandles();
        List<String>tabs = new ArrayList<>(window_handles);
        driver.switchTo().window(tabs.get(1));
        System.out.println("Current URL" + driver.getCurrentUrl());
    }
    public static void switchParentBrowser(WebDriver driver)
    {
        Set<String>window_handles = driver.getWindowHandles();
        List<String>tabs = new ArrayList<>(window_handles);
        driver.switchTo().window(tabs.get(0));
        System.out.println("Parent URL "+driver.getCurrentUrl());
    }
    public static void CloseCurrentURL(WebDriver driver)
    {
        driver.close();
    }
}
