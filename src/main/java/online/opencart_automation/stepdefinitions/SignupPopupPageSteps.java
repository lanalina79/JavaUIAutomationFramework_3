package online.opencart_automation.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import online.opencart_automation.managers.ConfigReaderManager;
import online.opencart_automation.managers.DataGeneratorManager;
import online.opencart_automation.managers.DriverManager;
import online.opencart_automation.pageobjects.HomePage;
import online.opencart_automation.pageobjects.SignUpPopUp;
import org.junit.Assert;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;
import java.util.Random;


public class SignupPopupPageSteps {
    WebDriver driver = DriverManager.getInstance().getDriver();
    SignUpPopUp signUpPopUp = new SignUpPopUp(driver);
    HomePage homePage = new HomePage(driver);
    private static final String RANDOM = "RANDOM";

    private String usernameValue;
    private String passwordValue;
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    @And("Signup form populated with valid data")
    public void signup_form_populated_with_valid_data() {
        usernameValue = DataGeneratorManager.getRandomUsername();
        passwordValue = DataGeneratorManager.getRandomPass(Integer.parseInt(ConfigReaderManager.getProperty("passwordMin")),Integer.parseInt(ConfigReaderManager.getProperty("passwordMax"))); //parse the output of a String method getProperty to Integer

        signUpPopUp.fillInSignUpFields(usernameValue, passwordValue);
        System.out.println("username is " + usernameValue);
        System.out.println("password is " + passwordValue);
    }


    @When("\"Sign Up\" button is clicked")
    public void sign_Up_button_is_clicked() {
        signUpPopUp.clickOnSignUpButton();
    }

    @Then("{string} keyword is visible to user")
    public void successfulKeywordIsVisibleToUser(String keyword) {

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        boolean isKeywordDisplayed = alert.getText().contains(keyword);
        Assertions.assertTrue(isKeywordDisplayed,"Keyword is not displayed" );
        alert.accept();
        System.out.println("The action is successful");
    }

    @And("user has already registration")
    public void userHasAlreadyRegistration() {

        usernameValue = DataGeneratorManager.getRandomUsername();
        passwordValue = DataGeneratorManager.getRandomPass(10, 20);
        signUpPopUp.firstRegistration(usernameValue, passwordValue);


        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("First registration response: " + alert.getText());
        alert.accept();

        wait.until(driver -> {

            try {
                driver.switchTo().alert();
                return false;
            } catch (NoAlertPresentException e) {
                return true;
            }
        });


    }

    @When("user enters same credentials")
    public void userEntersSameCredentials() {
        signUpPopUp.clearSignUpFields();
        signUpPopUp.fillInSignUpFields(usernameValue, passwordValue);
    }

   /* @Then("{string} is visible to user")
    public void isVisibleToUser1(String expectedAlertText) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String actualAlertText= alert.getText();
        Assert.assertEquals("The user already exists message is visible", expectedAlertText, actualAlertText );
        alert.accept();
    }*/

    @Then("{string} is visible to user")
    public void isVisibleToUser(String expectedAlertText) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        Boolean expectedText = alert.getText().contains(expectedAlertText);
        Assert.assertTrue("Expected message was not displayed: " + expectedAlertText, expectedText);
        alert.accept();
    }

    @And("Signup form populated with valid data:")
    public void signupFormPopulatedWithValidData(Map<String, String> signUpData) {
        String usernameValueSignUp = signUpData.get("username");
        if (usernameValueSignUp != null && usernameValueSignUp.toUpperCase().equals(RANDOM))
        {usernameValueSignUp = DataGeneratorManager.getRandomUsername();}
        System.out.println("username is " + usernameValueSignUp);

            String passwordValueSignUp = signUpData.get("password");
        if (passwordValueSignUp !=null && passwordValueSignUp.toUpperCase().equals(RANDOM))
        {passwordValueSignUp = DataGeneratorManager.getRandomPass(10,20);}
        System.out.println("password is " + passwordValueSignUp);

        signUpPopUp.fillInSignUpFields(usernameValueSignUp,passwordValueSignUp);
    }
}


