package com.orangehrm.actiondriver;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ActionDriver {

    private WebDriver driver;
    private WebDriverWait wait;

    public ActionDriver(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    //method to click an element
    public void click(By by){
        try{
            waitForElementToBeClickable(by);
            driver.findElement(by).click();
        } catch (Exception e) {
            System.out.println("Unable to click the element :"+e.getMessage());
        }
    }

    //method to enter text
    public void enterText(By by, String value){
        try{
            waitForElementToBeVisible(by);
            driver.findElement(by).clear();
            driver.findElement(by).sendKeys(value);
        } catch (Exception e) {
            System.out.println("Unable to enter the element :"+e.getMessage());
        }
    }

    //method to compare text
    public void compareText(By by, String expectedText){
        try{
            waitForElementToBeVisible(by);
            String actualText = driver.findElement(by).getText();
            if(expectedText.equals(actualText)){
                System.out.println("Text are Matching: " +actualText+ " equals " +expectedText);
            }else{
                System.out.println("Text are not Matching: " +actualText+ " Not equals " +expectedText);
            }
        } catch (Exception e) {
            System.out.println("Unable to compare the element :"+e.getMessage());
        }
    }

    //method to get text
    public String getText(By by){
        try{
            waitForElementToBeVisible(by);
            return driver.findElement(by).getText();
        } catch (Exception e) {
            System.out.println("Unable to get the element :"+e.getMessage());
            return "";
        }
    }

    //check if element is displayed
    public Boolean isDisplayed(By by){
        try{
            waitForElementToBeVisible(by);
            boolean result = driver.findElement(by).isDisplayed();
            if(result){
                System.out.println("element is displayed");
                return result;
            }else{
                return result;
            }
        } catch (Exception e) {
            System.out.println("element is not visible:"+e.getMessage());
            return false;
        }
    }

    //Scroll to an element
    public void scrollToElement(By by){
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0],scrollIntoView(true)", driver.findElement(by));
        } catch (Exception e) {
            System.out.println("Unable to locate element :"+e.getMessage());
        }
    }

    //wait for element to be clickable
    private void waitForElementToBeClickable(By by){
        try {
            wait.until(ExpectedConditions.elementToBeClickable(by));
        } catch (Exception e) {
            System.out.println("element is not clickable :"+e.getMessage());
        }
    }

    //wait for element to be visisble
    private void waitForElementToBeVisible(By by){
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(by));
        } catch (Exception e) {
            System.out.println("element is not visisble :"+e.getMessage());
        }
    }


}
