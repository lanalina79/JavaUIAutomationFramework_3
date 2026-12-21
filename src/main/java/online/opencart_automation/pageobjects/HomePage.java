package online.opencart_automation.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage extends Page {

    public HomePage(WebDriver driver) {
        super(driver);
        //acest driver sa fie pasat catre clasa parinte superioare prin cuv cheie 'super'
    }
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    public void clickProduct(String productName) {
        WebElement product = wait.until(ExpectedConditions.elementToBeClickable(By.linkText(productName)));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", product);

        product.click();
        System.out.println("Clicked product " + productName
        );
    }


}
