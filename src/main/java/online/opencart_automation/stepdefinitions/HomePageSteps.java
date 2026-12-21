package online.opencart_automation.stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import online.opencart_automation.managers.DriverManager;
import online.opencart_automation.pageobjects.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class HomePageSteps {

    WebDriver driver= DriverManager.getInstance().getDriver(); ////singleton obtinem instanta adresa de memorie unde se pastreaza driver singleton
    HomePage homePage = new HomePage(driver);
    @Given("the HomePage is accessed")
    public void theHomePageIsAccessed() {   //cu ajut acest metodei se cereeaza instanta clase Dr man, se initializaea driver, care formeaza elementele Home page, dupa asta, se aplica driver.get
        driver.get("https://www.demoblaze.com/");////o sa fie creeaza instanta clase Dr Man, sa fie intilizat drivetr, => construim elemnte Home pAge  instanta de

    }

    @When("{string} from HomePage is clicked")
    public void product_nameFromHomePageIsClicked(String productName) {
            homePage.clickProduct(productName);
    }



    /*@And("user navigates to Log In popup")
    public void userNavigatesToLogInPopup() {
        homePage.navigateToLogInPopup();

    }*///no need cause reflection
}
