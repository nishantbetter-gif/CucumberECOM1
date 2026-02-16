package StepsDefinitions;


import io.cucumber.java.en.*;

public class LoginSteps {

    @Given("user is on login page")
    public void user_is_on_login_page() {
        System.out.println("User is on Login Page");
    }

    @When("user enter username and password")
    public void user_enter_username_and_password() {
        System.out.println("User enters valid username and valid password");
    }

    @When("user enter invalid username and invalid password")
    public void user_enter_invalid_username_and_invalid_password() {
        System.out.println("User enters invalid username and invalid password");
    }

    @When("user enter valid username and invalid password")
    public void user_enter_valid_username_and_invalid_password() {
        System.out.println("User enters valid username and invalid password");
    }

    @When("user enter invalid username and valid password")
    public void user_enter_invalid_username_and_valid_password() {
        System.out.println("User enters invalid username and valid password");
    }

    @And("click on login button")
    public void click_on_login_button() {
        System.out.println("User clicks on Login button");
    }

    @Then("user is navigated to home page")
    public void user_is_navigated_to_home_page() {
        System.out.println("User successfully navigated to Home Page");
    }

    @Then("Warning Message")
    public void warning_message() {
        System.out.println("Warning message is displayed");
    }
    
    @And("user click on logout")
    public void user_click_on_logout() {
        System.out.println("User clicks on Logout");
    }

    @Then("user is Navigated back to Login Page")
    public void user_is_navigated_back_to_login_page_again() {
        System.out.println("user is Navigated back to Login Page");
    }
}
