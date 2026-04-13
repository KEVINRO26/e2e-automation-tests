package com.saucedemo.steps;

import com.saucedemo.pages.*;

/**
 * Step Library: contiene los Page Objects como campos sin anotacion.
 * Serenity inyecta el WebDriver en estos Page Objects automaticamente
 * cuando esta clase se usa con @Steps en el step definition.
 */
public class PurchaseStepLibrary {

    // Serenity inyecta WebDriver en estos campos automaticamente
    LoginPage loginPage;
    ProductsPage productsPage;
    CartPage cartPage;
    CheckoutInfoPage checkoutInfoPage;
    CheckoutOverviewPage checkoutOverviewPage;
    OrderConfirmationPage orderConfirmationPage;

    public void abrirPaginaDeLogin() {
        loginPage.abrirPagina();
    }

    public void iniciarSesion(String usuario, String contrasena) {
        loginPage.iniciarSesion(usuario, contrasena);
    }

    public boolean verificarEnPaginaDeProductos() {
        return productsPage.estaEnPaginaDeProductos();
    }

    public void agregarPrimerProductoAlCarrito() {
        productsPage.agregarPrimerProductoAlCarrito();
    }

    public void agregarSegundoProductoAlCarrito() {
        productsPage.agregarSegundoProductoAlCarrito();
    }

    public void irAlCarrito() {
        productsPage.irAlCarrito();
    }

    public int obtenerCantidadProductosEnCarrito() {
        return cartPage.obtenerCantidadDeProductos();
    }

    public void procederAlCheckout() {
        cartPage.procederAlCheckout();
    }

    public void completarFormularioDeCheckout(String nombre, String apellido, String codigoPostal) {
        checkoutInfoPage.completarFormulario(nombre, apellido, codigoPostal);
    }

    public void continuarAlResumen() {
        checkoutInfoPage.clickContinuar();
    }

    public void finalizarCompra() {
        checkoutOverviewPage.finalizarCompra();
    }

    public String obtenerMensajeConfirmacion() {
        return orderConfirmationPage.obtenerMensajeConfirmacion();
    }
}