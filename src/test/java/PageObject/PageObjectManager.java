package PageObject;

import com.beust.ah.A;
import org.openqa.selenium.WebDriver;

public class PageObjectManager {
    public WebDriver driver;
    public DashboardObjects dashboardObjects;
    public AccordionObject accordionObject;
    public ActionObjects actionObjects;
    public BrowserObjects browserObjects;
    public PageObjectManager(WebDriver driver)
    {
        this.driver=driver;
    }
    public DashboardObjects getDashboardObjects()
    {
        dashboardObjects=new DashboardObjects(driver);
        return dashboardObjects;
    }
    public AccordionObject getAccordionObject()
    {
        accordionObject = new AccordionObject(driver);
        return accordionObject;
    }
    public ActionObjects getActionObject()
    {
       actionObjects=new ActionObjects(driver);
        return actionObjects;
    }
    public BrowserObjects getBrowserObjects()
    {
        browserObjects=new BrowserObjects(driver);
        return browserObjects;
    }


}
