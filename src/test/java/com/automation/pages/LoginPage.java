package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private final By emailInput = By.xpath("//div[@class='login-form']//input[@name='email']");
    private final By passwordInput = By.xpath("//div[@class='login-form']//input[@name='password']");
    private final By loginButton = By.xpath("//div[@class='login-form']//button[@type='submit']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String email, String password) {
        writeText(emailInput, email);
        writeText(passwordInput, password);
        click(loginButton);
    }
}
