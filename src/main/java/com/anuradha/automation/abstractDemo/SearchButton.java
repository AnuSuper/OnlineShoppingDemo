package com.anuradha.automation.abstractDemo;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class SearchButton  extends AbstractComponent{
    WebDriver dr;

    public SearchButton(WebDriver dr){
        super(dr);
        this.dr=dr;
        PageFactory.initElements(dr, this);
    }

    // The search icon element in the header
    @FindBy(xpath = "//*[@id=\"menuSearch\"]")
    WebElement searchIcon;

    // The search input field that appears after clicking the icon
    @FindBy(xpath = "//*[@id=\"autoComplete\"]")
    WebElement searchInput;
    @FindBy(xpath ="//*[@id=\"16\"]")
    WebElement Product;

    By userGreetingLocator = By.cssSelector("span.hi-user.containMiniTitle");


    // Locators
    // By searchIconLocator = By.xpath("//*[@id=\"menuSearch\"]"); // <-- REMOVED: No longer needed
    By loaderLocator = By.cssSelector("div.loader"); // For 'invisibility' wait


    public Purchase TypeTheItemaName(String itemName){


        waitForLoaderToDisappear(loaderLocator);
        waitForLoaderToDisappear(userGreetingLocator);
        javaScriptClick(searchIcon);
        WebElementtobeAppear(searchInput);
        searchInput.sendKeys(itemName, Keys.ENTER);
        WebElementtobeAppear(Product);
        Product.click();
        Purchase pur = new Purchase(dr);
        return pur;
    }
}

