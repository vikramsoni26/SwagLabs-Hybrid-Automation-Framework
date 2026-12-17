package com.swaglabs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    // Locators
    private final By usernameField=By.id("user-name");
    private final By passwordField=By.id("password");
    private final By loginButton=By.id("login-button");
    private final By errorMessage =By.cssSelector("[data-test='error']");

    // Constructor
    public LoginPage(WebDriver driver){
        this.driver=driver;
    }

    // Page Actions
    public void enterUsername(String userName){
        driver.findElement(usernameField).sendKeys(userName);
    }
    public void enterPassword(String password){
        driver.findElement(passwordField).sendKeys(password);
    }
    public void clickLogin(){
        driver.findElement(loginButton).click();
    }

    // Reusable Login Method
    public void login(String username,String password){
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage(){
        return driver.findElement(errorMessage).getText();
    }

}
