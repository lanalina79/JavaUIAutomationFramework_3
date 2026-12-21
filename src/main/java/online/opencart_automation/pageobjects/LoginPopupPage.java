package online.opencart_automation.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPopupPage extends Page{

    public LoginPopupPage(WebDriver driver){
        super(driver);
    }
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

    @FindBy (id="loginusername")
    protected WebElement username;

    @FindBy (id="loginpassword")
    protected WebElement password;

    @FindBy (css="button[onclick='logIn()']")
    protected WebElement logInButton;



    public void fillInLoginFields(String usernameValue, String passwordValue){

        wait.until(ExpectedConditions.visibilityOf(username));
        username.sendKeys(usernameValue);
        password.sendKeys(passwordValue);
    }

    public void  clickOnLogInButton(){
        clickButton(logInButton);
        System.out.println("Log In button was clicked");
    }





}
