package online.opencart_automation.pageobjects;

import online.opencart_automation.utils.BrowserUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public abstract class Page {
    protected WebDriver driver;

    public Page(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }


    @FindBy(id="signin2")
    protected WebElement signUpButton;

    @FindBy(id ="login2")
    protected WebElement logInButton;

    @FindBy(css = "a[href='/logout']")
    protected WebElement logoutButton;



    public void navigateToSignUpPopup () {
        signUpButton.click();
        System.out.println("Sign Up button was clicked, popup is displayed");

    }

    public void navigateToLogInPopup() {
        logInButton.click();
        System.out.println("Log In button was clicked, popup is displayed");
    }

    public boolean isLogoutButtonDisplayed(){

           boolean displayed = logoutButton.isDisplayed();
        if(displayed){
        System.out.println("User was successfully logged in");}
        return displayed;
    }


    public void logoutAction(){
        logoutButton.click();
        System.out.println("Logout button was clicked, user is logged out");
    }

    public void clickButton(String buttonName){
        driver.findElement(By.xpath("//button[text()='" + buttonName + "']")).click();
    }


    }
