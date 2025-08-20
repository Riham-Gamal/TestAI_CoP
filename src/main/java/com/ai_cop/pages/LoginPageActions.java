package com.ai_cop.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;


public class LoginPageActions {
    private WebDriver driver;
    private WebDriverWait wait;
    
    public LoginPageActions(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPageLocators.usernameField));
        driver.findElement(LoginPageLocators.usernameField).sendKeys(username);
    }

    
    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPageLocators.passwordField));
        driver.findElement(LoginPageLocators.passwordField).sendKeys(password);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(LoginPageLocators.loginButton));
        driver.findElement(LoginPageLocators.loginButton).click();
    }

    public String getInvalidLoginMessage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPageLocators.invalidLoginMessage));
        return driver.findElement(LoginPageLocators.invalidLoginMessage).getText();
    }
}
