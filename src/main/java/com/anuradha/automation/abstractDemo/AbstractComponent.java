package com.anuradha.automation.abstractDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class AbstractComponent {
    WebDriver dr;
    WebDriverWait wait;

    public AbstractComponent(WebDriver dr){
        this.dr = dr;
        this.wait = new WebDriverWait(dr, Duration.ofSeconds(30));
    }


    public void WebElementtobeAppear(By findby)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(findby));
    }


    public void WebElementtobeAppear(WebElement element)
    {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void WebElementtobeClickable(By findby)
    {
        wait.until(ExpectedConditions.elementToBeClickable(findby));
    }


    public void WebElementtobeClickable(WebElement element)
    {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }


    public void waitForLoaderToDisappear(By findby) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(findby));

    }
    public void javaScriptClick(WebElement element) {

        JavascriptExecutor executor = (JavascriptExecutor) dr;


        executor.executeScript("arguments[0].dispatchEvent(new Event('click', {bubbles:true}));", element);

    }
}