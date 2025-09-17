package com.automation.tests;

import com.automation.core.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class Task3_UI extends BaseTest {

    @Test
    public void verifyThirdRowDiceretColumnValue() {
        String url = "http://the-internet.herokuapp.com/challenging_dom";
        getDriver().get(url);
        
        WebElement diceretCell = getDriver().findElement(By.xpath("//table/tbody/tr[3]/td[6]"));
        String actualValue = diceretCell.getText();
        
        Assert.assertEquals(actualValue, "Phaedrum2");
    }

    @Test
    public void verifyTotalCellsExcludingHeader() {
        String url = "http://the-internet.herokuapp.com/challenging_dom";
        getDriver().get(url);
        
        List<WebElement> cells = getDriver().findElements(By.xpath("//table/tbody/tr/td"));
        int totalCells = cells.size();
        
        Assert.assertEquals(totalCells, 70);
    }

    @Test
    public void verifyEachValueInAmetColumn() {
        String url = "http://the-internet.herokuapp.com/challenging_dom";
        getDriver().get(url);
        
        List<WebElement> ametCells = getDriver().findElements(By.xpath("//table/tbody/tr/td[5]"));
        
        for (int i = 0; i < ametCells.size(); i++) {
            String value = ametCells.get(i).getText();
            Assert.assertEquals(value, "Consequuntur" + i);
        }
    }

    @Test
    public void verifyCoordinatesOfDefiniebas7AndIuvaret7() {
        String url = "http://the-internet.herokuapp.com/challenging_dom";
        getDriver().get(url);
        
        int definiebas7Row = findCellRow("Definiebas7");
        int definiebas7Col = findCellColumn("Definiebas7");
        int iuvaret7Row = findCellRow("Iuvaret7");
        int iuvaret7Col = findCellColumn("Iuvaret7");
        
        Assert.assertEquals(definiebas7Row, 8);
        Assert.assertEquals(definiebas7Col, 4);
        Assert.assertEquals(iuvaret7Row, 8);
        Assert.assertEquals(iuvaret7Col, 1);
    }

    @Test
    public void verifyButtonValuesChangeAfterClickingGreenButton() {
        String url = "http://the-internet.herokuapp.com/challenging_dom";
        getDriver().get(url);
        
        String initialText = getDriver().findElement(By.cssSelector("a.button.success")).getText();
        
        getDriver().findElement(By.cssSelector("a.button.success")).click();
        
        String newText = getDriver().findElement(By.cssSelector("a.button.success")).getText();
        
        Assert.assertNotEquals(newText, initialText);
    }

    private int findCellRow(String cellText) {
        List<WebElement> rows = getDriver().findElements(By.xpath("//table/tbody/tr"));
        for (int row = 0; row < rows.size(); row++) {
            List<WebElement> cells = rows.get(row).findElements(By.tagName("td"));
            for (WebElement cell : cells) {
                if (cell.getText().equals(cellText)) {
                    return row + 1;
                }
            }
        }
        return -1;
    }

    private int findCellColumn(String cellText) {
        List<WebElement> rows = getDriver().findElements(By.xpath("//table/tbody/tr"));
        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            for (int col = 0; col < cells.size(); col++) {
                if (cells.get(col).getText().equals(cellText)) {
                    return col + 1;
                }
            }
        }
        return -1;
    }
}