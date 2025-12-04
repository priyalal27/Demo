package com.example.demo.util;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;
import org.springframework.util.FileCopyUtils;

import jakarta.annotation.PostConstruct;

@Lazy
@Component
public class ScreenShotUtil {
    
    @Autowired
    WebDriver driver ;

    @Value("${screenshot.path}")
    private Path path;

    @PostConstruct
    public void test_sleep(){
        for (int i = 0; i < 10; i++) {
            System.err.println("Sleeping .....");
        }
    }

    public void takeScreenShot(String fileName) throws IOException{
        File sourceFile=((TakesScreenshot)this.driver).getScreenshotAs(OutputType.FILE);
        FileCopyUtils.copy(sourceFile, this.path.resolve(fileName).toFile());
    }

}
