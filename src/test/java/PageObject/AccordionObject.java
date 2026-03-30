package PageObject;

import StepDefination.AccordionDef;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class AccordionObject {
    public WebDriver driver;
    public AccordionObject(WebDriver driver)
    {
        this.driver=driver;
    }

    By Accordion_Button=By.xpath("//a[text()='Accordion']");
    By PageName = By.xpath("(//h2)[1]");
    By Platform_button = By.xpath("//div[@class='accordion']//div[1]");
    By Platform_Content = By.xpath("//div[@class='accordion']//div[2]");
    By Language_support = By.xpath("//div[@class='accordion']//div[3]");
    By Language_support_content =By.xpath("//div[@class='accordion']//div[4]");
    By Selenium_grid = By.xpath("//div[@class='accordion']//div[5]");
    By Selenium_grid_content =By.xpath("//div[@class='accordion']//div[6]");

    public void setAccordion_Button()
    {
        driver.findElement(Accordion_Button).click();
    }
    public void setPageName()
    {
        String Page_name = driver.findElement(PageName).getText();
        Assert.assertEquals(Page_name,"Accordion Test");
    }
    public void setPlatform_button()
    {
        driver.findElement(Platform_button).click();
    }
    public void setPlatform_Content()
    {
        WebElement element = driver.findElement(Platform_Content);
        boolean Verify_PlatformContent = element.isDisplayed();
        Assert.assertTrue(Verify_PlatformContent,"Platform_content is Visible");
        driver.findElement(Platform_button).click();
    }
    public void setLanguage_supports()
    {
        driver.findElement(Language_support).click();
    }
    public void setLanguage_support_content()
    {
        WebElement element = driver.findElement(Language_support_content);
        boolean Verify_Language_Support = element.isDisplayed();
        Assert.assertTrue(Verify_Language_Support,"Platform_content is Visible");
        driver.findElement(Language_support).click();
    }
    public void setSelenium_grid()
    {
        driver.findElement(Selenium_grid).click();
    }
    public void setSelenium_grid_content()
    {
        WebElement element = driver.findElement(Selenium_grid_content);
        boolean Verify_SeleniumGrid = element.isDisplayed();
        Assert.assertTrue(Verify_SeleniumGrid,"Platform_content is Visible");
        driver.findElement(Selenium_grid).click();
    }

}
