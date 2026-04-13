package com.saucedemo.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage extends PageObject {

    public int obtenerCantidadDeProductos() {
        new WebDriverWait(getDriver(), Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("cart.html"));
        return getDriver().findElements(By.cssSelector(".cart_item")).size();
    }

    public void procederAlCheckout() {
        WebElement btn = new WebDriverWait(getDriver(), Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(By.id("checkout")));
        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].click();", btn);
    }
}