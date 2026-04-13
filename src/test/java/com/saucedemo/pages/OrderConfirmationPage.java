package com.saucedemo.pages;

import net.serenitybdd.core.pages.PageObject;

public class OrderConfirmationPage extends PageObject {

    public String obtenerMensajeConfirmacion() {
        return $(".complete-header").getText();
    }
}