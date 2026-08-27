package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private final By homeSlider = By.id("slider-carousel");
    private final By signupLoginLink = By.xpath("//a[contains(@href, '/login')]");
    private final By logoutLink = By.xpath("//a[contains(@href, '/logout')]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void navigateTo(String url) {
        driver.get(url);
    }

    public boolean isHomeLoaded() {
        return isDisplayed(homeSlider);
    }

    public void clickSignupLogin() {
        click(signupLoginLink);
    }

    public void clickLogout() {
        click(logoutLink);
    }
}
