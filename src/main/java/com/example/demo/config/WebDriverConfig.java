package com.example.demo.config;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import io.github.bonigarcia.wdm.WebDriverManager;

@Component
public class WebDriverConfig {

    @Value("${default.timeout:30}")
    private int timeout;


    @Bean
    @ConditionalOnProperty(name = "browser",havingValue = "firefox")
    public WebDriver firefoxdriver(){
        WebDriverManager.firefoxdriver().setup();
        return new FirefoxDriver();
    }

    
    @Bean
    //@ConditionalOnProperty(name = "browser",havingValue = "chrome")
    @ConditionalOnMissingBean
    //ConditionalOnMissingBean when there is no argument passed in cmd line , for example ,
    // with this : mvn clean test ---> it will bydefault run the chrome driver . 
    // with this : mvn clean test -Dbrowser = firefox , it will run the firefox browser.
    public WebDriver chromedriver(){
        WebDriverManager.chromedriver().setup();
        return new ChromeDriver();
    }
    

    @Bean
    public WebDriverWait wait(WebDriver driver){
        return new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }

    
}
