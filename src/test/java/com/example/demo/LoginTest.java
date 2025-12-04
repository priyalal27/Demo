package com.example.demo;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.testng.annotations.Test;

import com.example.demo.page.Login.LogintoPage;
import com.example.demo.page.Login.SignUp;

public class LoginTest extends TestApplication{
    @Autowired
	LogintoPage LoginPage;


    @Autowired
    SignUp signUpPage;

	@Value("${loginurl}")
	private String url;

	@Test
	void Login() throws InterruptedException, IOException {
		LoginPage.navigatetoPage(url);
		LoginPage.AtPage();
		LoginPage.add_username();
		LoginPage.add_password();
		LoginPage.click_submit();

	}


    @Test
    void Signup() throws InterruptedException{
       LoginPage.navigatetoPage("https://automationexercise.com/login"); 
       LoginPage.AtPage();
       signUpPage.add_name();
       signUpPage.add_emailaddress();
       signUpPage.click_signup();
    }
    
}
