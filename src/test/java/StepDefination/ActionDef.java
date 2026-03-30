package StepDefination;
import PageObject.ActionObjects;
import Utilities.TextContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ActionDef {
    public TextContext textContext;
    public ActionObjects actionObjects;
    public ActionDef(TextContext textContext)
    {
        this.textContext=textContext;
        this.actionObjects=textContext.pageObjectManager.getActionObject();
    }
    @When("I click on Action Menu")
    public void i_click_on_action_menu()
    {
        actionObjects.setActionButton();
    }
    @Then("Verify Action Page Name is displayed")
    public void verify_action_page_name_is_displayed()
    {
        actionObjects.setActionPageName();
    }
    @When("I drag element Left to right")
    public void i_drag_element_left_to_right() throws InterruptedException {
        actionObjects.setDrag_element();
    }
    @Then("Verify element is in right space")
    public void verify_element_is_in_right_space() {
        actionObjects.setRight_Space();
    }
    @When("I drag element Right to left")
    public void i_drag_element_right_to_left() throws InterruptedException {
        actionObjects.setLeft_Space();
    }
    @Then("Verify element is in left space")
    public void verify_element_is_in_left_space() {
        actionObjects.setVerifyLeft_Space();
    }
    @When("Click and Hold Button")
    public void click_and_hold_button() {
        actionObjects.setClickHold_Button();
    }
    @Then("I verify the Click and hold Text")
    public void i_verify_the_Click_and_hold_text() {
        actionObjects.setMessageText();
    }
    @When("I Released button")
    public void i_released_button() {
        actionObjects.setReleased_button();
    }
    @Then("I Verify the Released Text")
    public void i_verify_the_Released_text() {
        actionObjects.setReleasedText();
    }
    @When("I double click element")
    public void i_double_click_element() {
        actionObjects.DoubleClick();
    }
    @Then("Verify Double click message")
    public void verify_double_click_message() {
        actionObjects.DoubleClickText();
    }
    @When("I Hold Shift and Click element")
    public void i_hold_shift_and_click_element() {
       actionObjects.setShift_click();
    }
    @Then("Verify HoldShift Click Message")
    public void verify_hold_shift_click_message() {
        actionObjects.set_AlertSwitch();
    }

}
