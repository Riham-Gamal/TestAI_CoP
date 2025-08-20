package com.ai_cop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageLocators {
    private WebDriver driver;

    public LoginPageLocators(WebDriver driver) {
        this.driver = driver;
    }

    // Define your locators as public static final By
    public static final By usernameField = By.name("username");
    public static final By passwordField = By.name("password");
    public static final By loginButton = By.cssSelector("button[type='submit']");
    public static final By invalidLoginMessage = By.xpath("//p[contains(@class,'oxd-alert-content-text')]");
}
