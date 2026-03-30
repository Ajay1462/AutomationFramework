package StepDefination;

import PageObject.DashboardObjects;
import PageObject.PageObjectManager;
import Utilities.TextContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DashBoardDef {
    public PageObjectManager pageObjectManager;
    public TextContext textContext;
    public DashboardObjects dashboardObjects;
    public DashBoardDef(TextContext textContext)
    {
        this.textContext=textContext;
        this.dashboardObjects=textContext.pageObjectManager.getDashboardObjects();
    }
    @Given("User is on the Dashboard page")
    public void User_is_on_the_dashboard_page() {
        dashboardObjects.setDashboard();
    }
    @When("I click on Collapsed Icon")
    public void i_click_on_collapsed_icon() {
        dashboardObjects.setToggle();
    }
    @Then("Left side menu should not be visible")
    public void left_side_menu_should_not_be_visible() {
        dashboardObjects.setMenuBar();
    }
    @Then("Testing Arena main heading should be visible")
    public void testing_arena_main_heading_should_be_visible() {
        dashboardObjects.setPage_Name();
    }
    @When("User scrolls to the bottom of the page")
    public void user_scrolls_to_the_bottom_of_the_page() {
        dashboardObjects.setSrollPageDown();
    }
    @Then("Bottom of the page should be reached")
    public void bottom_of_the_page_should_be_reached() {
        dashboardObjects.setBottom_name();
    }
}
