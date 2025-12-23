package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProfilePage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public ProfilePage(AndroidDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openProfileMenu(){
        WebElement profileTab = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.widget.TextView[@text='Perfil']")
                ));
        profileTab.click();
    }

    public boolean isUserLoggedDisplayed(){
        try{
            WebElement userEmail = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[contains(@text,'@')]")
                    ));
            return userEmail.isDisplayed();
        } catch (Exception e){
            return false;
        }
    }

    public void logout(){
        WebElement logoutButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().className(\"android.widget.Button\").instance(2)"
                        )
                )
        );
        logoutButton.click();
    }


    public void confirmarCerrarSesion() {
        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"Sí, cerrar sesión\")"
                )
        )).click();
    }


}
