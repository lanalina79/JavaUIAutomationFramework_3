package online.opencart_automation.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class ProductPage extends Page {

    public ProductPage(WebDriver driver){
        super(driver);}
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    @FindBy(xpath = "//a[normalize-space()='Add to cart']")
    private WebElement AddToCartButton;

    public String getProductNameOnProductPage (){

        WebElement actualProductNameOnProductPage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("name")));
     // name from xml web page content
    return actualProductNameOnProductPage.getText();}

}