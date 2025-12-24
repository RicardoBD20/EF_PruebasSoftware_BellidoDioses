package edu.pe.cibertec.steps;

import edu.pe.cibertec.pages.CatalogPage;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import java.net.MalformedURLException;
import java.net.URL;

public class CatalogSteps {
    private AndroidDriver driver;
    private CatalogPage catalogPage;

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
        catalogPage = new CatalogPage(driver);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("que el usuario esta logueado en la aplicacion")
    public void queElUsuarioEstaLogueado() {
        Assertions.assertTrue(catalogPage.isCatalogDisplayed(), "El catálogo no se mostró al inicio");
    }

    @Given("que el usuario esta en el catalogo")
    public void queElUsuarioEstaEnElCatalogo() {
        Assertions.assertTrue(catalogPage.isCatalogDisplayed(), "No se está visualizando el catálogo");
    }

    @When("navega al catalogo de productos")
    public void navegaAlCatalogo() {
        boolean esVisible = catalogPage.isCatalogDisplayed();
        Assertions.assertTrue(esVisible);
    }

    @Then("deberia ver la lista de productos disponibles")
    public void deberiaVerLaListaDeProductos() {
        int cantidad = catalogPage.getProductCount();
        Assertions.assertTrue(cantidad > 0, "La lista de productos está vacía");
    }

    @When("busca el producto {string}")
    public void buscaElProducto(String producto) {
        catalogPage.searchProduct(producto);
    }

    @Then("deberia ver productos que contengan {string}")
    public void deberiaVerProductosQueContengan(String textoEsperado) {
        var productos = catalogPage.getProducts();
        Assertions.assertFalse(productos.isEmpty(), "No se encontraron productos con ese nombre");
    }

    @When("filtra por la categoria {string}")
    public void filtraPorLaCategoria(String categoria) {
        catalogPage.filterByCategory(categoria);
    }

    @Then("deberia ver solo productos de la categoria {string}")
    public void deberiaVerSoloProductosDeLaCategoria(String categoria) {
        int cantidad = catalogPage.getProductCount();
        Assertions.assertTrue(cantidad > 0, "No se mostraron productos de la categoría " + categoria);
    }
}