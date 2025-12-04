package com.example.demo.page.Login;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.demo.page.base;
import com.github.javafaker.Faker;

@Component
public class SignUp extends base{

    @Autowired
    Faker faker;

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

    @FindBy(name = "name")
    public WebElement loc_name;

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    public WebElement loc_email_Address;

    @FindBy(xpath="//button[@data-qa='signup-button']")
    public WebElement loc_Signup;


    public void add_name() throws InterruptedException{
        loc_name.click();
        loc_name.sendKeys(faker.name().firstName());
        
    }

     public void add_emailaddress(){
        loc_email_Address.sendKeys(faker.name().lastName()+"@abc.com");
       
    }

     public void click_signup() throws InterruptedException{
        loc_Signup.click();
        Thread.sleep(10000);    
    }

    
}
