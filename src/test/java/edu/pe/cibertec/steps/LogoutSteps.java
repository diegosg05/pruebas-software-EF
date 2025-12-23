package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import edu.pe.cibertec.pages.ProfilePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;

public class LogoutSteps {

    private AndroidDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;
    private ProfilePage profilePage;

    @Before("@logout")
    public void setUp(){
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        profilePage = new ProfilePage(driver);
    }

    @After("@logout")
    public void tearDown(){
        AppiumConfig.quitDriver();
    }

    @Given("que el usuario inicio sesion correctamente")
    public void usuarioLogueado(){
        loginPage.login("admin@test.com","123456");

        Assertions.assertTrue(
                homePage.isHomePageDisplayed(),
                "ERROR: Login no exitoso"
        );
    }

    @When("hace clic en el menu de usuario")
    public void abreMenuUsuario(){
        profilePage.openProfileMenu();

        Assertions.assertTrue(
                profilePage.isUserLoggedDisplayed(),
                "ERROR: No se visualiza información del usuario"
        );
    }


    @And("hace clic en cerrar sesion")
    public void cierraSesion(){
        profilePage.logout();
        profilePage.confirmarCerrarSesion();
    }

    @Then("deberia regresar a la pantalla de login")
    public void regresarALogin(){
        Assertions.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "ERROR: No se regresó a la pantalla de login"
        );
    }

}
