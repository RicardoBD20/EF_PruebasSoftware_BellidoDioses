package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class CatalogPage {
    private AndroidDriver driver;
    private WebDriverWait wait;
    private By usernameInput = By.accessibilityId("username-input");
    private By passwordInput = By.accessibilityId("password-input");
    private By loginButton = By.accessibilityId("login-btn");
    private By productTitle = By.xpath("//android.widget.TextView[@text='Products']");
    private By searchIcon = By.xpath("//android.widget.ImageView[@content-desc='search']");
    private By searchInput = By.className("android.widget.EditText");
    private By filterButton = By.xpath("//android.view.ViewGroup[@content-desc='filter']");
    private By categoryOptionElectronics = By.xpath("//android.widget.TextView[@text='Electronics']");
    private By productListNames = By.xpath("//android.widget.TextView[@content-desc='store-item-text']");
    public CatalogPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void login(String user, String pass) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput)).sendKeys(user);
        driver.findElement(passwordInput).sendKeys(pass);
        driver.findElement(loginButton).click();
    }

    public boolean isCatalogDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void searchProduct(String productName) {
        WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        searchField.clear();
        searchField.sendKeys(productName);
    }

    public void filterByCategory(String category) {
        wait.until(ExpectedConditions.elementToBeClickable(filterButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@text='" + category + "']"))).click();
    }

    public int getProductCount() {
        return driver.findElements(productListNames).size();
    }

    public List<WebElement> getProducts() {
        return driver.findElements(productListNames);
    }
}