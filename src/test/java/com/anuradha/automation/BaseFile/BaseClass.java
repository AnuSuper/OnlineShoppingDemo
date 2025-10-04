package com.anuradha.automation.BaseFile;

import com.anuradha.automation.abstractDemo.Purchase;
import com.anuradha.automation.abstractDemo.SearchButton;
import com.anuradha.automation.abstractDemo.UserLogin;
import io.github.bonigarcia.wdm.WebDriverManager;

import org.apache.logging.log4j.core.util.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BaseClass {

    private static final int IMPLICIT_WAIT_SECONDS = 20;

    public static void main(String[] args){

        WebDriverManager.chromedriver().setup();
        WebDriver dr = new ChromeDriver();

        dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT_SECONDS));
        dr.manage().window().maximize();

        UserLogin login = new UserLogin(dr);
        login.gotoURL();


        SearchButton search = login.LoginAcount("MeenaLingon", "Meenalingon1");


        Purchase pur=search.TypeTheItemaName("Tablet");
        pur.AddItaamtoCart();
        pur.CheckoutMyItem();
        pur.OrderForm("MeenaLingon","Meenalingon1");
        String ConirmationText = pur.ConfirmationText();
        System.out.println(ConirmationText);
        assertEquals("Thank you for buying with Advantage", ConirmationText, "The final order confirmation message did not match.");

       dr.quit();
    }
}