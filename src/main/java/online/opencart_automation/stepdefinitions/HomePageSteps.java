package online.opencart_automation.stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import online.opencart_automation.managers.DriverManager;
import online.opencart_automation.pageobjects.HomePage;
import org.openqa.selenium.WebDriver;

public class HomePageSteps {

    WebDriver driver= DriverManager.getInstance().getDriver(); ////singleton obtinem instanta adresa de memorie unde se pastreaza driver singleton
    HomePage homePage = new HomePage(driver);
    @Given("the HomePage is accessed")
    public void theHomePageIsAccessed() {   //cu ajut acest metodei se cereeaza instanta clase Dr man, se initializaea driver, care formeaza elementele Home page, dupa asta, se aplica driver.get
        driver.get("https://www.demoblaze.com/");////o sa fie creeaza instanta clase Dr Man, sa fie intilizat drivetr, => construim elemnte Home pAge  instanta de

    }

    @And("user navigates to Signup popup")
    public void userNavigatesToSignupPopup() {
        homePage.navigateToSignUpPopup();

    }

    @And("user navigates to Log In popup")
    public void userNavigatesToLogInPopup() {
        homePage.navigateToLogInPopup();

    }
}
