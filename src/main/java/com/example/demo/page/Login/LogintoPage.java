package com.example.demo.page.Login;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import com.example.demo.page.base;
import com.example.demo.util.ScreenShotUtil;

@Component
public class LogintoPage extends base{


    @Lazy
    @Autowired
    ScreenShotUtil screenshot;

    @FindBy(name = "email")
    private WebElement loc_username;


    @FindBy(name="password")
    private WebElement loc_password;


    @FindBy(xpath = "//button[text()='Login']")
    private WebElement LoginButton;


    @Value("${username}")
    private String username;

    @Value("${password}")
    private String password;


    @Override
    public boolean AtPage() {
        String pagetitle=driver.getTitle();
        if (pagetitle!=null) {
            return true;

        }
        else{
            return false;
        }
    }


    public void navigatetoPage(String url){
        driver.get(url);
        wait.until(webDriver -> 
        ((JavascriptExecutor) webDriver)
            .executeScript("return document.readyState")
            .equals("complete")
    );
    }


    
    public void add_username() throws InterruptedException{
           wait.until(ExpectedConditions.visibilityOf(loc_username));
           loc_username.sendKeys(username); 
           Thread.sleep(2000);

    }


    public void add_password(){
           wait.until(ExpectedConditions.visibilityOf(loc_password));
           loc_password.sendKeys(password); 


    }


    public void click_submit() throws IOException{
        LoginButton.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//*[contains(text(),'Full-Fledged practice website for Automation Engineers')]")));
        this.screenshot.takeScreenShot("HomePage.png");
        
    }
    
}
