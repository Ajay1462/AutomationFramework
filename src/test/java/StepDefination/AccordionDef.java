package StepDefination;

import PageObject.AccordionObject;
import Utilities.TextContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AccordionDef {
    public TextContext textContext;
    public AccordionObject accordionObject;
    public AccordionDef(TextContext textContext)
    {
        this.textContext=textContext;
        this.accordionObject=textContext.pageObjectManager.getAccordionObject();
    }
    @When("I click on Accordion Menu")
    public void i_click_on_accordian_menu() {
            accordionObject.setAccordion_Button();
    }
    @Then("Verify Accordion Page Name is displayed")
    public void verify_page_name_is_displayed() {
        accordionObject.setPageName();

    }
    @When("I click on platform portability")
    public void i_click_on_platform_portability() {
        accordionObject.setPlatform_button();
    }
    @Then("platform portability Description is displayed")
    public void platform_portability_description_is_displayed() {
        accordionObject.setPlatform_Content();
    }
    @When("I click on Language support")
    public void i_click_on_language_support() {
        accordionObject.setLanguage_supports();
    }
    @Then("Language support Description is displayed")
    public void language_support_description_is_displayed() {
        accordionObject.setLanguage_support_content();
    }
    @When("I click on Selenium grid")
    public void i_click_on_selenium_grid() {
        accordionObject.setSelenium_grid();
    }
    @Then("Selenium grid Description is displayed")
    public void selenium_grid_description_is_displayed() {
        accordionObject.setSelenium_grid_content();
    }

}
