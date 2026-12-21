package online.opencart_automation.pageobjects;

import online.opencart_automation.utils.BrowserUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class SignUpPopUp extends Page {

        public SignUpPopUp(WebDriver driver) {
            super(driver);
        }

        @FindBy(id = "sign-username")
        private WebElement usernameInput;

        @FindBy(id = "sign-password")
        private WebElement passwordInput;

        @FindBy(css = "button[onclick='register()']")
        private WebElement signupButton;

        public void fillInSignUpFields(String username, String password) {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
            usernameInput.sendKeys(username);
            passwordInput.sendKeys(password);

        }

        public void clearSignUpFields() {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
            usernameInput.clear();
            passwordInput.clear();
        }

        public void clickOnSignUpButton() {
            clickButton(signupButton);
            System.out.println("Sign Up button was clicked");
        }

        public void firstRegistration(String username, String password) {
            fillInSignUpFields(username, password);
            clickButton(signupButton);
            System.out.println("Registration button was clicked");
        }

    }
