package com.saucedemo.pages;

import net.serenitybdd.core.pages.PageObject;

public class LoginPage extends PageObject {

    private static final String URL = "https://www.saucedemo.com/";

    public void abrirPagina() {
        getDriver().get(URL);
    }

    public void ingresarUsuario(String username) {
        $("#user-name").clear();
        $("#user-name").sendKeys(username);
    }

    public void ingresarContrasena(String password) {
        $("#password").clear();
        $("#password").sendKeys(password);
    }

    public void clickBotonLogin() {
        $("#login-button").click();
    }

    public void iniciarSesion(String username, String password) {
        ingresarUsuario(username);
        ingresarContrasena(password);
        clickBotonLogin();
    }
}