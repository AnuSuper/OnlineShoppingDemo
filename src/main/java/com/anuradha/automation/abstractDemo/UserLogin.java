package com.anuradha.automation.abstractDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UserLogin extends AbstractComponent{
    WebDriver dr;

    public UserLogin(WebDriver dr) {
        super(dr);
        this.dr = dr;
        PageFactory.initElements(dr,this);
    }

    // UI Elements for Login Modal
    @FindBy(xpath = "/html/body/login-modal/div/div/div[3]/sec-form/sec-view[1]/div/input")
    WebElement  User;

    @FindBy(xpath = "/html/body/login-modal/div/div/div[3]/sec-form/sec-view[2]/div/input")
    WebElement pass;

    @FindBy(xpath = "//*[@id=\"sign_in_btn\"]")
    WebElement SignIn;

    // UI Element for User Icon on the header to open the login modal
    @FindBy(xpath = "//*[@id=\"menuUser\"]")
    WebElement menuUserIcon;

    // Locators
    By usernameField = By.cssSelector("input[name='username']");
    By signInButtonLocator = By.id("sign_in_btn");
    By loaderLocator = By.cssSelector("div.loader");


    // Returns a SearchButton object
    public SearchButton LoginAcount(String UserName, String password){

        WebElementtobeAppear(menuUserIcon);
        menuUserIcon.click();

        WebElementtobeAppear(usernameField);

        User.sendKeys(UserName);
        pass.sendKeys(password);
        WebElementtobeClickable(signInButtonLocator);
        waitForLoaderToDisappear(loaderLocator);
        SignIn.click();

        return new SearchButton(dr);
    }

    public void gotoURL()
    {
        dr.get("https://www.advantageonlineshopping.com/#/");
    }
}