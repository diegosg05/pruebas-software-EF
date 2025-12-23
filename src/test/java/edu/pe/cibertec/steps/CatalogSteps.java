package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.CatalogPage;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class CatalogSteps {

    private AndroidDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;
    private CatalogPage catalogPage;

    @Before("@catalogo")
    public void setUp(){
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        catalogPage = new CatalogPage(driver);
    }

    @After("@catalogo")
    public void tearDown(){
        AppiumConfig.quitDriver();
    }

    @Given("que el usuario esta logueado en la aplicacion")
    public void queElUsuarioEstaLogueado(){
        loginPage.login("admin@test.com","123456");
        Assertions.assertTrue(
                homePage.isHomePageDisplayed(),
                "ERROR: No se pudo iniciar sesión"
        );
    }



    @When("navega al catalogo de productos")
    public void navegaAlCatalogo(){
        Assertions.assertTrue(
                catalogPage.isCatalogDisplayed(),
                "ERROR: No se visualiza el catálogo"
        );
    }

    @Then("deberia ver la lista de productos disponibles")
    public void deberiaVerLaListaDeProductos(){
        Assertions.assertTrue(
                catalogPage.areProductsDisplayed(),
                "ERROR: No hay productos visibles"
        );
    }

    @Given("que el usuario esta en el catalogo")
    public void usuarioEstaEnCatalogo(){
        Assertions.assertTrue(
                catalogPage.isCatalogDisplayed(),
                "ERROR: Usuario no está en el catálogo"
        );
    }

    @When("busca el producto {string}")
    public void buscaProducto(String product){
        catalogPage.searchProduct(product);
    }

    @Then("deberia ver productos que contengan {string}")
    public void deberiaVerProductosFiltrados(String product){
        Assertions.assertTrue(
                catalogPage.isProductContainingText(product),
                "ERROR: El producto buscado no aparece"
        );
    }

    @When("filtra productos por la categoria {string}")
    public void filtraPorCategoria(String category){
        catalogPage.filterByCategory(category);
    }

    @Then("deberia ver solo productos de la categoria {string}")
    public void deberiaVerProductosDeCategoria(String category){
        Assertions.assertTrue(
                catalogPage.areProductsDisplayed(),
                "ERROR: No se muestran productos de la categoría " + category
        );
    }
}
