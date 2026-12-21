package online.opencart_automation.stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import online.opencart_automation.managers.DataGeneratorManager;
import online.opencart_automation.managers.DriverManager;
import online.opencart_automation.pageobjects.LoginPopupPage;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class LoginPopupPageSteps {

    WebDriver driver = DriverManager.getInstance().getDriver();
    LoginPopupPage loginPopupPage = new LoginPopupPage(driver);

    

    @And("the following set of credentials is entered in the login form:")
    public void theFollowingSetOfCredentialsIsEnteredInTheLoginForm(List<String> collectedList) {
        String username= collectedList.get(0);
        String password = collectedList.get(1);
        DataGeneratorManager.usernameForLogin=username;
        loginPopupPage.fillInLoginFields(username,password);
    }


    

    }


