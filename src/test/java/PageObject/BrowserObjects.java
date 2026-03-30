package PageObject;

import Utilities.Browser_utils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class BrowserObjects {
    public WebDriver driver;
    public BrowserObjects(WebDriver driver)
    {
        this.driver=driver;
    }
    By BrowserButton = By.xpath("//a[text()=\"Browser Tabs\"]");
    By Browser_text=By.xpath("(//h2)[1]");
    By Tab_button = By.xpath("//input");

    public void setBrowserButton()
    {
        driver.findElement(BrowserButton).click();
    }
    public void setBrowser_text()
    {
        String BrowserText = driver.findElement(Browser_text).getText();
        Assert.assertEquals(BrowserText,"Browser Tabs");
    }
    public void setTab_button()
    {
        driver.findElement(Tab_button).click();
    }
    public void setTabURL()
    {
        Browser_utils.switchingnewBrowser(driver);

    }
    public void Close_currentURL()
    {
        Browser_utils.CloseCurrentURL(driver);
    }
    public void setParentUrl()
    {

        String BrowserText = driver.findElement(Browser_text).getText();
        Assert.assertEquals(BrowserText,"Browser Tabs");
    }
}
