package online.opencart_automation.stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import online.opencart_automation.managers.ConfigReaderManager;
import online.opencart_automation.managers.DataGeneratorManager;
import online.opencart_automation.managers.DriverManager;
import online.opencart_automation.pageobjects.HomePage;
import online.opencart_automation.pageobjects.LoginPopupPage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.time.Duration;
import java.util.List;

public class GenericSteps {

    WebDriver driver = DriverManager.getInstance().getDriver();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    HomePage homePage = new HomePage(driver);
    LoginPopupPage loginPopupPage = new LoginPopupPage(driver);


    @Given("the {string} link is accessed")
    public void theLinkIsAccessed(String collectedLink) {
        driver.get(collectedLink);
        System.out.println("The link " + collectedLink + "is accessed");
    }


    @Then("the following error messages are displayed:")
    public void theFollowingErrorMessagesAreDisplayed(List<String> errorList) {
        //Thread.sleep(500);
        //errorList.forEach(errorMessage ->{
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        try {

            //boolean messageIsDisplayed = driver.findElement(By.xpath(".//*[contains(text(),'" + errorMessage + "')]")).isDisplayed();//this boolean variable captures any error message which is containing on the page by text
            String actualMessage = alert.getText();
            errorList.forEach(errorMessage -> {
                Assertions.assertEquals(errorMessage, actualMessage, "The following error message is not displayed: " + errorMessage);
            });
        } finally {
            alert.accept();

        }
        //Assertions.assertTrue(messageIsDisplayed, "The following error message is not displayed:" + errorMessage);

    }



    @Then("the {string} keyword is displayed")
    public void theKeywordIsDisplayed(String expectedUsername) {
        String actualUsername = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser"))).getText();
        Assertions.assertEquals(expectedUsername, actualUsername, "The username is not displayed");

    }

    @When("the {string} button from {string} is clicked")
    public void theButtonFromIsClicked(String clickableElement, String pageName) throws ClassNotFoundException, NoSuchFieldException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
         Class classInstance = Class.forName("online.opencart_automation.pageobjects."+pageName);
         Field webClickableElementField;
         try { webClickableElementField= classInstance.getDeclaredField(clickableElement);}
         catch (NoSuchFieldException e) {webClickableElementField= classInstance.getSuperclass().getDeclaredField(clickableElement);}
         webClickableElementField.setAccessible(true);
        WebElement webClickableElement = (WebElement) webClickableElementField.get(classInstance.getConstructor(WebDriver.class).newInstance(driver));
        webClickableElement.click();
        System.out.println(clickableElement + " button on page " + pageName+ " was clicked");
    }

    @And("user is logged in with configured credentials")
    public void userIsLoggedInWithConfiguredCredentials() {
       String usernameForLogin = ConfigReaderManager.getProperty("testUsername");
       String passwordForLogin = ConfigReaderManager.getProperty("testPassword");
       homePage.openLoginPopup();
       loginPopupPage.fillInLoginFields(usernameForLogin, passwordForLogin);
       loginPopupPage.clickOnLogInButton();
    }




}
