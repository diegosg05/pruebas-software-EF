package edu.pe.cibertec.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CatalogPage {
    private AndroidDriver driver;
    private WebDriverWait wait;

    public CatalogPage(AndroidDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isCatalogDisplayed(){
        try {
            WebElement title = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[@text='Productos']")
                    ));
            return title.isDisplayed();
        } catch (Exception e){
            return false;
        }
    }

    public void searchProduct(String productName){
        WebElement searchField = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.className("android.widget.EditText")
                ));
        searchField.click();
        searchField.clear();
        searchField.sendKeys(productName);
    }

    public void filterByCategory(String category){
        WebElement filterButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.widget.TextView[@text='Todos']")
                ));
        filterButton.click();

        WebElement categoryOption = wait.until(
                ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//android.widget.TextView[@text='"+category+"']")
                ));
        categoryOption.click();
    }

    public boolean areProductsDisplayed(){
        try{
            List<WebElement> products = driver.findElements(
                    AppiumBy.className("android.widget.TextView")
            );
            return products.size() > 0;
        } catch (Exception e){
            return false;
        }
    }

    public boolean isProductContainingText(String text){
        try{
            WebElement product = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.xpath("//android.widget.TextView[contains(@text,'"+text+"')]")
                    ));
            return product.isDisplayed();
        } catch (Exception e){
            return false;
        }
    }
}
