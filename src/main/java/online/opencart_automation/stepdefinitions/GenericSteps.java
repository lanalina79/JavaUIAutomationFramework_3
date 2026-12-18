package online.opencart_automation.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import online.opencart_automation.managers.DriverManager;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class GenericSteps {

    WebDriver driver = DriverManager.getInstance().getDriver();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));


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
}
