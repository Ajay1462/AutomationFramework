package PageObject;

import Utilities.AlertSwitch;
import com.beust.ah.A;
import io.cucumber.java.en_old.Ac;
import io.cucumber.java.ht.Le;
import org.apache.poi.ss.formula.functions.T;
import org.checkerframework.checker.units.qual.C;
import org.checkerframework.checker.units.qual.K;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import javax.swing.plaf.ActionMapUIResource;

public class ActionObjects {
    public WebDriver driver;
    public ActionObjects(WebDriver driver)
    {
        this.driver=driver;
    }
    By ActionButton=By.xpath("//a[text()='Actions']");
    By ActionPageName = By.xpath("(//h2)[1]");
    By Drag_element = By.xpath("//p[text()='Drag me!']");
    By Right_Space = By.xpath("(//div[@class='droptarget'])[2]");
    By Left_Space=By.xpath("(//div[@class='droptarget'])[1]");
    By messageText = By.xpath("//p[@id='demo']");
    By ClickHold_Button = By.xpath("//p[.='Click and Hold!']");
    By Msg_text=By.xpath("//div[@id='holdDown']");
    By Double_clickButton = By.xpath("(//div[@id=\"doubleClickArea\"])[1]");
    By Double_clickText = By.xpath("//p[text()='Well Done!']");
    By Shift_click=By.xpath("(//div[@id='doubleClickArea'])[2]");



    public void setActionButton()
    {
        driver.findElement(ActionButton).click();
    }
    public void setActionPageName()
    {
        String Page_name = driver.findElement(ActionPageName).getText();
        Assert.assertEquals(Page_name,"Actions");
    }
    public void setDrag_element() throws InterruptedException {
        Actions actions = new Actions(driver);
        WebElement DragElement= driver.findElement(Drag_element);
        WebElement RightSpace = driver.findElement(Right_Space);
        System.out.println(driver.findElement(messageText).getText());
        actions.dragAndDrop(DragElement,RightSpace).perform();
        Thread.sleep(500);
        System.out.println(driver.findElement(Right_Space).getText());
    }
    public void setRight_Space()
    {
        String VerifY_Leftspace= driver.findElement(Right_Space).getText();
        Assert.assertEquals(VerifY_Leftspace,"Drag me!");
    }
    public void setLeft_Space() throws InterruptedException {
        Actions actions=new Actions(driver);
        WebElement DragElement1 = driver.findElement(Drag_element);
        WebElement LeftSpace = driver.findElement(Left_Space);
        actions.dragAndDrop(DragElement1,LeftSpace).perform();
        Thread.sleep(500);
        System.out.println(driver.findElement(Left_Space).getText());
    }
    public void setVerifyLeft_Space()
    {
        String VerifyLeftspace = driver.findElement(Left_Space).getText();
        Assert.assertEquals(VerifyLeftspace,"Drag me!");
    }
    public void setClickHold_Button()
    {
        Actions actions = new Actions(driver);
        WebElement ClickHold = driver.findElement(ClickHold_Button);
        actions.clickAndHold(ClickHold).perform();

    }
    public void setMessageText()
    {
        String Message_Text = driver.findElement(Msg_text).getText();
        System.out.println(Message_Text);
    }
    public void setReleased_button()
    {
        Actions actions = new Actions(driver);
        actions.release().perform();
    }
    public void setReleasedText()
    {
        String Released_Text = driver.findElement(Msg_text).getText();
        System.out.println(Released_Text);
    }
    public void DoubleClick()
    {
        WebElement doubleclick = driver.findElement(Double_clickButton);
        Actions actions = new Actions(driver);
        actions.doubleClick(doubleclick).perform();
    }
    public void DoubleClickText()
    {
        String VerifyDoubleText=driver.findElement(Double_clickText).getText();
        Assert.assertEquals(VerifyDoubleText,"Well Done!");
    }
    public void setShift_click()
    {
        WebElement shift_click=driver.findElement(Shift_click);
        Actions actions=new Actions(driver);
        actions.keyDown(Keys.SHIFT)
                .click(shift_click)
                .keyUp(Keys.SHIFT)
                .perform();
    }
    public void set_AlertSwitch()
    {
        AlertSwitch.acceptAlert(driver);
    }
}
