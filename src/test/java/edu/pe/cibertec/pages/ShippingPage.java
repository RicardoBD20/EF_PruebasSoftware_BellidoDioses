package edu.pe.cibertec.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ShippingPage {
    private AndroidDriver driver;
    private WebDriverWait wait;

    private By fullNameInput = By.accessibilityId("Full Name*-input");
    private By addressInput = By.accessibilityId("Address Line 1*-input");
    private By cityInput = By.accessibilityId("City*-input");
    private By zipInput = By.accessibilityId("Zip Code*-input");
    private By countryInput = By.accessibilityId("Country*-input");
    private By toPaymentButton = By.accessibilityId("To Payment button");
    private By errorMessage = By.xpath("//android.widget.TextView[@text='Please provide your full name.']"); // Ejemplo

    public ShippingPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillShippingDetails(String name, String address, String city, String zip, String country) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(fullNameInput)).sendKeys(name);
        driver.findElement(addressInput).sendKeys(address);
        driver.findElement(cityInput).sendKeys(city);
        driver.findElement(zipInput).sendKeys(zip);
        driver.findElement(countryInput).sendKeys(country);
    }

    public void clickToPayment() {
        driver.findElement(toPaymentButton).click();
    }

    public boolean isErrorMessageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}