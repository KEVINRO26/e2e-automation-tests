package com.saucedemo.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CheckoutInfoPage extends PageObject {

    public void completarFormulario(String nombre, String apellido, String codigoPostal) {
        // Esperar a que la pagina de checkout info cargue
        new WebDriverWait(getDriver(), Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("checkout-step-one.html"));

        $("#first-name").clear();
        $("#first-name").sendKeys(nombre);

        $("#last-name").clear();
        $("#last-name").sendKeys(apellido);

        $("#postal-code").clear();
        $("#postal-code").sendKeys(codigoPostal);
    }

    public void clickContinuar() {
        $("#continue").click();
    }
}