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
    private WebElement signUpButton1;

    @FindBy(id ="login2")
    private WebElement logInButton1;

    @FindBy(css = "a[href='/logout']")
    private WebElement logoutButton;



 /*   public void navigateToSignUpPopup () {
        signUpButton1.click();
        System.out.println("Sign Up button was clicked, popup is displayed");

    }*///not need cause reflexion is used

    /*public void navigateToLogInPopup() {
        logInButton1.click();
        System.out.println("Log In button was clicked, popup is displayed");
    }*///not need cause reflexion is used

    public boolean isLogoutButtonDisplayed(){

           boolean displayed = logoutButton.isDisplayed();
        if(displayed){
        System.out.println("User was successfully logged in");}
        return displayed;
    }


   /* public void logoutAction(){
        logoutButton.click();
        System.out.println("Logout button was clicked, user is logged out");
    }*///no need cause reflection is used

    public void clickButton(WebElement button){
        button.click();
    }

    public void openLoginPopup(){
        logInButton1.click();
    }


    }
