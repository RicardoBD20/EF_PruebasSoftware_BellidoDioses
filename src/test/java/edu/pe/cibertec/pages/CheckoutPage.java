package edu.pe.cibertec.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CheckoutPage {
    private AndroidDriver driver;
    private WebDriverWait wait;
    private By cartIcon = By.xpath("//android.view.ViewGroup[@content-desc='cart badge']");
    private By proceedButton = By.xpath("//android.widget.TextView[@text='Proceed To Checkout']");
    private By productItem = By.xpath("//android.widget.TextView[@content-desc='store-item-text']");
    private By addToCartBtn = By.xpath("//android.widget.TextView[@text='Add To Cart']");
    private By emptyCartMsg = By.xpath("//android.widget.TextView[@text='No Items']");

    public CheckoutPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void addProductToCart() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(productItem)).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartBtn)).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(cartIcon)).click();
        } catch (Exception e) {
            System.out.println("Ya estábamos en el carrito o falló la selección");
        }
    }

    public void clickCartIcon() {
        driver.findElement(cartIcon).click();
    }

    public void clickProceedToCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(proceedButton)).click();
    }

    public boolean isCartEmptyMessageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(emptyCartMsg)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}