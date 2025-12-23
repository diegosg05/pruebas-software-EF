package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
public class LoginPage {
    private AndroidDriver driver;
    private WebDriverWait wait;


    public LoginPage(AndroidDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public boolean isLoginPageDisplayed() {
        try {
            return driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiSelector().className(\"android.widget.EditText\")"
                    )
            ).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    // LOCALIZADORES DE PANTALLA
    private WebElement getEmailField(){
        return  driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(0)"
                )
        );
    }

    private WebElement getPasswordField(){
        return  driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.EditText\").instance(1)"
                )
        );
    }

    private WebElement getLoginButton(){
        return  driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.Button\").instance(1)"
                )
        );
    }

    // ACCIONES DE LOS ELEMENTOS

    public void enterEmail(String email){
        getPasswordField().click();
        getEmailField().clear();
        getEmailField().sendKeys(email);
    }

    public void enterPassword(String password){
        getPasswordField().click();
        getPasswordField().clear();
        getPasswordField().sendKeys(password);
    }

    public void clickLoginButton (){
        try {
            if (driver.isKeyboardShown()) {
                driver.hideKeyboard();
            }
        } catch (Exception e) {
            System.out.println("El teclado no estaba presente o no se pudo ocultar");
        }

        getLoginButton().click();
    }

    public void login(String email, String password){
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    public boolean isDisplayed(){
        try {
            getLoginButton().isDisplayed();
            return true;
        } catch (Exception e){
            return false;
        }
    }

    public Boolean ErrorMessageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.
                            xpath("//android.widget.TextView[contains(@text,'Contraseña incorrecta') or contains(@text, 'Email no registrado')]")
            )).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }


}
