package edu.pe.cibertec.steps;

import edu.pe.cibertec.pages.CheckoutPage;
import edu.pe.cibertec.pages.ShippingPage;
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

public class CheckoutSteps {

    private AndroidDriver driver;
    private CheckoutPage checkoutPage;
    private ShippingPage shippingPage;

    @Before
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName("emulator-5554");
        options.setAutomationName("UiAutomator2");
        options.setAppPackage("com.saucelabs.mydemoapp.rn");
        options.setAppActivity(".MainActivity");
        options.setNoReset(true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
        checkoutPage = new CheckoutPage(driver);
        shippingPage = new ShippingPage(driver);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("que el usuario tiene productos en el carrito")
    public void queElUsuarioTieneProductos() {
        checkoutPage.addProductToCart();
    }

    @When("procede al checkout")
    public void procedeAlCheckout() {
        checkoutPage.clickProceedToCheckout();
    }

    @And("ingresa los datos de envio")
    public void ingresaLosDatosDeEnvio() {
        shippingPage.fillShippingDetails("Juan Perez", "Av Siempre Viva", "Lima", "15000", "Peru");
        shippingPage.clickToPayment();
    }

    @And("confirma la compra")
    public void confirmaLaCompra() {
    }

    @Then("deberia ver el mensaje de compra exitosa")
    public void deberiaVerMensajeExito() {
    }

    @Given("que el usuario tiene el carrito vacio")
    public void queElUsuarioTieneCarritoVacio() {
        checkoutPage.clickCartIcon();
    }

    @When("intenta proceder al checkout")
    public void intentaProcederCheckout() {
        checkoutPage.clickProceedToCheckout();
    }

    @Then("deberia ver mensaje de carrito vacio")
    public void deberiaVerMensajeCarritoVacio() {
        Assertions.assertTrue(checkoutPage.isCartEmptyMessageDisplayed(), "No se mostró el mensaje de carrito vacío");
    }

    @And("intenta continuar sin ingresar la direccion")
    public void intentaContinuarSinDireccion() {
        shippingPage.clickToPayment();
    }

    @Then("deberia ver mensajes de error en los campos obligatorios")
    public void deberiaVerMensajesDeError() {
        Assertions.assertTrue(shippingPage.isErrorMessageDisplayed(), "No aparecieron los mensajes de error en el formulario");
    }
}