package com.automation.tests;

import com.automation.core.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class Task2_UI extends BaseTest {

    @Test
    public void verifyNumberOfNestedDivsUnderSiblings() {
        String url = "https://the-internet.herokuapp.com/large";
        getDriver().get(url);
        
        List<WebElement> siblingDivs = getDriver().findElements(
            By.xpath("//div[starts-with(@id, 'sibling-') and contains(@id, '.')]")
        );
        
        int totalDivsCount = siblingDivs.size();
        System.out.println("Total sibling divs count: " + totalDivsCount);
        
        Assert.assertTrue(totalDivsCount > 0, "Should find sibling divs");
    }
}