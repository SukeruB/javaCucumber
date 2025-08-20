package stepdefinitions;
import org.testng.Assert;
import io.cucumber.java.en.*;
import pages.LoginPage;
import utils.DriverFactory;
public class LoginSteps {

    LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

    @Given("I open the login page")
    public void openLoginPage(){
        loginPage.open();
    }

    @When("I enter valid credentials")
    public void enterValidCredentials(){
        loginPage.login("standard_user","secret_sauce");
    }

    @Then("I should see the dashboard")
    public void validateDashboard(){
        Assert.assertTrue(loginPage.isDashboardDisplayed());
    }
}
