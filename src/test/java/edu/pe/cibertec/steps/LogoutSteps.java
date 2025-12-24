package edu.pe.cibertec.steps;

import edu.pe.cibertec.pages.LoginPage;
import edu.pe.cibertec.pages.MenuPage;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import java.net.MalformedURLException;
import java.net.URL;

public class LogoutSteps {

    private AndroidDriver driver;
    private MenuPage menuPage;
    private LoginPage loginPage;

    @Before("@logout")
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName("emulator-5554");
        options.setAutomationName("UiAutomator2");
        options.setAppPackage("com.saucelabs.mydemoapp.rn");
        options.setAppActivity(".MainActivity");
        options.setNoReset(false);
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
        menuPage = new MenuPage(driver);
        loginPage = new LoginPage(driver);
    }

    @After("@logout")
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("que el usuario esta logueado en la aplicacion")
    public void queElUsuarioEstaLogueado() {
        menuPage.openMenu();

        if (menuPage.isLoginOptionVisible()) {
            menuPage.clickLogOut();
            loginPage.login("bob@example.com", "10203040");
        } else {
        }
    }

    @When("hace clic en el menu de usuario")
    public void haceClicEnElMenu() {
        try {
            menuPage.openMenu();
        } catch (Exception e) {
        }
    }

    @And("hace clic en cerrar sesion")
    public void haceClicEnCerrarSesion() {
        menuPage.clickLogOut();
    }

    @Then("deberia regresar a la pantalla de login")
    public void deberiaRegresarALaPantallaDeLogin() {
        boolean enLogin = loginPage.isLoginScreenDisplayed();
        Assertions.assertTrue(enLogin, "El usuario no fue redirigido a la pantalla de Login tras cerrar sesión");
    }
}