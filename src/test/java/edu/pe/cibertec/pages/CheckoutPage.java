package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {
    private AndroidDriver driver;
    private WebDriverWait wait;

    public CheckoutPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(new AppiumFieldDecorator(this.driver), this);
    }

    public Boolean isInPage() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[@text=\"Checkout\"]")
                    )
            ).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void selectDefaultPayment() {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.widget.TextView[@text=\"Yape\"]")
                )
        ).click();
    }

    public void confirmCheckout() {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.widget.TextView[@text=\"Confirmar Compra\"]")
                )
        ).click();
    }

    public void cleanShippingAddress() {
        WebElement address = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\").instance(0)")
                )
        );
        address.click();
        address.clear();
    }

    public Boolean isErrorMessageDisplayed() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.androidUIAutomator("new UiSelector().text(\"La dirección es requerida\").instance(0)")
                    )
            ).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public Boolean isSuccessMessageDisplayed() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[@text=\"¡Pedido Confirmado!\"]")
                    )
            ).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
