package com.example.demo.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public abstract class base {
    
    
    @Autowired
    protected WebDriver driver;

    @Autowired
    protected WebDriverWait wait;
    


    @PostConstruct
    public void init(){
        PageFactory.initElements(this.driver, this);
    }



    public abstract boolean AtPage() throws InterruptedException;

    public void navigatetoPage(String url){
        System.out.println("Navigated to Page");
    }




}
