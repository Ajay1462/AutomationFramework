package Utilities;

import org.openqa.selenium.WebDriver;

public class AlertSwitch {
    public static void acceptAlert(WebDriver driver)
    {
        String alertText = driver.switchTo().alert().getText();
        System.out.println("Alert Text: " + alertText);
        driver.switchTo().alert().accept();
    }
}
