package edu.pe.cibertec.steps;


import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.CartPage;
import edu.pe.cibertec.pages.CheckoutPage;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class CheckoutSteps {
    private static AndroidDriver driver;
    private static LoginPage loginPage;
    private static HomePage homePage;
    private static CartPage cartPage;
    private static CheckoutPage checkoutPage;

    @Before("@checkout")
    public void setUp() {
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        checkoutPage = new CheckoutPage(driver);
        cartPage = new CartPage(driver);
    }

    @After("@checkout")
    public void tearDown() {
        AppiumConfig.quitDriver();
    }

    @Given("el usuario esta con credenciales validas")
    public void elUsuarioEstaConCredencialesValidas() {
        loginPage.login("admin@test.com", "123456");
        Assertions.assertTrue(homePage.isHomePageDisplayed());
    }

    @Given("el usuario ya cuenta con productos en el carrito")
    public void elUsuarioYaTieneProductos() {
        homePage.addFirstProductToCart();
        homePage.clickCartTab();
        Assertions.assertTrue(cartPage.isCartDisplayed());
        Assertions.assertFalse(cartPage.isCartEmpty());
    }

    @When("ingresa al checkout")
    public void ingresaAlCheckout() {
        cartPage.clickProceed();
        Assertions.assertTrue(checkoutPage.isInPage());
    }

    @And("ingresa datos de envio")
    public void ingresaDatosDeEnvio() {
        checkoutPage.selectDefaultPayment();
    }

    @And("confirma la compra")
    public void confirmaLaCompra() {
        checkoutPage.confirmCheckout();
    }

    @Then("deberia ver el mensaje de compra existosa")
    public void deberiaVerMensajeCompraExitosa() {
        Assertions.assertTrue(checkoutPage.isSuccessMessageDisplayed());
    }

    @Given("que el usuario tiene el carrito vacio")
    public void usuarioTieneCarritoVacio() {
        homePage.clickCartTab();
        Assertions.assertTrue(cartPage.isCartDisplayed());
        Assertions.assertTrue(cartPage.isCartEmpty());
        cartPage.goBack();
    }

    @When("intenta proceder al checkout")
    public void intentaHacerCheckout() {
        homePage.clickCartTab();
        Assertions.assertTrue(cartPage.isCartDisplayed());
    }

    @Then("deberia ver mensaje de carrito vacio")
    public void debeVerMensajeCarritoVacio() {
        Assertions.assertTrue(cartPage.isCartEmpty());
    }

    @And("elimina la direccion de envio")
    public void eliminaDireccionDeEnvio() {
        checkoutPage.cleanShippingAddress();
    }

    @Then("aparece mensaje de error")
    public void apareceMensajeDeError() {
        Assertions.assertTrue(checkoutPage.isErrorMessageDisplayed());
    }
}
