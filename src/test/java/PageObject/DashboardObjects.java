package PageObject;
import com.beust.ah.A;
import org.apache.poi.ss.formula.functions.T;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

public class DashboardObjects {
    public WebDriver driver;
    public DashboardObjects (WebDriver driver)
    {
        this.driver=driver;
    }
    By Toggle  = By.xpath("//a[.='Toggle']");
    By MenuBar = By.xpath("//h2");
    By Page_Name = By.xpath("//h1");
    By Bottom_name = By.xpath("//a[.='Intro to Cucumber BDD, Selenium & Java (Free - 2.5hrs)!']");
    By Menutext=By.xpath("//h2");

    public void setDashboard()
    {
        String MenuName  = driver.findElement(MenuBar).getText();
        Assert.assertEquals(MenuName,"Menu");
    }
    public void setToggle()
    {
        driver.findElement(Toggle).click();
    }
    public void setMenuBar()
    {
        WebElement element = driver.findElement(MenuBar);
        boolean element_visible = element.isDisplayed();
        Assert.assertFalse(element_visible,"Menu is still visible");
    }
    public void setPage_Name()
    {
        String PageName= driver.findElement(Page_Name).getText();
        Assert.assertEquals(PageName,"Testing Arena");
    }
    public void setSrollPageDown()
    {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
    }
    public void setBottom_name()
    {
        String EndName= driver.findElement(Bottom_name).getText();
        Assert.assertEquals(EndName,"Intro to Cucumber BDD, Selenium & Java (Free - 2.5hrs)!");
    }
}
