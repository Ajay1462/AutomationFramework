package StepDefination;
import PageObject.BrowserObjects;
import Utilities.TextContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BrowserTabDef {
    public TextContext textContext;
    public BrowserObjects browserObjects;
    public BrowserTabDef(TextContext textContext)
    {
        this.textContext=textContext;
        this.browserObjects=textContext.pageObjectManager.getBrowserObjects();
    }
    @When("I click on the Browser Tab")
    public void i_click_on_the_browser_tab() {
        browserObjects.setBrowserButton();
    }
    @Then("Browser Tab text should be displayed")
    public void the_browser_tab_text_should_be_displayed() {
        browserObjects.setBrowser_text();
    }
    @When("I click on the Browser Tab button")
    public void i_click_on_the_browser_tab_button() {
        browserObjects.setTab_button();
    }
    @Then("a new browser tab should open")
    public void a_new_browser_tab_should_open() {
        browserObjects.setTabURL();
    }
    @When("I close the new tab")
    public void i_close_the_new_tab() {
        browserObjects.Close_currentURL();
    }
    @Then("the Browser page should be displayed again")
    public void the_browser_page_should_be_displayed_again() {
        browserObjects.setParentUrl();
    }

}
