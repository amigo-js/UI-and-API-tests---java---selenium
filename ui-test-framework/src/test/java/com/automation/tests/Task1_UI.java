package com.automation.tests;

import com.automation.core.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class Task1_UI extends BaseTest {

    @Test
    public void verifyTextAfterClickingStart() {
        String url = "http://the-internet.herokuapp.com/dynamic_loading/2";
        getDriver().get(url);
        
        WebElement startButton = getDriver().findElement(By.xpath("//button[text()='Start']"));
        startButton.click();
        
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        WebElement helloWorldText = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//h4[text()='Hello World!']"))
        );
        
        Assert.assertEquals(helloWorldText.getText(), "Hello World!", 
                          "Expected text 'Hello World!' should appear after clicking Start");
    }
}

