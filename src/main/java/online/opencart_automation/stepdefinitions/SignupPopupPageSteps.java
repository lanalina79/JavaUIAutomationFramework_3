package online.opencart_automation.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import online.opencart_automation.managers.DataGeneratorManager;
import online.opencart_automation.managers.DriverManager;
import online.opencart_automation.pageobjects.HomePage;
import online.opencart_automation.pageobjects.SignUpPopUp;
import org.junit.Assert;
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
        passwordValue = DataGeneratorManager.getRandomPass(10, 20);

        signUpPopUp.fillInSignUpFields(usernameValue, passwordValue);
        System.out.println("username is " + usernameValue);
        System.out.println("password is " + passwordValue);
    }


    @When("\"Sign Up\" button is clicked")
    public void sign_Up_button_is_clicked() {
        signUpPopUp.clickOnSignUpButton();
    }

    @Then("\"successful\" keyword is visible to user")
    public void successfulKeywordIsVisibleToUser() {

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        Assert.assertTrue("The alert does not contain the word 'successful'", alert.getText().contains("successful"));
        alert.accept();
        System.out.println("The alert contains the word 'successful'");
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
        homePage.navigateToSignUpPopup();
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


//@And("Additional signup form populated on Signup Page")
//public void additionalSignupFormPopulatedOnSignupPage() {
// String password = DataGeneratorManager.getRandomPass(10,20);
        /*String firstName="Lanaaa";
        String lastName="Linaaa";
        String companyName="Lana@Co";
        String zipcode="123457";
        String mobileNumber="62086308208";
        String city="London";
        String address="Norton str3";
        String state="NY";
        String birtDate="10";
        String birthMonth="January";
        String birthYear="1990";
        String country="India";

        signUpPage.chooseGenderRadiobutton();
        signUpPage.completeFinalSignUpForm(password,firstName,lastName,companyName,zipcode,mobileNumber,city,address,state);
        signUpPage.chooseBirthdayDate(birtDate,birthMonth,birthYear);
        signUpPage.chooseCountryFromDropdown(country);

    }

    @When("{string} button is clicked")
    public void buttonIsClicked(String arg0) {
        signUpPage.clickSignUpButton();
    }*/

