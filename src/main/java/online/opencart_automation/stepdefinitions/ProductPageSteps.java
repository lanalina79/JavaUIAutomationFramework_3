package online.opencart_automation.stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import online.opencart_automation.managers.DriverManager;
import online.opencart_automation.pageobjects.ProductPage;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class ProductPageSteps {
    WebDriver driver = DriverManager.getInstance().getDriver();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    ProductPage productPage = new ProductPage(driver);



    @Then("{string} page is displayed")
    public void product_namePageIsDisplayed(String productName) {
        String actualProductNameOnProductPage = productPage.getProductNameOnProductPage();
        Assertions.assertEquals(productName, actualProductNameOnProductPage, "Product name is not displayed");
    }

    @Then("product is added to the cart")
    public void keywordOnAlertIsVisibleToUser() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        boolean isKeywordDisplayed = alert.getText().contains("Product added");
        Assertions.assertTrue(isKeywordDisplayed,"Keyword is not displayed" );
        alert.accept();
        System.out.println("The action is successful");
    }
}
