package edu.pe.cibertec.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MenuPage {
    private AndroidDriver driver;
    private WebDriverWait wait;
    private By openMenuButton = By.xpath("//android.view.ViewGroup[@content-desc='open menu']");
    private By logOutOption = By.xpath("//android.widget.TextView[@text='Log Out']");
    private By logInOption = By.xpath("//android.widget.TextView[@text='Log In']");

    private By confirmLogoutButton = By.xpath("//android.widget.Button[@text='LOG OUT']");

    public MenuPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(openMenuButton)).click();
    }

    public void clickLogOut() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(logOutOption)).click();

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(confirmLogoutButton)).click();
        } catch (Exception e) {
            System.out.println("No fue necesario confirmar el logout o el botón cambió.");
        }
    }

    public boolean isLoginOptionVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(logInOption)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}